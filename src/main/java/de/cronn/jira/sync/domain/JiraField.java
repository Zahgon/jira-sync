package de.cronn.jira.sync.domain;

public class JiraField extends JiraNamedResource {

    private static final long serialVersionUID = 2L;

    private Boolean custom;

    private JiraFieldSchema schema;

    public JiraField() {
    }

    public JiraField(String id, String name, boolean custom, JiraFieldSchema schema) {
        super(id, name);
        this.custom = custom;
        this.schema = schema;
    }

    public Boolean isCustom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustom(Boolean custom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraFieldSchema getSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSchema(JiraFieldSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
