package de.cronn.jira.sync.domain;

import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class JiraIssueHistoryItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private String field;

    private String fromString;

    private String toString;

    public JiraIssueHistoryItem() {
    }

    public JiraIssueHistoryItem(String field) {
        this.field = field;
    }

    public JiraIssueHistoryItem(WellKnownJiraField field) {
        this(field.getFieldName());
    }

    public static JiraIssueHistoryItem createStatusTransition(String from, String to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setField(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFromString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFromString(String fromString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueHistoryItem withFromString(String from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getToString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setToString(String toString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueHistoryItem withToString(String to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
