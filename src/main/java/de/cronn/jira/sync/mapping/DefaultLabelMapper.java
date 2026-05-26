package de.cronn.jira.sync.mapping;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import org.springframework.stereotype.Component;
import de.cronn.jira.sync.domain.JiraIssue;

@Component
public class DefaultLabelMapper implements LabelMapper {

    @Override
    public Set<String> mapLabels(JiraIssue sourceIssue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
