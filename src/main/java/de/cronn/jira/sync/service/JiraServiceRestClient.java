package de.cronn.jira.sync.service;

import static de.cronn.jira.sync.service.JiraServiceCacheConfig.*;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PreDestroy;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.http.client.HttpClient;
import org.apache.http.conn.DnsResolver;
import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.ssl.SSLContexts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Scope;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import org.springframework.web.client.RestTemplate;
import de.cronn.jira.sync.JiraSyncException;
import de.cronn.jira.sync.config.BasicAuthentication;
import de.cronn.jira.sync.config.JiraConnectionProperties;
import de.cronn.jira.sync.domain.JiraComment;
import de.cronn.jira.sync.domain.JiraComponent;
import de.cronn.jira.sync.domain.JiraComponentsList;
import de.cronn.jira.sync.domain.JiraField;
import de.cronn.jira.sync.domain.JiraFieldList;
import de.cronn.jira.sync.domain.JiraFilterResult;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.domain.JiraIssueUpdate;
import de.cronn.jira.sync.domain.JiraLinkIcon;
import de.cronn.jira.sync.domain.JiraLoginRequest;
import de.cronn.jira.sync.domain.JiraLoginResponse;
import de.cronn.jira.sync.domain.JiraPriority;
import de.cronn.jira.sync.domain.JiraPriorityList;
import de.cronn.jira.sync.domain.JiraProject;
import de.cronn.jira.sync.domain.JiraProjectsList;
import de.cronn.jira.sync.domain.JiraRemoteLink;
import de.cronn.jira.sync.domain.JiraRemoteLinkObject;
import de.cronn.jira.sync.domain.JiraRemoteLinks;
import de.cronn.jira.sync.domain.JiraResolution;
import de.cronn.jira.sync.domain.JiraResolutionList;
import de.cronn.jira.sync.domain.JiraSearchResult;
import de.cronn.jira.sync.domain.JiraServerInfo;
import de.cronn.jira.sync.domain.JiraTransition;
import de.cronn.jira.sync.domain.JiraTransitions;
import de.cronn.jira.sync.domain.JiraUser;
import de.cronn.jira.sync.domain.JiraVersion;
import de.cronn.jira.sync.domain.JiraVersionsList;
import de.cronn.jira.sync.domain.WellKnownJiraField;
import de.cronn.proxy.ssh.SshProxy;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class JiraServiceRestClient implements JiraService {

    private static final Logger log = LoggerFactory.getLogger(JiraServiceRestClient.class);

    static final long DEFAULT_PAGE_SIZE = 100;

    private static final int MAX_PAGES = 10;

    private final RestTemplateBuilder restTemplateBuilder;

    private RestTemplate restTemplate;

    private JiraConnectionProperties jiraConnectionProperties;

    private SshProxy sshProxy;

    private String url;

    private boolean source;

    public JiraServiceRestClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplateBuilder = restTemplateBuilder;
    }

    private RestTemplate createRestTemplate(JiraConnectionProperties jiraConnectionProperties) {
        RestTemplateBuilder builder = restTemplateBuilder.errorHandler(new JiraRestResponseErrorHandler(url));
        BasicAuthentication basicAuth = jiraConnectionProperties.getBasicAuth();
        if (basicAuth != null) {
            builder = builder.basicAuthorization(basicAuth.getUsername(), basicAuth.getPassword());
        }
        if (jiraConnectionProperties.getSslTrustStore() != null) {
            builder = builder.requestFactory(new HttpComponentsClientHttpRequestFactory(httpClient(jiraConnectionProperties)));
        }
        return builder.build();
    }

    private HttpClient httpClient(JiraConnectionProperties jiraConnectionProperties) {
        try {
            SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(jiraConnectionProperties.getSslTrustStore().getFile(), jiraConnectionProperties.getSslTrustStorePassword()).build();
            HostnameVerifier hostnameVerifier = SSLConnectionSocketFactory.getDefaultHostnameVerifier();
            SSLSocketFactory socketFactory = sslContext.getSocketFactory();
            LayeredConnectionSocketFactory sslSocketFactory = new SSLConnectionSocketFactory(socketFactory, hostnameVerifier);
            if (jiraConnectionProperties.getSshJumpHost() != null) {
                sshProxy = new SshProxy();
                sslSocketFactory = new SshTunnelSslSocketFactory(sshProxy, sslSocketFactory, jiraConnectionProperties.getSshJumpHost());
            }
            return HttpClientBuilder.create().setSSLSocketFactory(sslSocketFactory).setDnsResolver(determineDnsResolver(jiraConnectionProperties)).build();
        } catch (GeneralSecurityException | IOException e) {
            throw new JiraSyncException("Failed to build custom http client", e);
        }
    }

    private static DnsResolver determineDnsResolver(JiraConnectionProperties jiraConnectionProperties) {
        if (jiraConnectionProperties.getSshJumpHost() != null) {
            return new NoopDnsResolver();
        } else {
            return null;
        }
    }

    @Override
    @CacheEvict(cacheNames = { CACHE_NAME_PRIORITIES, CACHE_NAME_SERVER_INFO, CACHE_NAME_MYSELF, CACHE_NAME_USERS, CACHE_NAME_PROJECTS, CACHE_NAME_VERSIONS, CACHE_NAME_RESOLUTIONS, CACHE_NAME_FIELDS, CACHE_NAME_REMOTE_LINKS }, allEntries = true)
    public void evictAllCaches() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void login(JiraConnectionProperties jiraConnectionProperties, boolean source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean hasUsernameAndPassword(JiraConnectionProperties jiraConnectionProperties) {
        return jiraConnectionProperties.getUsername() != null && jiraConnectionProperties.getPassword() != null;
    }

    private void performLoginRequest(JiraConnectionProperties jiraConnectionProperties) {
        JiraLoginRequest loginRequest = new JiraLoginRequest(jiraConnectionProperties.getUsername(), jiraConnectionProperties.getPassword());
        restTemplate.postForObject(restUrl("/rest/auth/1/session"), loginRequest, JiraLoginResponse.class);
    }

    @Override
    public void logout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @PreDestroy
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_SERVER_INFO, key = "#root.target.url")
    public JiraServerInfo getServerInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_MYSELF, key = "#root.target.url")
    public JiraUser getMyself() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_USERS, key = "{ #root.target.url, #username }")
    public JiraUser getUserByName(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraIssue getIssueByKey(String issueKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraIssue getIssueByKeyWithChangelog(String issueKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_FIELD_ALLOWED_VALUES, key = "{ #root.target.url, #projectKey, #customFieldId }")
    @SuppressWarnings("unchecked")
    public Map<String, Object> getAllowedValuesForCustomField(String projectKey, String customFieldId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_PROJECTS, key = "{ #root.target.url, #projectKey }")
    public JiraProject getProjectByKey(String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_PROJECTS, key = "{ #root.target.url }")
    public List<JiraProject> getProjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_VERSIONS, key = "{ #root.target.url, #projectKey }")
    public List<JiraVersion> getVersions(String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_COMPONENTS, key = "{ #root.target.url, #projectKey }")
    public List<JiraComponent> getComponents(String projectKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_PRIORITIES, key = "#root.target.url")
    public List<JiraPriority> getPriorities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_RESOLUTIONS, key = "#root.target.url")
    public List<JiraResolution> getResolutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Cacheable(value = CACHE_NAME_FIELDS, key = "#root.target.url")
    public List<JiraField> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JiraIssue> getIssuesByFilterId(String filterId, Collection<String> customFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<JiraIssue> getIssuesByFilterId(String filterId, Collection<String> customFields, long pageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getFieldsToFetch(Collection<String> customFields) {
        List<String> fieldsToFetch = new ArrayList<>();
        for (WellKnownJiraField knownJiraField : WellKnownJiraField.values()) {
            fieldsToFetch.add(knownJiraField.getFieldName());
        }
        List<JiraField> fields = getFields();
        for (String field : customFields) {
            fieldsToFetch.add(findFieldId(fields, field));
        }
        return String.join(",", fieldsToFetch);
    }

    private String findFieldId(List<JiraField> fields, String fieldName) {
        for (JiraField field : fields) {
            if (field.getName().equals(fieldName)) {
                return field.getId();
            }
        }
        throw new JiraSyncException("Field '" + fieldName + "' not found in " + this);
    }

    private <T> T getForObject(String url, Class<T> responseType, Object... urlVariables) {
        return restTemplate.getForObject(restUrl(url), responseType, urlVariables);
    }

    @Override
    @Cacheable(value = CACHE_NAME_REMOTE_LINKS, key = "{ #root.target.url, #issueKey, #issueUpdated }")
    public List<JiraRemoteLink> getRemoteLinks(String issueKey, Instant issueUpdated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JiraTransition> getTransitions(String issueKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraIssue createIssue(JiraIssue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @CacheEvict(cacheNames = CACHE_NAME_REMOTE_LINKS, allEntries = true)
    public void addRemoteLink(JiraIssue fromIssue, JiraIssue toIssue, JiraService toJiraService, URL remoteLinkIcon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraComment addComment(String issueKey, String commentText) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateComment(String issueKey, String commentId, String commentText) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateIssue(String issueKey, JiraIssueUpdate issueUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void transitionIssue(String issueKey, JiraIssueUpdate issueUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String restUrl(String url) {
        return getUrl() + url;
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateIssueKey(String issueKey) {
        Assert.hasText(issueKey, "issueKey must not be empty");
    }

    private void validateProjectKey(String projectKey) {
        Assert.hasText(projectKey, "projectKey must not be empty");
    }

    @Override
    public JiraField findField(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JiraField findFieldById(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void validateUrl(String url) {
        Assert.notNull(url, "url is missing");
        try {
            new URL(url);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Illegal URL: '" + url + "'", e);
        }
    }

    @Override
    public boolean isSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
