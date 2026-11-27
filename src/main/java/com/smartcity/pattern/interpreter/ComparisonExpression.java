package com.smartcity.pattern.interpreter;

/**
 * Terminal Expression for the Interpreter Pattern (Part E).
 * Evaluates binary comparison operators (>, >=, <, <=, ==, !=)
 * between a context variable and a literal numeric or string value.
 * 
 * Example: "noiseLevel > 55.0", "hour >= 22", "zone == 'RESIDENTIAL'"
 */
public class ComparisonExpression implements Expression {
    private static final long serialVersionUID = 1L;

    private final String variableName;
    private final String operator;
    private final String literalValue;

    public ComparisonExpression(String variableName, String operator, String literalValue) {
        this.variableName = variableName.trim();
        this.operator = operator.trim();
        this.literalValue = literalValue != null ? literalValue.trim().replace("'", "").replace("\"", "") : "";
    }

    @Override
    public boolean interpret(PolicyContext context) {
        if (context == null) return false;

        Double contextNum = context.getNumeric(variableName);
        Double literalNum = tryParseDouble(literalValue);

        // Numeric comparison branch
        if (contextNum != null && literalNum != null) {
            switch (operator) {
                case ">":  return contextNum > literalNum;
                case ">=": return contextNum >= literalNum;
                case "<":  return contextNum < literalNum;
                case "<=": return contextNum <= literalNum;
                case "==": return Math.abs(contextNum - literalNum) < 0.0001;
                case "!=": return Math.abs(contextNum - literalNum) >= 0.0001;
                default:
                    throw new UnsupportedOperationException("Unknown numeric operator: " + operator);
            }
        }

        // String comparison branch
        String contextStr = context.getString(variableName);
        switch (operator) {
            case "==":
                return contextStr.equalsIgnoreCase(literalValue);
            case "!=":
                return !contextStr.equalsIgnoreCase(literalValue);
            default:
                // Non-numeric types only support equality
                return false;
        }
    }

    @Override
    public String toDslString() {
        return variableName + " " + operator + " '" + literalValue + "'";
    }

    private Double tryParseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return null;
        }
    }

    public String getVariableName() {
        return variableName;
    }

    public String getOperator() {
        return operator;
    }

    public String getLiteralValue() {
        return literalValue;
    }
}
