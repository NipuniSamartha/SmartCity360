package com.smartcity.test;

import com.smartcity.pattern.interpreter.ComparisonExpression;
import com.smartcity.pattern.interpreter.Expression;
import com.smartcity.pattern.interpreter.PolicyContext;
import com.smartcity.pattern.interpreter.PolicyDslParser;
import com.smartcity.pattern.interpreter.TimeRangeExpression;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test suite for Part E - Interpreter Pattern.
 * Verifies DSL parsing, AST structure, terminal and non-terminal evaluation.
 */
public class InterpreterPatternTest {

    @Test
    @DisplayName("Test ComparisonExpression for numeric and string values")
    public void testComparisonExpression() {
        PolicyContext context = new PolicyContext();
        context.setVariable("noiseLevel", 65.0);
        context.setVariable("zone", "RESIDENTIAL");

        Expression noiseCheck = new ComparisonExpression("noiseLevel", ">", "55.0");
        assertTrue(noiseCheck.interpret(context));

        Expression quietCheck = new ComparisonExpression("noiseLevel", "<", "50.0");
        assertFalse(quietCheck.interpret(context));

        Expression zoneCheck = new ComparisonExpression("zone", "==", "RESIDENTIAL");
        assertTrue(zoneCheck.interpret(context));

        Expression notIndustrial = new ComparisonExpression("zone", "!=", "INDUSTRIAL");
        assertTrue(notIndustrial.interpret(context));
    }

    @Test
    @DisplayName("Test TimeRangeExpression for standard and overnight intervals")
    public void testTimeRangeExpression() {
        PolicyContext context = new PolicyContext();
        context.setVariable("hour", 23);

        // Standard daytime window: 8 to 17
        Expression dayWindow = new TimeRangeExpression("hour", 8, 17);
        assertFalse(dayWindow.interpret(context));

        // Overnight quiet window: 22 to 6
        Expression nightWindow = new TimeRangeExpression("hour", 22, 6);
        assertTrue(nightWindow.interpret(context));
    }

    @Test
    @DisplayName("Test PolicyDslParser parses compound rule with AND / BETWEEN")
    public void testDslParserCompoundAnd() {
        String ruleDsl = "zone == 'RESIDENTIAL' AND hour BETWEEN 22 AND 6 AND noiseLevel > 55.0";
        Expression ast = PolicyDslParser.parse(ruleDsl);

        // Context 1: Nighttime violation
        PolicyContext violationContext = new PolicyContext("RESIDENTIAL", 23, 62.0, false, "SEDAN", 50, 40.0);
        assertTrue(ast.interpret(violationContext), "Should trigger violation for 62 dB at 23:00 in RESIDENTIAL zone");

        // Context 2: Daytime in residential (hour = 14) -> Compliant
        PolicyContext dayContext = new PolicyContext("RESIDENTIAL", 14, 62.0, false, "SEDAN", 50, 40.0);
        assertFalse(ast.interpret(dayContext), "Should NOT trigger during daytime hours");

        // Context 3: Quiet night in residential (noise = 45 dB) -> Compliant
        PolicyContext quietContext = new PolicyContext("RESIDENTIAL", 23, 45.0, false, "SEDAN", 50, 40.0);
        assertFalse(ast.interpret(quietContext), "Should NOT trigger when noise is below 55 dB");
    }

    @Test
    @DisplayName("Test PolicyDslParser parses complex rule with OR, AND, and Parentheses")
    public void testDslParserComplexOrAndParentheses() {
        String ruleDsl = "airQualityAqi > 120 OR (zone == 'DOWNTOWN' AND hour BETWEEN 7 AND 9)";
        Expression ast = PolicyDslParser.parse(ruleDsl);

        // Sub-clause 1 matches (airQualityAqi = 145)
        PolicyContext smogContext = new PolicyContext("SUBURB", 12, 40.0, false, "SEDAN", 145, 50.0);
        assertTrue(ast.interpret(smogContext));

        // Sub-clause 2 matches (Downtown morning rush hour: 8:00)
        PolicyContext rushContext = new PolicyContext("DOWNTOWN", 8, 40.0, false, "SEDAN", 70, 30.0);
        assertTrue(ast.interpret(rushContext));

        // Neither matches
        PolicyContext cleanContext = new PolicyContext("DOWNTOWN", 14, 40.0, false, "SEDAN", 70, 30.0);
        assertFalse(ast.interpret(cleanContext));
    }

    @Test
    @DisplayName("Test PolicyDslParser handles NOT unary negation")
    public void testDslParserUnaryNot() {
        String ruleDsl = "NOT (zone == 'INDUSTRIAL') AND noiseLevel > 60.0";
        Expression ast = PolicyDslParser.parse(ruleDsl);

        PolicyContext resContext = new PolicyContext("RESIDENTIAL", 12, 65.0, false, "SEDAN", 50, 40.0);
        assertTrue(ast.interpret(resContext));

        PolicyContext indContext = new PolicyContext("INDUSTRIAL", 12, 65.0, false, "SEDAN", 50, 40.0);
        assertFalse(ast.interpret(indContext));
    }
}
