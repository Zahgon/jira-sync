package de.cronn.jira.sync.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class JiraServerInfo extends JiraResource {

    private static final long serialVersionUID = 1L;

    private String baseUrl;

    private String serverTitle;

    private String version;

    public JiraServerInfo() {
    }

    public JiraServerInfo(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getBaseUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseUrl(String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServerTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setServerTitle(String serverTitle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
