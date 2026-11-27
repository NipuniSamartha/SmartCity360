package com.smartcity.pattern.interpreter;

/**
 * Non-Terminal Expression in the Interpreter Pattern (Part E).
 * Combines two child expressions with logical OR.
 */
public class OrExpression implements Expression {
    private static final long serialVersionUID = 1L;

    private final Expression left;
    private final Expression right;

    public OrExpression(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("Sub-expressions in OrExpression cannot be null.");
        }
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(PolicyContext context) {
        // Short-circuit logical OR
        return left.interpret(context) || right.interpret(context);
    }

    @Override
    public String toDslString() {
        return "(" + left.toDslString() + " OR " + right.toDslString() + ")";
    }

    public Expression getLeft() {
        return left;
    }

    public Expression getRight() {
        return right;
    }
}
