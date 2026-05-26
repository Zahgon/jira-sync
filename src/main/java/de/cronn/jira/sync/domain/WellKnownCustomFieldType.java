package de.cronn.jira.sync.domain;

public enum WellKnownCustomFieldType {

    LABELS("com.atlassian.jira.plugin.system.customfieldtypes:labels"), TEXTAREA("com.atlassian.jira.plugin.system.customfieldtypes:textarea"), SELECT("com.atlassian.jira.plugin.system.customfieldtypes:select");

    private final String schemaType;

    WellKnownCustomFieldType(String schemaType) {
        this.schemaType = schemaType;
    }

    public String getSchemaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static WellKnownCustomFieldType getByCustomSchema(JiraFieldSchema fieldSchema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
