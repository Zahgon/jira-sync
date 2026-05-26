package de.cronn.jira.sync.domain;

import java.io.Serializable;
import java.util.List;

public class JiraSearchResult implements Serializable {

    private static final long serialVersionUID = 1L;

    private long startAt;

    private long maxResults;

    private long total;

    private List<JiraIssue> issues;

    public long getStartAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartAt(long startAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMaxResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxResults(long maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotal(long total) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraIssue> getIssues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIssues(List<JiraIssue> issues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
