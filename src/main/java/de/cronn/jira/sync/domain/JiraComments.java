package de.cronn.jira.sync.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class JiraComments implements Serializable {

    private static final long serialVersionUID = 1L;

    private int startAt;

    private int maxResults;

    private int total;

    private List<JiraComment> comments = new ArrayList<>();

    public int getStartAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartAt(int startAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxResults(int maxResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotal(int total) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraComment> getComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setComments(List<JiraComment> comments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addComment(JiraComment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
