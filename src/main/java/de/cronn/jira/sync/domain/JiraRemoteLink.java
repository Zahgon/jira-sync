package de.cronn.jira.sync.domain;

import java.net.MalformedURLException;
import java.net.URL;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class JiraRemoteLink extends JiraIdResource {

    private static final long serialVersionUID = 1L;

    private JiraRemoteLinkObject object;

    public JiraRemoteLink() {
    }

    public JiraRemoteLink(URL url) {
        this.object = new JiraRemoteLinkObject(url);
    }

    public JiraRemoteLink(String url) {
        this(toUrl(url));
    }

    private static URL toUrl(String url) {
        try {
            return new URL(url);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Illegal url: " + url, e);
        }
    }

    public JiraRemoteLinkObject getObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setObject(JiraRemoteLinkObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
