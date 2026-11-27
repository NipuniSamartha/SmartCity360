package com.smartcity.pattern.interpreter;

import java.io.Serializable;

/**
 * Abstract Expression interface in the Interpreter Pattern (Part E).
 * Declares the interpret operation that each node in the Abstract Syntax Tree (AST) executes.
 * 
 * DESIGN PATTERN JUSTIFICATION:
 * Municipal regulations, parking enforcement windows, and environmental noise bylaws
 * evolve dynamically without recompiling core backend services.
 * 
 * The Interpreter Pattern defines a grammatical representation for a Domain-Specific Language (DSL)
 * along with an interpreter that evaluates city rule expressions against contextual sensor data.
 */
public interface Expression extends Serializable {

    /**
     * Interprets this expression node against the provided contextual parameters.
     * 
     * @param context Telemetry context containing ambient conditions
     * @return boolean evaluation result
     */
    boolean interpret(PolicyContext context);

    /**
     * Returns a human-readable textual representation of this AST branch.
     */
    String toDslString();
}
