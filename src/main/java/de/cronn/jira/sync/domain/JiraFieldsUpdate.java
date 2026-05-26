package de.cronn.jira.sync.domain;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;

public class JiraFieldsUpdate implements Serializable, JiraFieldsBean {

    private static final long serialVersionUID = 1L;

    private String description;

    private JiraPriority priority;

    private JiraResolution resolution;

    private Set<String> labels;

    private Set<JiraVersion> versions;

    private Set<JiraVersion> fixVersions;

    private Set<JiraComponent> components;

    private JiraUser assignee;

    private Map<String, Object> other = new LinkedHashMap<>();

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraFieldsUpdate withDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraPriority getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(JiraPriority priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraResolution getResolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setResolution(JiraResolution resolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraFieldsUpdate withResolution(JiraResolution resolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabels(Set<String> labels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<JiraVersion> getVersions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVersions(Set<JiraVersion> versions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraFieldsUpdate withVersions(Set<JiraVersion> jiraVersions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<JiraVersion> getFixVersions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFixVersions(Set<JiraVersion> fixVersions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraFieldsUpdate withFixVersions(Set<JiraVersion> jiraVersions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<JiraComponent> getComponents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setComponents(Set<JiraComponent> components) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraFieldsUpdate withComponents(Set<JiraComponent> jiraComponents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraUser getAssignee() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAssignee(JiraUser assignee) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraFieldsUpdate withAssignee(JiraUser jiraUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonAnyGetter
    public Map<String, Object> getOther() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonAnySetter
    public void setOther(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
