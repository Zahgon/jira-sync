package de.cronn.jira.sync.domain;

public interface JiraNamedBean {

    String getName();

    static String getNameOrNull(JiraNamedBean namedBean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
