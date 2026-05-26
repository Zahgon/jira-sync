package de.cronn.jira.sync.mapping;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import de.cronn.jira.sync.MapUtils;
import de.cronn.jira.sync.config.JiraProjectSync;
import de.cronn.jira.sync.config.JiraSyncConfig;
import de.cronn.jira.sync.domain.JiraField;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.domain.JiraProject;
import de.cronn.jira.sync.domain.WellKnownCustomFieldType;
import de.cronn.jira.sync.service.JiraService;

@Component
public class DefaultFieldMapper implements FieldMapper {

    private final static Logger log = LoggerFactory.getLogger(DefaultFieldMapper.class);

    private JiraSyncConfig jiraSyncConfig;

    @Autowired
    public void setJiraSyncConfig(JiraSyncConfig jiraSyncConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> map(JiraIssue fromIssue, JiraService fromJira, JiraService toJira, JiraProject toProject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object mapValue(JiraIssue fromIssue, JiraField fromField, JiraField toField, JiraService toJira, JiraProject toProject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object mapCustomFieldValue(JiraField fromField, JiraField toField, Object sourceValue, JiraService toJira, JiraProject toProject) {
        WellKnownCustomFieldType toFieldSchemaType = WellKnownCustomFieldType.getByCustomSchema(toField.getSchema());
        WellKnownCustomFieldType fromFieldSchemaType = WellKnownCustomFieldType.getByCustomSchema(fromField.getSchema());
        if (!Objects.equals(fromFieldSchemaType, toFieldSchemaType)) {
            throw new IllegalArgumentException("Schema types of custom field " + fromField + " and " + toField + " do not match: " + fromFieldSchemaType + " vs. " + toFieldSchemaType);
        }
        switch(toFieldSchemaType) {
            case LABELS:
            case TEXTAREA:
                return sourceValue;
            case SELECT:
                @SuppressWarnings("unchecked")
                Map<String, String> sourceValueMap = (Map<String, String>) sourceValue;
                return mapSelectValue(fromField, toField, sourceValueMap, toJira, toProject);
            default:
                throw new IllegalArgumentException("Unknown schema of custom field " + toField + ": " + toFieldSchemaType);
        }
    }

    private Object mapSelectValue(JiraField fromField, JiraField toField, Map<String, String> sourceValue, JiraService toJira, JiraProject toProject) {
        Map<String, Object> allowedValuesForCustomField = toJira.getAllowedValuesForCustomField(toProject.getKey(), toField.getId());
        String source = sourceValue.get("value");
        Map<String, String> fieldValueMapping = getFieldValueMappings(fromField, toField, toJira, toProject);
        if (source != null && fieldValueMapping != null) {
            Assert.isTrue(fieldValueMapping.containsValue(source), "found no field value mapping for field " + toField + " with value '" + source + "' ");
            source = getKeyByValue(fieldValueMapping, source);
        }
        Object mappedValue = allowedValuesForCustomField.get(source);
        Assert.notNull(mappedValue, "Found no matching allowed value for '" + source + "' (" + toField + "). Candidates: " + allowedValuesForCustomField.keySet());
        return mappedValue;
    }

    private Map<String, String> getFieldValueMappings(JiraField fromField, JiraField toField, JiraService toJira, JiraProject toProject) {
        if (toJira.isSource()) {
            JiraProjectSync projectConfig = jiraSyncConfig.getProjectConfigBySourceProject(toProject);
            Map<String, Map<String, String>> fieldValueMappings = projectConfig.getFieldValueMappings();
            return fieldValueMappings.get(toField.getName());
        } else {
            JiraProjectSync projectConfig = jiraSyncConfig.getProjectConfigByTargetProject(toProject);
            String fromFieldName = fromField.getName();
            Map<String, String> fieldValueMappings = projectConfig.getFieldValueMappings().get(fromFieldName);
            Assert.notNull(fieldValueMappings, "No field value mapping configured for field '" + fromFieldName + "'");
            return MapUtils.calculateInverseMapping(fieldValueMappings);
        }
    }

    private static <T, E> T getKeyByValue(Map<T, E> map, E value) {
        for (Entry<T, E> entry : map.entrySet()) {
            if (Objects.equals(value, entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }
}
