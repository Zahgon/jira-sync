package de.cronn.jira.sync.domain;

import java.io.Serializable;

public class JiraFieldSchema implements Serializable {

    private static final long serialVersionUID = 2L;

    private String type;

    private String items;

    private String custom;

    public JiraFieldSchema() {
    }

    public JiraFieldSchema(String type, String items, String custom) {
        this.type = type;
        this.items = items;
        this.custom = custom;
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItems(String items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustom(String custom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCustom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
