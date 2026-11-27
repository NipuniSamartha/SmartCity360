package com.smartcity.pattern.interpreter;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Context container for the Interpreter Pattern (Part E).
 * Stores the runtime ambient city variables against which municipal policy DSL rules are evaluated.
 */
public class PolicyContext implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, Object> variables = new HashMap<>();

    public PolicyContext() {}

    public PolicyContext(String zone, int hour, double noiseLevel, boolean isWeekend, 
                         String vehicleType, int airQualityAqi, double speedKmh) {
        setVariable("zone", zone);
        setVariable("hour", hour);
        setVariable("noiseLevel", noiseLevel);
        setVariable("isWeekend", isWeekend);
        setVariable("vehicleType", vehicleType);
        setVariable("airQualityAqi", airQualityAqi);
        setVariable("speedKmh", speedKmh);
    }

    public void setVariable(String name, Object value) {
        if (name != null) {
            variables.put(name.toLowerCase().trim(), value);
        }
    }

    public Object getVariable(String name) {
        if (name == null) return null;
        return variables.get(name.toLowerCase().trim());
    }

    public Double getNumeric(String name) {
        Object val = getVariable(name);
        if (val == null) return null;
        if (val instanceof Number) {
            return ((Number) val).doubleValue();
        }
        try {
            return Double.parseDouble(val.toString().trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String getString(String name) {
        Object val = getVariable(name);
        return val != null ? val.toString().trim() : "";
    }

    public Boolean getBoolean(String name) {
        Object val = getVariable(name);
        if (val instanceof Boolean) {
            return (Boolean) val;
        }
        if (val != null) {
            return Boolean.parseBoolean(val.toString().trim());
        }
        return false;
    }

    public Map<String, Object> getVariables() {
        return new HashMap<>(variables);
    }
}
