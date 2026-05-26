package de.cronn.jira.sync.mapping;

import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import de.cronn.jira.sync.config.JiraSyncConfig;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.domain.JiraResolution;
import de.cronn.jira.sync.service.JiraService;

@Component
public class DefaultResolutionMapper implements ResolutionMapper {

    private static final Logger log = LoggerFactory.getLogger(DefaultResolutionMapper.class);

    private JiraSyncConfig syncConfig;

    @Autowired
    public void setSyncConfig(JiraSyncConfig syncConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraResolution mapResolution(JiraService jiraService, JiraIssue jiraIssue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JiraResolution getTargetResolution(JiraService jiraService, JiraSyncConfig syncConfig, String sourceResolutionName) {
        String targetResolutionName = syncConfig.getResolutionMapping().get(sourceResolutionName);
        if (targetResolutionName == null) {
            log.warn("no mapping defined for {}", sourceResolutionName);
            return null;
        }
        JiraResolution targetResolution = jiraService.getResolutions().stream().filter(priority -> Objects.equals(priority.getName(), targetResolutionName)).findFirst().orElse(null);
        if (targetResolution == null) {
            log.warn("target resolution '{}' not found", targetResolutionName);
            return null;
        }
        return targetResolution;
    }

    private static String getSourceResolutionName(JiraIssue jiraIssue) {
        JiraResolution sourceResolution = jiraIssue.getFields().getResolution();
        if (sourceResolution == null) {
            return null;
        }
        String sourceResolutionName = sourceResolution.getName();
        Assert.notNull(sourceResolutionName, "sourceResolutionName not set for: " + jiraIssue);
        return sourceResolutionName;
    }
}
