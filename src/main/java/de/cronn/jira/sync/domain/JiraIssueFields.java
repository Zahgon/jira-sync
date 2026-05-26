package de.cronn.jira.sync.domain;

import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class JiraIssueFields extends JiraResource implements JiraFieldsBean {

    private static final long serialVersionUID = 2L;

    private JiraProject project;

    private String summary;

    private String description;

    private JiraIssueType issuetype;

    private JiraPriority priority;

    private JiraResolution resolution;

    private Set<String> labels;

    private JiraIssueStatus status;

    private Set<JiraVersion> versions;

    private Set<JiraVersion> fixVersions;

    private Set<JiraComponent> components;

    private JiraUser assignee;

    @JsonFormat(pattern = JIRA_DATE_FORMAT)
    private ZonedDateTime updated;

    private JiraComments comment;

    private Map<String, Object> other = new LinkedHashMap<>();

    public JiraIssueFields() {
    }

    public JiraIssueFields(JiraProject project) {
        this.project = project;
    }

    public JiraProject getProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProject(JiraProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueFields withProject(JiraProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSummary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSummary(String summary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraIssueType getIssuetype() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIssuetype(JiraIssueType issuetype) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLabels(Set<String> labels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraPriority getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(JiraPriority priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueFields withPriority(JiraPriority jiraPriority) {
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

    public JiraIssueStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatus(JiraIssueStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueFields withStatus(JiraIssueStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVersions(Set<JiraVersion> versions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<JiraVersion> getVersions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFixVersions(Set<JiraVersion> fixVersions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<JiraVersion> getFixVersions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setComponents(Set<JiraComponent> components) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<JiraComponent> getComponents() {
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

    public void setUpdated(ZonedDateTime updated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZonedDateTime getUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setComment(JiraComments comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraComments getComment() {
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

    @JsonIgnore
    public JiraComments getOrCreateComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
