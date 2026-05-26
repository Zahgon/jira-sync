package de.cronn.jira.sync.config;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;
import de.cronn.jira.sync.domain.JiraProject;

@ConfigurationProperties(prefix = "de.cronn.jira.sync")
public class JiraSyncConfig {

    private boolean autostart = true;

    private CacheConfig cache = new CacheConfig();

    private JiraConnectionProperties source;

    private JiraConnectionProperties target;

    private Map<String, JiraProjectSync> projects = new LinkedHashMap<>();

    private Map<String, String> priorityMapping = new LinkedHashMap<>();

    private Map<String, String> issueTypeMapping = new LinkedHashMap<>();

    private Map<String, String> resolutionMapping = new LinkedHashMap<>();

    private Map<String, String> fieldMapping = new LinkedHashMap<>();

    private DescriptionMappingConfig descriptionMapping = new DescriptionMappingConfig();

    private CommentMappingConfig commentMapping = new CommentMappingConfig();

    public JiraConnectionProperties getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSource(JiraConnectionProperties source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraConnectionProperties getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTarget(JiraConnectionProperties target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProjects(Map<String, JiraProjectSync> projects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, JiraProjectSync> getProjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriorityMapping(Map<String, String> priorityMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getPriorityMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getIssueTypeMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIssueTypeMapping(Map<String, String> issueTypeMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResolutionMapping(Map<String, String> resolutionMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getResolutionMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutostart(boolean autostart) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutostart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CacheConfig getCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCache(CacheConfig cache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldMapping(Map<String, String> fieldMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getFieldMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DescriptionMappingConfig getDescriptionMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescriptionMapping(DescriptionMappingConfig descriptionMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommentMappingConfig getCommentMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommentMapping(CommentMappingConfig commentMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraProjectSync getProjectConfigBySourceProject(JiraProject sourceProject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraProjectSync getProjectConfigByTargetProject(JiraProject targetProject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
