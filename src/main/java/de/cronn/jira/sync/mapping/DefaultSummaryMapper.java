package de.cronn.jira.sync.mapping;

import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import de.cronn.jira.sync.domain.JiraIssue;

@Component
public class DefaultSummaryMapper implements SummaryMapper {

    @Override
    public String mapSummary(JiraIssue sourceIssue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
