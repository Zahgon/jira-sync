package de.cronn.jira.sync.config;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.core.io.Resource;

public class JiraConnectionProperties {

    private String url;

    private String sshJumpHost;

    private String username;

    private String password;

    private BasicAuthentication basicAuth;

    private Resource sslTrustStore;

    private char[] sslTrustStorePassword;

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUrl(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSshJumpHost(String sshJumpHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSshJumpHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUsername(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPassword(String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BasicAuthentication getBasicAuth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBasicAuth(BasicAuthentication basicAuth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Resource getSslTrustStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSslTrustStore(Resource sslTrustStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSslTrustStorePassword(char[] sslTrustStorePassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] getSslTrustStorePassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
