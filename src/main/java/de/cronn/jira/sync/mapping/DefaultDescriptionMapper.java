package de.cronn.jira.sync.mapping;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import de.cronn.jira.sync.config.DescriptionMappingConfig;
import de.cronn.jira.sync.config.JiraSyncConfig;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.domain.JiraIssueFields;
import de.cronn.jira.sync.service.JiraService;

@Component
public class DefaultDescriptionMapper implements DescriptionMapper {

    private static final Pattern PANEL_PATTERN = Pattern.compile("\\{panel[^\\\\}]*\\}.*?\\{panel\\}\\s*", Pattern.DOTALL);

    private static final Pattern PANEL_START_PATTERN = Pattern.compile("\\{(panel[^\\\\}]*)\\}");

    private UsernameReplacer usernameReplacer;

    private TicketReferenceReplacer ticketReferenceReplacer;

    private JiraSyncConfig jiraSyncConfig;

    @Autowired
    public void setUsernameReplacer(UsernameReplacer usernameReplacer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Autowired
    public void setTicketReferenceReplacer(TicketReferenceReplacer ticketReferenceReplacer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Autowired
    public void setJiraSyncConfig(JiraSyncConfig jiraSyncConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String mapSourceDescription(JiraIssue sourceIssue, JiraService jiraSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDescription(JiraIssue sourceIssue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String mapTargetDescription(JiraIssue sourceIssue, JiraIssue targetIssue, JiraService jiraSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String normalizeDescription(String description) {
        if (description == null) {
            return null;
        }
        return description.replaceAll("\\r\\n", "\n").trim();
    }

    public String mapSourceDescription(String sourceDescription, JiraService jiraSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String mapTargetDescription(String sourceDescription, String targetDescription, JiraService jiraSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
