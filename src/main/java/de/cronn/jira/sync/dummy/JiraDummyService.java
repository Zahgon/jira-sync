package de.cronn.jira.sync.dummy;

import java.beans.PropertyDescriptor;
import java.time.Clock;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import de.cronn.jira.sync.config.Context;
import de.cronn.jira.sync.domain.JiraComment;
import de.cronn.jira.sync.domain.JiraComments;
import de.cronn.jira.sync.domain.JiraComponent;
import de.cronn.jira.sync.domain.JiraField;
import de.cronn.jira.sync.domain.JiraFieldsBean;
import de.cronn.jira.sync.domain.JiraFieldsUpdate;
import de.cronn.jira.sync.domain.JiraFilterResult;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.domain.JiraIssueFields;
import de.cronn.jira.sync.domain.JiraIssueHistoryEntry;
import de.cronn.jira.sync.domain.JiraIssueHistoryItem;
import de.cronn.jira.sync.domain.JiraIssueStatus;
import de.cronn.jira.sync.domain.JiraIssueUpdate;
import de.cronn.jira.sync.domain.JiraLoginRequest;
import de.cronn.jira.sync.domain.JiraLoginResponse;
import de.cronn.jira.sync.domain.JiraNamedBean;
import de.cronn.jira.sync.domain.JiraNamedResource;
import de.cronn.jira.sync.domain.JiraPriority;
import de.cronn.jira.sync.domain.JiraProject;
import de.cronn.jira.sync.domain.JiraRemoteLink;
import de.cronn.jira.sync.domain.JiraRemoteLinks;
import de.cronn.jira.sync.domain.JiraResolution;
import de.cronn.jira.sync.domain.JiraSearchResult;
import de.cronn.jira.sync.domain.JiraServerInfo;
import de.cronn.jira.sync.domain.JiraSession;
import de.cronn.jira.sync.domain.JiraTransition;
import de.cronn.jira.sync.domain.JiraTransitions;
import de.cronn.jira.sync.domain.JiraUser;
import de.cronn.jira.sync.domain.JiraVersion;
import de.cronn.jira.sync.dummy.changelog.CollectionChangeHistoryItemWriter;
import de.cronn.jira.sync.dummy.changelog.HistoryItemWriter;
import de.cronn.jira.sync.dummy.changelog.ToStringHistoryItemWriter;
import de.cronn.reflection.util.PropertyUtils;
import de.cronn.reflection.util.TypedPropertyGetter;

@RestController
@RequestMapping("/{" + JiraDummyService.CONTEXT + "}/rest")
public class JiraDummyService {

    private static final Logger log = LoggerFactory.getLogger(JiraDummyService.class);

    static final String CONTEXT = "context";

    private static final String AUTHORIZATION = "Authorization";

    private static final String PARAM_EXPAND = "expand";

    static final String CHANGELOG = "changelog";

    private final Map<Context, JiraDummyData> data = new EnumMap<>(Context.class);

    private Clock clock;

