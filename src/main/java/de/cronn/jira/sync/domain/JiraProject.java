package de.cronn.jira.sync.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class JiraProject extends JiraIdResource implements JiraNamedBean {

    private static final long serialVersionUID = 1L;

    private String key;

    private String name;

    private String description;

    private List<JiraIssueType> issueTypes;

    public JiraProject() {
    }

    public JiraProject(String id, String key) {
        super(id);
        this.key = key;
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIssueTypes(List<JiraIssueType> issueTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraIssueType> getIssueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
