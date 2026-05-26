package de.cronn.jira.sync.mapping;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import de.cronn.jira.sync.service.JiraService;

@Component
public class DefaultTicketReferenceReplacer implements TicketReferenceReplacer {

    private static final String SEP = "\\s|[:?!…;\\.]";

    @Override
    public String replaceTicketReferences(String inputText, JiraService jiraService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String buildProjectsPattern(JiraService jiraService) {
        return "(" + jiraService.getProjects().stream().map(project -> Pattern.quote(project.getKey())).collect(Collectors.joining("|")) + ")";
    }

    private String buildUserLink(JiraService jiraService, String issueKey) {
        String baseUrl = jiraService.getServerInfo().getBaseUrl();
        return baseUrl + (baseUrl.endsWith("/") ? "" : "/") + "browse/" + issueKey;
    }
}
