package com.smartcity.pattern.composite;

import com.smartcity.model.ZoneMetrics;
import com.smartcity.model.ZoneType;

import java.io.Serializable;
import java.util.List;

/**
 * Component Interface for the Composite Pattern (Part B).
 * Defines uniform operations applicable identically to leaves (Buildings)
 * and compositions (Streets, Districts, Entire City).
 * 
 * DESIGN PATTERN JUSTIFICATION:
 * The Composite Pattern allows clients to treat individual building facilities and 
 * hierarchical aggregations (Districts, Streets, City) uniformly. Operations like
 * "shutdownPower" or "reportEnergyUsageKw" invoke the identical method signature 
 * regardless of whether applied to a single skyscraper or an entire metropolis.
 */
public interface ZoneComponent extends Serializable {

    String getId();

    String getName();

    ZoneType getType();

    /**
     * Uniform command: Shuts down electrical power at this zone node.
     * If invoked on a composite, recursively halts power across all descendants.
     */
    void shutdownPower();

    /**
     * Uniform command: Restores electrical grid connectivity at this zone node.
     * Recursively re-activates power across all descendant components.
     */
    void restorePower();

    /**
     * Checks if power is actively flowing to this component.
     * For a composite, returns true if at least one child is energized.
     */
    boolean isPowerActive();

    /**
     * Uniform operation: Reports current electrical consumption in Kilowatts (kW).
     * For composites, recursively sums energy consumption of all nested components.
     */
    double reportEnergyUsageKw();

    /**
     * Uniform operation: Computes detailed infrastructure metrics across the subtree.
     */
    ZoneMetrics getAggregatedMetrics();

    /**
     * Adds a child zone component (supported on composites, throws exception on leaves).
     */
    void add(ZoneComponent component);

    /**
     * Removes a child zone component.
     */
    void remove(ZoneComponent component);

    /**
     * Retrieves direct children of this zone.
     */
    List<ZoneComponent> getChildren();

    /**
     * Recursively locates a component by its unique identifier.
     */
    ZoneComponent findById(String targetId);
}
