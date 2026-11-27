package com.smartcity.service;

import com.smartcity.model.PolicyEvaluationResult;
import com.smartcity.model.PolicyRule;
import com.smartcity.pattern.interpreter.Expression;
import com.smartcity.pattern.interpreter.PolicyContext;
import com.smartcity.pattern.interpreter.PolicyDslParser;
import com.smartcity.repository.PolicyRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Service managing municipal policy rules and evaluating them using the Interpreter Pattern (Part E).
 */
public class PolicyInterpreterService {

    private final PolicyRepository policyRepository;

    public PolicyInterpreterService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public List<PolicyRule> getAllPolicies() {
        return policyRepository.findAll();
    }

    public PolicyRule getPolicyById(String id) {
        return policyRepository.findById(id);
    }

    /**
     * Evaluates all active policy rules against the given telemetry context.
     */
    public List<PolicyEvaluationResult> evaluateAll(PolicyContext context) {
        List<PolicyEvaluationResult> results = new ArrayList<>();
        for (PolicyRule rule : policyRepository.findAll()) {
            if (rule.isActive()) {
                results.add(evaluateRule(rule, context));
            }
        }
        return results;
    }

    /**
     * Evaluates a single stored rule against context.
     */
    public PolicyEvaluationResult evaluateRule(PolicyRule rule, PolicyContext context) {
        PolicyEvaluationResult result = new PolicyEvaluationResult();
        result.setRuleId(rule.getId());
        result.setRuleName(rule.getName());
        result.setDslExpression(rule.getDslExpression());

        try {
            // Parse DSL string into Abstract Syntax Tree (AST) of Expressions
            Expression ast = PolicyDslParser.parse(rule.getDslExpression());
            boolean matched = ast.interpret(context);

            result.setMatched(matched);
            result.setEvaluationTrace("AST Parsed: " + ast.toDslString() + " ==> Evaluation: " + (matched ? "MATCHED (TRUE)" : "NO MATCH (FALSE)"));

            if (matched) {
                result.setResultStatus("TRIGGERED / VIOLATION");
                result.setMessage("Policy rule conditions met. Action required.");
                result.setTriggeredAction(rule.getPenaltyOrAction());
            } else {
                result.setResultStatus("COMPLIANT");
                result.setMessage("Conditions not met. Operations within permitted thresholds.");
                result.setTriggeredAction("None (Standard Operations)");
            }
        } catch (Exception e) {
            result.setMatched(false);
            result.setResultStatus("PARSER / EVALUATION ERROR");
            result.setMessage("Failed to interpret DSL: " + e.getMessage());
            result.setTriggeredAction("Review rule syntax");
            result.setEvaluationTrace("Error during interpretation: " + e.getMessage());
        }

        return result;
    }

    /**
     * Evaluates an ad-hoc custom DSL expression entered by the user.
     */
    public PolicyEvaluationResult evaluateCustomDsl(String customDsl, PolicyContext context) {
        PolicyEvaluationResult result = new PolicyEvaluationResult();
        result.setRuleId("CUSTOM-AD-HOC");
        result.setRuleName("Custom Municipal Rule Evaluation");
        result.setDslExpression(customDsl);

        try {
            Expression ast = PolicyDslParser.parse(customDsl);
            boolean matched = ast.interpret(context);

            result.setMatched(matched);
            result.setEvaluationTrace("AST Generated: " + ast.toDslString() + " ==> Result: " + matched);
            result.setResultStatus(matched ? "EVALUATED TRUE" : "EVALUATED FALSE");
            result.setMessage(matched ? "Context matches expression." : "Context does not match expression.");
            result.setTriggeredAction(matched ? "Trigger policy consequence." : "No action triggered.");
        } catch (Exception e) {
            result.setMatched(false);
            result.setResultStatus("SYNTAX ERROR");
            result.setMessage("Syntax error in DSL: " + e.getMessage());
            result.setTriggeredAction("Fix expression syntax");
            result.setEvaluationTrace("Parsing aborted: " + e.getMessage());
        }

        return result;
    }

    public void addPolicy(PolicyRule rule) {
        policyRepository.save(rule);
    }

    public void toggleActive(String id) {
        policyRepository.toggleActive(id);
    }

    public void resetPolicies() {
        policyRepository.seedSampleData();
    }

    public PolicyRepository getPolicyRepository() {
        return policyRepository;
    }
}
