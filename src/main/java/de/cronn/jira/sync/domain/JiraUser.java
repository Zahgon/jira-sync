package de.cronn.jira.sync.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class JiraUser extends JiraNamedResource {

    private static final long serialVersionUID = 2L;

    private String displayName;

    public JiraUser() {
    }

    public JiraUser(String name, String key) {
        super(key, name);
    }

    public JiraUser(String name, String key, String displayName) {
        super(key, name);
        this.displayName = displayName;
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDisplayName(String displayName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
