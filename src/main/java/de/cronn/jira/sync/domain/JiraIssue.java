package de.cronn.jira.sync.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class JiraIssue extends JiraIdResource {

    private static final long serialVersionUID = 1L;

    private String key;

    private JiraIssueFields fields;

    private JiraChangeLog changelog;

    public JiraIssue() {
    }

    public JiraIssue(JiraProject project) {
        this.fields = new JiraIssueFields(project);
    }

    public JiraIssue(String id, String key) {
        super(id);
        this.key = key;
    }

    public JiraIssue(String id, String key, String summary, JiraIssueStatus status) {
        this(id, key);
        fields = new JiraIssueFields();
        fields.setSummary(summary);
        fields.setStatus(status);
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraIssueFields getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFields(JiraIssueFields fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssue withFields(JiraIssueFields fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraChangeLog getChangelog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChangelog(JiraChangeLog changelog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueFields getOrCreateFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraChangeLog getOrCreateChangeLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
