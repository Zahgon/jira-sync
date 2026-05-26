package de.cronn.jira.sync.domain;

import java.io.Serializable;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public abstract class JiraResource implements Serializable {

    private static final long serialVersionUID = 1L;

    protected static final String JIRA_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";

    private String self;

    protected JiraResource() {
    }

    public void setSelf(String self) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
