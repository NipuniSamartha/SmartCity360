package com.smartcity.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Result produced by interpreting a Policy Rule against current contextual telemetry.
 */
public class PolicyEvaluationResult implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private String ruleId;
    private String ruleName;
    private String dslExpression;
    private boolean matched;
    private String resultStatus;
    private String message;
    private String triggeredAction;
    private String evaluationTrace;
    private LocalDateTime evaluatedAt;

    public PolicyEvaluationResult() {
        this.evaluatedAt = LocalDateTime.now();
    }

    public String getFormattedTime() {
        return evaluatedAt != null ? evaluatedAt.format(FORMATTER) : "";
    }

    public String getRuleId() {
        return ruleId;
    }

    public void setRuleId(String ruleId) {
        this.ruleId = ruleId;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getDslExpression() {
        return dslExpression;
    }

    public void setDslExpression(String dslExpression) {
        this.dslExpression = dslExpression;
    }

    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }

    public String getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(String resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTriggeredAction() {
        return triggeredAction;
    }

    public void setTriggeredAction(String triggeredAction) {
        this.triggeredAction = triggeredAction;
    }

    public String getEvaluationTrace() {
        return evaluationTrace;
    }

    public void setEvaluationTrace(String evaluationTrace) {
        this.evaluationTrace = evaluationTrace;
    }

    public LocalDateTime getEvaluatedAt() {
        return evaluatedAt;
    }

    public void setEvaluatedAt(LocalDateTime evaluatedAt) {
        this.evaluatedAt = evaluatedAt;
    }
}
