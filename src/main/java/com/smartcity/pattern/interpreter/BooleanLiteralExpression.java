package com.smartcity.pattern.interpreter;

/**
 * Terminal Expression representing a constant boolean value (true/false).
 */
public class BooleanLiteralExpression implements Expression {
    private static final long serialVersionUID = 1L;

    private final boolean value;

    public BooleanLiteralExpression(boolean value) {
        this.value = value;
    }

    @Override
    public boolean interpret(PolicyContext context) {
        return value;
    }

    @Override
    public String toDslString() {
        return Boolean.toString(value).toUpperCase();
    }
}
