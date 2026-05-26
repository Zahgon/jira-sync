package de.cronn.jira.sync.mapping;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;
import de.cronn.jira.sync.domain.JiraUser;
import de.cronn.jira.sync.service.JiraService;

@Component
public class DefaultUsernameReplacer implements UsernameReplacer {

    private static final Pattern USERNAME_PATTERN = Pattern.compile("\\[~([a-zA-Z0-9_.-]+)\\]");

    @Override
    public String replaceUsernames(String inputText, JiraService jiraService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String buildUserLink(JiraService jiraService, String username) {
        String baseUrl = jiraService.getServerInfo().getBaseUrl();
        return baseUrl + (baseUrl.endsWith("/") ? "" : "/") + "secure/ViewProfile.jspa?name=" + username;
    }
}
