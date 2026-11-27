package com.smartcity.pattern.interpreter;

/**
 * Terminal Expression for the Interpreter Pattern (Part E).
 * Evaluates whether a numeric context variable falls between an inclusive start and end range.
 * Supports overnight wrap-around intervals (e.g. 22:00 to 06:00).
 * 
 * Example: "hour BETWEEN 8 AND 18" or "hour BETWEEN 22 AND 6"
 */
public class TimeRangeExpression implements Expression {
    private static final long serialVersionUID = 1L;

    private final String variableName;
    private final double startRange;
    private final double endRange;

    public TimeRangeExpression(String variableName, double startRange, double endRange) {
        this.variableName = variableName.trim();
        this.startRange = startRange;
        this.endRange = endRange;
    }

    @Override
    public boolean interpret(PolicyContext context) {
        if (context == null) return false;
        Double value = context.getNumeric(variableName);
        if (value == null) return false;

        if (startRange <= endRange) {
            // Standard daytime window: e.g. 8 to 18
            return value >= startRange && value <= endRange;
        } else {
            // Overnight wrap-around window: e.g. 22 to 6 (value >= 22 OR value <= 6)
            return value >= startRange || value <= endRange;
        }
    }

    @Override
    public String toDslString() {
        return variableName + " BETWEEN " + (int) startRange + " AND " + (int) endRange;
    }

    public String getVariableName() {
        return variableName;
    }

    public double getStartRange() {
        return startRange;
    }

    public double getEndRange() {
        return endRange;
    }
}
