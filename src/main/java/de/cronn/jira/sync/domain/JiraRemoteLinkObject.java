package de.cronn.jira.sync.domain;

import java.io.Serializable;
import java.net.URL;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class JiraRemoteLinkObject implements Serializable {

    private static final long serialVersionUID = 1L;

    private URL url;

    private String title;

    private JiraLinkIcon icon;

    public JiraRemoteLinkObject() {
    }

    public JiraRemoteLinkObject(URL url) {
        this.url = url;
    }

    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUrl(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraLinkIcon getIcon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIcon(JiraLinkIcon icon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
