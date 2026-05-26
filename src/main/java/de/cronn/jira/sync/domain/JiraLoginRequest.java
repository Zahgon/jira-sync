package de.cronn.jira.sync.domain;

import java.io.Serializable;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class JiraLoginRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String username;

    private String password;

    public JiraLoginRequest() {
    }

    public JiraLoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public void setUsername(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPassword(String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
