package de.cronn.jira.sync.config;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class JiraProjectSync {

    private String sourceProject;

    private String targetProject;

    private List<String> sourceFilterIds;

    private URL remoteLinkIconInSource;

    private URL remoteLinkIconInTarget;

    private String targetIssueTypeFallback;

    private Set<String> labelsToKeepInTarget = new LinkedHashSet<>();

    private Map<String, TransitionConfig> transitions = new LinkedHashMap<>();

    private Map<String, String> versionMapping = new LinkedHashMap<>();

    private Set<String> versionsToIgnore = new LinkedHashSet<>();

    private Map<String, String> componentMapping = new LinkedHashMap<>();

    private Set<String> componentsToIgnore = new LinkedHashSet<>();

    private Set<String> skipUpdateInTargetWhenStatusIn = new LinkedHashSet<>();

    private boolean copyCommentsToTarget = false;

    private Map<String, Map<String, String>> fieldValueMappings = new LinkedHashMap<>();

    public String getSourceProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceProject(String sourceProject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetProject(String targetProject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceFilterIds(String... sourceFilterIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getSourceFilterIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetIssueTypeFallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetIssueTypeFallback(String targetIssueTypeFallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URL getRemoteLinkIconInTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemoteLinkIconInTarget(URL remoteLinkIconInTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URL getRemoteLinkIconInSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemoteLinkIconInSource(URL remoteLinkIconInSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabelsToKeepInTarget(Set<String> labelsToKeepInTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getLabelsToKeepInTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransitions(Map<String, TransitionConfig> transitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, TransitionConfig> getTransitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransitionConfig getTransition(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getVersionMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionMapping(Map<String, String> versionMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionsToIgnore(Set<String> versionsToIgnore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getVersionsToIgnore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getComponentMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setComponentMapping(Map<String, String> componentMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setComponentsToIgnore(Set<String> componentsToIgnore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getComponentsToIgnore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSkipUpdateInTargetWhenStatusIn(Set<String> skipUpdateInTargetWhenStatusIn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getSkipUpdateInTargetWhenStatusIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCopyCommentsToTarget(boolean copyCommentsToTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCopyCommentsToTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFieldValueMappings(Map<String, Map<String, String>> fieldValueMappings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Map<String, String>> getFieldValueMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
