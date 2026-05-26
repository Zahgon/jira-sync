package de.cronn.jira.sync.domain;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class JiraIssueUpdate implements Serializable {

    private static final long serialVersionUID = 1L;

    private JiraFieldsUpdate fields;

    private JiraTransition transition;

    public JiraIssueUpdate() {
    }

    public JiraFieldsUpdate getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFields(JiraFieldsUpdate fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueUpdate withFields(JiraFieldsUpdate fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraTransition getTransition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransition(JiraTransition transition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueUpdate withTransition(JiraTransition jiraTransition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraFieldsUpdate getOrCreateFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
