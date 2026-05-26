package de.cronn.jira.sync.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class JiraChangeLog implements Serializable {

    private static final long serialVersionUID = 1L;

    private int total;

    private List<JiraIssueHistoryEntry> histories;

    public JiraChangeLog() {
        this.histories = new ArrayList<>();
    }

    public JiraChangeLog(List<JiraIssueHistoryEntry> histories) {
        this.histories = histories;
    }

    public int getTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotal(int total) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraIssueHistoryEntry> getHistories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHistories(List<JiraIssueHistoryEntry> histories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraChangeLog addHistoryEntry(JiraIssueHistoryEntry historyEntry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonIgnore
    public JiraIssueHistoryEntry getLatestStatusTransition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
