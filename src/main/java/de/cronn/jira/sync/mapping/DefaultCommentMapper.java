package de.cronn.jira.sync.mapping;

import java.time.Clock;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import de.cronn.jira.sync.config.CommentMappingConfig;
import de.cronn.jira.sync.config.JiraSyncConfig;
import de.cronn.jira.sync.domain.JiraComment;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.service.JiraService;

@Component
public class DefaultCommentMapper implements CommentMapper {

    private static final String TAB_PANEL_PAGE_ID = "com.atlassian.jira.plugin.system.issuetabpanels:comment-tabpanel";

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z", Locale.ENGLISH);

    private static final String THIS_COMMENT_WAS_ADDED_BEHIND_TIME = "This comment was added behind time";

    private Clock clock;

    private UsernameReplacer usernameReplacer;

    private TicketReferenceReplacer ticketReferenceReplacer;

    private JiraSyncConfig jiraSyncConfig;

    @Autowired
    public void setClock(Clock clock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Autowired
    public void setUsernameReplacer(UsernameReplacer usernameReplacer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Autowired
    public void setJiraSyncConfig(JiraSyncConfig jiraSyncConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Autowired
    public void setTicketReferenceReplacer(TicketReferenceReplacer ticketReferenceReplacer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String map(JiraIssue sourceIssue, JiraComment comment, JiraService jiraSource, boolean behindTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean wasAddedBehindTime(JiraComment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getPanelColors(boolean outOfOrder) {
        CommentMappingConfig config = jiraSyncConfig.getCommentMapping();
        final String titleBackgroundColor;
        final String backgroundColor;
        if (outOfOrder) {
            titleBackgroundColor = config.getOutOfOrderTitleBackgroundColor();
            backgroundColor = config.getOutOfOrderBackgroundColor();
        } else {
            titleBackgroundColor = config.getTitleBackgroundColor();
            backgroundColor = config.getBackgroundColor();
        }
        return "titleBGColor=" + titleBackgroundColor + "|bgColor=" + backgroundColor;
    }

    @Override
    public boolean isMapped(JiraComment commentInSource, String commentTextInTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String buildCommentLink(JiraService jiraSource, String originalCommentId, String sourceKey) {
        String baseUrl = getBaseUrl(jiraSource);
        return baseUrl + "browse/" + sourceKey + "?focusedCommentId=" + originalCommentId + "&page=" + TAB_PANEL_PAGE_ID + "#comment-" + originalCommentId;
    }

    private String getBaseUrl(JiraService jiraSource) {
        String baseUrl = jiraSource.getServerInfo().getBaseUrl();
        return baseUrl + (baseUrl.endsWith("/") ? "" : "/");
    }

    private String getIssueKey(JiraIssue issue) {
        String key = issue.getKey();
        Assert.notNull(key, "key must not be null");
        return key;
    }

    private String getDateString(JiraComment comment) {
        ZonedDateTime created = comment.getCreated();
        String createdDate = formatDate(created);
        if (comment.getUpdated().isAfter(created)) {
            return createdDate + " (Updated: " + formatDate(comment.getUpdated()) + ")";
        } else {
            return createdDate;
        }
    }

    private String formatDate(ZonedDateTime zonedDateTime) {
        Assert.notNull(zonedDateTime, "zonedDateTime must not be null");
        return DATE_TIME_FORMATTER.format(zonedDateTime.withZoneSameInstant(clock.getZone()));
    }

    private String getOriginalCommentId(JiraComment comment) {
        String originalCommentId = comment.getId();
        Assert.notNull(originalCommentId, "originalCommentId must not be null");
        return originalCommentId;
    }

    private String getAuthorDisplayName(JiraComment comment) {
        String author = comment.getAuthor().getDisplayName();
        Assert.notNull(author, "author must not be null");
        return author;
    }
}