    @Autowired
    public void setClock(Clock clock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearIssues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseUrl(Context context, String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expectLoginRequest(Context context, String username, String password) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void expectBasicAuth(Context context, String username, String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultStatus(Context context, JiraIssueStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addProject(Context context, JiraProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTransition(Context context, JiraTransition transition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addVersion(Context context, JiraVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addComponent(Context context, JiraComponent component) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPriority(Context context, JiraPriority priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultPriority(Context context, JiraPriority priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addUser(Context context, JiraUser user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addField(Context context, JiraField field, Map<String, Long> allowedValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResolution(Context context, JiraResolution resolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void associateFilterIdToProject(Context context, String filterId, JiraProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFilter(Context context, String filterId, JiraFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, JiraProject> getProjects(Context context) {
        return getData(context).getProjects();
    }

    @RequestMapping(path = "/api/2/serverInfo", method = RequestMethod.GET)
    public JiraServerInfo serverInfo(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/filter/{filterId}", method = RequestMethod.GET)
    public JiraFilterResult filter(@PathVariable(CONTEXT) Context context, @PathVariable("filterId") String filterId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/search", method = RequestMethod.GET)
    public JiraSearchResult search(@PathVariable(CONTEXT) Context context, @RequestParam("jql") String jql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/auth/1/session", method = RequestMethod.POST)
    public JiraLoginResponse login(@PathVariable(CONTEXT) Context context, @RequestBody JiraLoginRequest loginRequest, @RequestHeader(value = AUTHORIZATION, required = false) String authorization) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateLoginCredentials(@PathVariable(CONTEXT) Context context, @RequestBody JiraLoginRequest loginRequest) {
        JiraLoginRequest credentials = getData(context).getCredentials();
        if (!credentials.getUsername().equals(loginRequest.getUsername())) {
            throw new IllegalArgumentException("Illegal username");
        }
        if (!credentials.getPassword().equals(loginRequest.getPassword())) {
            throw new IllegalArgumentException("Illegal password");
        }
    }

    private void validateBasicAuthCredentials(@PathVariable(CONTEXT) Context context, String authorization) {
        BasicAuthCredentials credentials = getData(context).getBasicAuthCredentials();
        if (credentials != null) {
            String encoded = credentials.encodeBase64();
            if (!encoded.equals(authorization)) {
                throw new IllegalArgumentException("Illegal basic auth credentials");
            }
        }
    }

    @RequestMapping(path = "/auth/1/session", method = RequestMethod.DELETE)
    public void logout(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/myself", method = RequestMethod.GET)
    public JiraUser getMyself(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/user", method = RequestMethod.GET)
    public ResponseEntity<Object> getUser(@PathVariable(CONTEXT) Context context, @RequestParam("username") String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/issue/{issueKey}", method = RequestMethod.GET)
    public JiraIssue getIssueByKey(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/api/2/issue/{issueKey}", params = PARAM_EXPAND, method = RequestMethod.GET)
    public JiraIssue getIssueByKey(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String key, @RequestParam(name = PARAM_EXPAND) String... expandParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/issue/createmeta", method = RequestMethod.GET)
    public Map<String, Object> getIssueCreateMeta(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/project/{projectKey}", method = RequestMethod.GET)
    public JiraProject getProjectByKey(@PathVariable(CONTEXT) Context context, @PathVariable("projectKey") String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/project", method = RequestMethod.GET)
    public List<JiraProject> getAllProjects(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/priority", method = RequestMethod.GET)
    public List<JiraPriority> getPriorities(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/field", method = RequestMethod.GET)
    public List<JiraField> getFields(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/resolution", method = RequestMethod.GET)
    public List<JiraResolution> getResolutions(@PathVariable(CONTEXT) Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<JiraIssue> getAllIssues(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, JiraIssue> getIssueMap(Context context) {
        return getData(context).getIssues();
    }

    private JiraDummyData getData(Context context) {
        Assert.notNull(context, "context must not be null");
        return data.computeIfAbsent(context, k -> new JiraDummyData());
    }

    @RequestMapping(path = "/api/2/issue/{issueId}/remotelink", method = RequestMethod.GET)
    public List<JiraRemoteLink> remoteLinks(@PathVariable(CONTEXT) Context context, @PathVariable("issueId") String issueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<JiraRemoteLink> getRemoteLinks(Context context, JiraIssue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<JiraRemoteLink> getRemoteLinks(Context context, String issueKey) {
        Assert.notNull(issueKey, "issueKey must be set");
        JiraIssue issue = getIssueMap(context).get(issueKey);
        Map<String, JiraRemoteLinks> remoteLinksPerIssueId = getData(context).getRemoteLinks();
        JiraRemoteLinks jiraRemoteLinks = remoteLinksPerIssueId.get(issue.getId());
        if (jiraRemoteLinks == null) {
            return Collections.emptyList();
        }
        return jiraRemoteLinks;
    }

    @RequestMapping(path = "/api/2/issue/{issueKey}/transitions", method = RequestMethod.GET)
    public JiraTransitions getTransitions(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String issueKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/project/{projectKey}/versions", method = RequestMethod.GET)
    public List<JiraVersion> getVersions(@PathVariable(CONTEXT) Context context, @PathVariable("projectKey") String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/project/{projectKey}/components", method = RequestMethod.GET)
    public List<JiraComponent> getComponents(@PathVariable(CONTEXT) Context context, @PathVariable("projectKey") String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/issue/{issueKey}/remotelink", method = RequestMethod.POST)
    public void addRemoteLink(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String issueKey, @RequestBody JiraRemoteLink newRemoteLink) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/issue/{issueKey}/comment", method = RequestMethod.POST)
    public ResponseEntity<Object> addComment(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String issueKey, @RequestBody JiraComment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String generateCommentId(JiraIssue issue, JiraComments comments) {
        return issue.getId() + "_" + (comments.getComments().size() + 1);
    }

    @RequestMapping(path = "/api/2/issue/{issueKey}/comment/{commentId}", method = RequestMethod.PUT)
    public ResponseEntity<Object> updateComment(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String issueKey, @PathVariable("commentId") String commentId, @RequestBody JiraComment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(path = "/api/2/issue", method = RequestMethod.POST)
    public ResponseEntity<Object> createIssue(@PathVariable(CONTEXT) Context context, @RequestBody JiraIssue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void registerIssue(Context context, JiraIssue issue) {
        String issueKey = issue.getKey();
        Assert.hasText(issueKey, "issueKey must not be empty");
        Object old = getIssueMap(context).put(issueKey, issue);
        Assert.isNull(old, "an issue with key '" + issueKey + "' is already registered: " + old);
    }

    private String generateId(@PathVariable(CONTEXT) Context context) {
        AtomicLong idCounter = getData(context).getIdCounter();
        return String.valueOf(idCounter.incrementAndGet());
    }

    private String generateKey(@PathVariable(CONTEXT) Context context, JiraProject project) {
        String projectKey = project.getKey();
        Assert.notNull(projectKey, "projectKey must not be null");
        AtomicLong keyCounter = getData(context).getOrCreateKeyCounter(projectKey);
        long id = keyCounter.incrementAndGet();
        return projectKey + "-" + id;
    }

    @RequestMapping(path = "/api/2/issue/{issueKey}", method = RequestMethod.PUT)
    public void updateIssue(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String issueKey, @RequestBody JiraIssueUpdate jiraIssueUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateVersions(Context context, Set<JiraVersion> versions) {
        if (versions != null) {
            versions.forEach(version -> validateValidVersion(context, version));
        }
    }

    private void validateValidVersion(Context context, JiraVersion version) {
        validateResourceIsKnown(version, getVersions(context, null));
    }

    private void validateComponents(Context context, Set<JiraComponent> components) {
        if (components != null) {
            components.forEach(component -> validateValidComponent(context, component));
        }
    }

    private void validateValidComponent(Context context, JiraComponent component) {
        validateResourceIsKnown(component, getComponents(context, null));
    }

    private void validatePriority(Context context, JiraPriority priority) {
        validateResourceIsKnown(priority, getPriorities(context));
    }

    private void validateResolution(Context context, JiraResolution resolution) {
        validateResourceIsKnown(resolution, getResolutions(context));
    }

    private static <T extends JiraNamedResource> void validateResourceIsKnown(T resource, List<T> knownResources) {
        Assert.notNull(resource, "Resource must not be null");
        if (!knownResources.contains(resource)) {
            throw new IllegalArgumentException("Unknown " + resource);
        }
    }

    private void validateProject(Context context, JiraProject project) {
        Assert.notNull(project, "project must not be null");
        for (JiraProject jiraProject : getProjects(context).values()) {
            if (jiraProject.getKey().equals(project.getKey()) && jiraProject.getId().equals(project.getId())) {
                return;
            }
        }
        throw new IllegalArgumentException("Unknown project: " + project);
    }

    private void updateFields(Context context, JiraIssueUpdate jiraIssueUpdate, JiraIssue issueInSystem, JiraIssueHistoryEntry historyEntry) {
        JiraFieldsUpdate fieldToUpdate = jiraIssueUpdate.getFields();
        if (fieldToUpdate == null) {
            return;
        }
        validateVersions(context, fieldToUpdate.getFixVersions());
        validateVersions(context, fieldToUpdate.getVersions());
        validateComponents(context, fieldToUpdate.getComponents());
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, JiraFieldsBean::getDescription);
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, JiraFieldsBean::getResolution, JiraNamedBean::getNameOrNull);
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, JiraFieldsBean::getAssignee, JiraNamedBean::getNameOrNull);
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, JiraFieldsBean::getFixVersions, new CollectionChangeHistoryItemWriter());
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, JiraFieldsBean::getVersions, new CollectionChangeHistoryItemWriter());
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, JiraFieldsBean::getComponents, new CollectionChangeHistoryItemWriter());
        for (Entry<String, Object> entry : fieldToUpdate.getOther().entrySet()) {
            issueInSystem.getFields().setOther(entry.getKey(), entry.getValue());
        }
        Assert.isNull(fieldToUpdate.getLabels(), "labels must be null");
        Assert.isNull(fieldToUpdate.getPriority(), "priority must be null");
        refreshUpdatedTimestamp(issueInSystem);
    }

    private static void updateField(JiraIssueUpdate jiraIssueUpdate, JiraIssue issueInSystem, JiraIssueHistoryEntry historyEntry, TypedPropertyGetter<JiraFieldsBean, String> propertyGetter) {
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, propertyGetter, Function.identity());
    }

    private static <T> void updateField(JiraIssueUpdate jiraIssueUpdate, JiraIssue issueInSystem, JiraIssueHistoryEntry historyEntry, TypedPropertyGetter<JiraFieldsBean, T> propertyGetter, Function<T, String> toStringMapper) {
        updateField(jiraIssueUpdate, issueInSystem, historyEntry, propertyGetter, new ToStringHistoryItemWriter<>(toStringMapper));
    }

    private static <T> void updateField(JiraIssueUpdate jiraIssueUpdate, JiraIssue issueInSystem, JiraIssueHistoryEntry historyEntry, TypedPropertyGetter<JiraFieldsBean, T> propertyGetter, HistoryItemWriter<T> historyItemWriter) {
        PropertyDescriptor property = PropertyUtils.getPropertyDescriptor(JiraFieldsBean.class, propertyGetter);
        T newValue = PropertyUtils.read(jiraIssueUpdate.getFields(), property);
        if (newValue != null) {
            T oldValue = PropertyUtils.read(issueInSystem.getFields(), property);
            historyItemWriter.add(historyEntry, property, oldValue, newValue);
            PropertyUtils.write(issueInSystem.getFields(), property, newValue);
        }
    }

    private void refreshUpdatedTimestamp(JiraIssue issue) {
        issue.getFields().setUpdated(ZonedDateTime.now(clock));
    }

    @RequestMapping(path = "/api/2/issue/{issueKey}/transitions", method = RequestMethod.POST)
    public void transitionIssue(@PathVariable(CONTEXT) Context context, @PathVariable("issueKey") String issueKey, @RequestBody JiraIssueUpdate jiraIssueUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JiraIssueHistoryEntry createHistoryEntryForTransition(JiraIssueStatus from, JiraIssueStatus to) {
        JiraIssueHistoryEntry historyEntry = createJiraIssueHistoryEntry();
        historyEntry.addItem(JiraIssueHistoryItem.createStatusTransition(from.getName(), to.getName()));
        return historyEntry;
    }

    private JiraIssueHistoryEntry createJiraIssueHistoryEntry() {
        JiraIssueHistoryEntry historyEntry = new JiraIssueHistoryEntry().withCreated(ZonedDateTime.now(clock));
        return historyEntry;
    }

    public void moveIssue(Context context, String issueKey, String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
