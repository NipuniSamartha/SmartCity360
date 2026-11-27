package com.smartcity.pattern.interpreter;

/**
 * Non-Terminal Expression in the Interpreter Pattern (Part E).
 * Performs logical negation (NOT) on a child expression.
 */
public class NotExpression implements Expression {
    private static final long serialVersionUID = 1L;

    private final Expression expression;

    public NotExpression(Expression expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Sub-expression in NotExpression cannot be null.");
        }
        this.expression = expression;
    }

    @Override
    public boolean interpret(PolicyContext context) {
        return !expression.interpret(context);
    }

    @Override
    public String toDslString() {
        return "NOT(" + expression.toDslString() + ")";
    }

    public Expression getExpression() {
        return expression;
    }
}
