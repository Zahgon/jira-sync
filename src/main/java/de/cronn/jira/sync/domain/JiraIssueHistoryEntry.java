package de.cronn.jira.sync.domain;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class JiraIssueHistoryEntry extends JiraIdResource {

    private static final long serialVersionUID = 1L;

    @JsonFormat(pattern = JIRA_DATE_FORMAT)
    private ZonedDateTime created;

    private List<JiraIssueHistoryItem> items = new ArrayList<>();

    public JiraIssueHistoryEntry() {
    }

    public JiraIssueHistoryEntry(String id) {
        super(id);
    }

    public ZonedDateTime getCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreated(ZonedDateTime created) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueHistoryEntry withCreated(ZonedDateTime created) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraIssueHistoryItem> getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItems(List<JiraIssueHistoryItem> items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueHistoryEntry addItem(JiraIssueHistoryItem item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public boolean hasItemWithField(WellKnownJiraField field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public boolean hasItemWithField(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
