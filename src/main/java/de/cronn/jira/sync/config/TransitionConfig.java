package de.cronn.jira.sync.config;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import de.cronn.jira.sync.domain.JiraIssue;
import de.cronn.jira.sync.domain.JiraIssueType;

public class TransitionConfig {

    private Set<String> sourceStatusIn = new LinkedHashSet<>();

    private Set<String> targetStatusIn = new LinkedHashSet<>();

    private String sourceStatusToSet;

    private String targetStatusToSet;

    private boolean copyResolutionToSource = false;

    private boolean copyFixVersionsToSource = false;

    private boolean onlyIfAssignedInTarget = false;

    private boolean assignToMyselfInSource = false;

    private boolean triggerIfIssueWasMovedBetweenProjects = false;

    private Context onlyIfStatusTransitionNewerIn = null;

    private Map<String, Map<String, String>> customFieldsToCopyFromTargetToSource = new LinkedHashMap<>();

    public TransitionConfig() {
    }

    public Set<String> getSourceStatusIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceStatusIn(Set<String> sourceStatusIn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetStatusIn(Set<String> targetStatusIn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSourceStatusToSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSourceStatusToSet(String sourceStatusToSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetStatusToSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTargetStatusToSet(String targetStatusToSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCopyResolutionToSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCopyResolutionToSource(boolean copyResolutionToSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCopyFixVersionsToSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCopyFixVersionsToSource(boolean copyFixVersionsToSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOnlyIfAssignedInTarget(boolean onlyIfAssignedInTarget) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOnlyIfAssignedInTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignToMyselfInSource(boolean assignToMyselfInSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAssignToMyselfInSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getTargetStatusIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTriggerIfIssueWasMovedBetweenProjects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTriggerIfIssueWasMovedBetweenProjects(boolean triggerIfIssueWasMovedBetweenProjects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustomFieldsToCopyFromTargetToSource(Map<String, Map<String, String>> customFieldsToCopyFromTargetToSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Map<String, String>> getCustomFieldsToCopyFromTargetToSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getCustomFieldsToCopyFromTargetToSource(JiraIssue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, String> getCustomFieldsToCopyFromTargetToSource(JiraIssueType issueType) {
        return getCustomFieldsToCopyFromTargetToSource().getOrDefault(issueType.getName(), Collections.emptyMap());
    }

    public Context getOnlyIfStatusTransitionNewerIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOnlyIfStatusTransitionNewerIn(Context onlyIfStatusTransitionNewerIn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
