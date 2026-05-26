package de.cronn.jira.sync.domain;

import java.io.Serializable;

public class JiraSession implements Serializable, JiraNamedBean {

    private static final long serialVersionUID = 1L;

    private String name;

    private String value;

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
