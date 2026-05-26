package de.cronn.jira.sync.domain;

import java.time.ZonedDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;

public class JiraComment extends JiraIdResource {

    private static final long serialVersionUID = 1L;

    private JiraUser author;

    private String body;

    @JsonFormat(pattern = JiraResource.JIRA_DATE_FORMAT)
    private ZonedDateTime created;

    @JsonFormat(pattern = JiraResource.JIRA_DATE_FORMAT)
    private ZonedDateTime updated;

    public JiraComment() {
    }

    public JiraComment(String body) {
        this.body = body;
    }

    public JiraUser getAuthor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAuthor(JiraUser author) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBody(String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZonedDateTime getCreated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreated(ZonedDateTime created) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZonedDateTime getUpdated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdated(ZonedDateTime updated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
