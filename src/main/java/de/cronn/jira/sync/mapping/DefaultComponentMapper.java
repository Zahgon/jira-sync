package de.cronn.jira.sync.mapping;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import de.cronn.jira.sync.MapUtils;
import de.cronn.jira.sync.config.JiraProjectSync;
import de.cronn.jira.sync.domain.JiraComponent;
import de.cronn.jira.sync.service.JiraService;

@Component
public class DefaultComponentMapper implements ComponentMapper {

    private static final Logger log = LoggerFactory.getLogger(DefaultComponentMapper.class);

    @Override
    public Set<JiraComponent> mapSourceToTarget(JiraService jiraService, Collection<JiraComponent> componentsToMap, JiraProjectSync projectSync) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<JiraComponent> mapTargetToSource(JiraService jiraService, Collection<JiraComponent> componentsToMap, JiraProjectSync projectSync) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
