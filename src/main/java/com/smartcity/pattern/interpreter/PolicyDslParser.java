package com.smartcity.pattern.interpreter;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Recursive Descent Parser for Municipal Policy DSL Rules (Part E).
 * Translates mini-language rule strings into an executable Abstract Syntax Tree (AST) of Expressions.
 * 
 * GRAMMAR:
 *   Expression   := OrExpr
 *   OrExpr       := AndExpr ( "OR" AndExpr )*
 *   AndExpr      := UnaryExpr ( "AND" UnaryExpr )*
 *   UnaryExpr    := "NOT" UnaryExpr | PrimaryExpr
 *   PrimaryExpr  := "(" Expression ")" | BetweenExpr | ComparisonExpr | BooleanLiteral
 *   BetweenExpr  := IDENTIFIER "BETWEEN" NUMBER "AND" NUMBER
 *   Comparison   := IDENTIFIER ( "==" | "!=" | ">=" | "<=" | ">" | "<" ) LITERAL
 */
public class PolicyDslParser {

    private final List<String> tokens;
    private int current = 0;

    public PolicyDslParser(String dslText) {
        this.tokens = tokenize(dslText);
        this.current = 0;
    }

    /**
     * Parses a policy DSL string and returns the root Expression of the AST.
     */
    public static Expression parse(String dslText) {
        if (dslText == null || dslText.trim().isEmpty()) {
            return new BooleanLiteralExpression(false);
        }
        PolicyDslParser parser = new PolicyDslParser(dslText);
        Expression expr = parser.parseExpression();
        if (!parser.isAtEnd()) {
            throw new IllegalArgumentException("Unexpected token after end of expression: " + parser.peek());
        }
        return expr;
    }

    private Expression parseExpression() {
        return parseOr();
    }

    private Expression parseOr() {
        Expression expr = parseAnd();

        while (match("OR")) {
            Expression right = parseAnd();
            expr = new OrExpression(expr, right);
        }

        return expr;
    }

    private Expression parseAnd() {
        Expression expr = parseUnary();

        while (match("AND")) {
            Expression right = parseUnary();
            expr = new AndExpression(expr, right);
        }

        return expr;
    }

    private Expression parseUnary() {
        if (match("NOT")) {
            Expression operand = parseUnary();
            return new NotExpression(operand);
        }
        return parsePrimary();
    }

    private Expression parsePrimary() {
        if (match("(")) {
            Expression expr = parseExpression();
            consume(")", "Expect ')' after grouping expression.");
            return expr;
        }

        if (match("TRUE")) {
            return new BooleanLiteralExpression(true);
        }
        if (match("FALSE")) {
            return new BooleanLiteralExpression(false);
        }

        // Must be an identifier for Comparison or Between expression
        if (isAtEnd()) {
            throw new IllegalArgumentException("Unexpected end of expression while parsing condition.");
        }

        String variableName = advance();

        // Check for 'BETWEEN' syntax: identifier BETWEEN start AND end
        if (match("BETWEEN")) {
            String startStr = advance();
            consume("AND", "Expect 'AND' in BETWEEN clause (e.g., hour BETWEEN 8 AND 18).");
            String endStr = advance();

            try {
                double start = Double.parseDouble(startStr);
                double end = Double.parseDouble(endStr);
                return new TimeRangeExpression(variableName, start, end);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("BETWEEN clause bounds must be numeric: " + startStr + ", " + endStr);
            }
        }

        // Standard comparison operator: ==, !=, >=, <=, >, <
        String operator = advance();
        if (!isOperator(operator)) {
            throw new IllegalArgumentException("Expected comparison operator (==, !=, >, <, >=, <=) but found: " + operator);
        }

        if (isAtEnd()) {
            throw new IllegalArgumentException("Expected literal value after operator '" + operator + "'.");
        }

        String literal = advance();
        return new ComparisonExpression(variableName, operator, literal);
    }

    private boolean isOperator(String op) {
        return op.equals("==") || op.equals("!=") || op.equals(">=") || 
               op.equals("<=") || op.equals(">")  || op.equals("<");
    }

    private boolean match(String expected) {
        if (isAtEnd()) return false;
        if (peek().equalsIgnoreCase(expected)) {
            advance();
            return true;
        }
        return false;
    }

    private void consume(String expected, String errorMessage) {
        if (!match(expected)) {
            throw new IllegalArgumentException(errorMessage + " Found: " + (isAtEnd() ? "EOF" : peek()));
        }
    }

    private String peek() {
        return tokens.get(current);
    }

    private String advance() {
        if (!isAtEnd()) current++;
        return tokens.get(current - 1);
    }

    private boolean isAtEnd() {
        return current >= tokens.size();
    }

    /**
     * Splits a DSL string into recognized tokens preserving quoted strings, operators, and parentheses.
     */
    private static List<String> tokenize(String input) {
        List<String> result = new ArrayList<>();
        // Matches parentheses, multi-char operators, single-char operators, quoted strings, or non-symbol words
        Pattern pattern = Pattern.compile("([()]|>=|<=|==|!=|>|<|'[^']*'|\"[^\"]*\"|[^\\s()><!=]+)");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            String token = matcher.group(1).trim();
            if (!token.isEmpty()) {
                result.add(token);
            }
        }
        return result;
    }
}
