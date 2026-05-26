package de.cronn.jira.sync.dummy;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.util.Assert;
import de.cronn.jira.sync.domain.JiraComponent;
import de.cronn.jira.sync.domain.JiraField;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.domain.JiraIssueStatus;
import de.cronn.jira.sync.domain.JiraLoginRequest;
import de.cronn.jira.sync.domain.JiraPriority;
import de.cronn.jira.sync.domain.JiraProject;
import de.cronn.jira.sync.domain.JiraRemoteLinks;
import de.cronn.jira.sync.domain.JiraResolution;
import de.cronn.jira.sync.domain.JiraTransition;
import de.cronn.jira.sync.domain.JiraUser;
import de.cronn.jira.sync.domain.JiraVersion;

public class JiraDummyData {

    private JiraLoginRequest credentials;

    private JiraIssueStatus defaultStatus;

    private final Map<String, JiraFilter> filters = new LinkedHashMap<>();

    private final Map<String, JiraIssue> issues = new LinkedHashMap<>();

    private final Map<String, JiraRemoteLinks> remoteLinks = new LinkedHashMap<>();

    private final Map<String, JiraProject> projects = new LinkedHashMap<>();

    private final List<JiraPriority> priorities = new ArrayList<>();

    private final List<JiraResolution> resolutions = new ArrayList<>();

    private final List<JiraTransition> transitions = new ArrayList<>();

    private final List<JiraVersion> versions = new ArrayList<>();

    private final List<JiraComponent> components = new ArrayList<>();

    private final Map<JiraField, Map<String, Long>> customFields = new LinkedHashMap<>();

    private final Map<String, AtomicLong> keyCounters = new LinkedHashMap<>();

    private final AtomicLong idCounter = new AtomicLong();

    private final Map<String, JiraUser> users = new LinkedHashMap<>();

    private String baseUrl;

    private BasicAuthCredentials basicAuthCredentials;

    private JiraPriority defaultPriority;

    public JiraLoginRequest getCredentials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCredentials(JiraLoginRequest credentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraTransition> getTransitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraVersion> getVersions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraComponent> getComponents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<JiraField, Map<String, Long>> getCustomFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraResolution> getResolutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultStatus(JiraIssueStatus defaultStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraIssueStatus getDefaultStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraPriority> getPriorities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraPriority getDefaultPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultPriority(JiraPriority defaultPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, JiraIssue> getIssues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, JiraRemoteLinks> getRemoteLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, JiraProject> getProjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseUrl(String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBaseUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, JiraFilter> getFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBasicAuthCredentials(String username, String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BasicAuthCredentials getBasicAuthCredentials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AtomicLong getOrCreateKeyCounter(String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AtomicLong getIdCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addField(JiraField field, Map<String, Long> allowedValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addUser(JiraUser user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JiraUser getUser(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
