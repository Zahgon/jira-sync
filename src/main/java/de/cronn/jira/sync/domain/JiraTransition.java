package de.cronn.jira.sync.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(value = Include.NON_NULL)
public class JiraTransition extends JiraNamedResource {

    private static final long serialVersionUID = 1L;

    private JiraIssueStatus to;

    public JiraTransition() {
    }

    public JiraTransition(String id, String name, JiraIssueStatus to) {
        super(id, name);
        this.to = to;
    }

    public JiraIssueStatus getTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTo(JiraIssueStatus to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
