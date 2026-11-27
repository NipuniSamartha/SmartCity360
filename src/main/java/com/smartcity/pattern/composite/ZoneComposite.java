package com.smartcity.pattern.composite;

import com.smartcity.model.ZoneMetrics;
import com.smartcity.model.ZoneType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Composite Component in the Composite Pattern (Part B).
 * Aggregates child ZoneComponents (which may themselves be composites or leaf buildings).
 * Executes uniform operations recursively across all child elements.
 */
public class ZoneComposite implements ZoneComponent {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String name;
    private final ZoneType type;
    private final List<ZoneComponent> children;

    public ZoneComposite(String id, String name, ZoneType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.children = new CopyOnWriteArrayList<>();
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public ZoneType getType() {
        return type;
    }

    @Override
    public void shutdownPower() {
        // Uniform command: Recursively command all nested components to shut down
        for (ZoneComponent child : children) {
            child.shutdownPower();
        }
    }

    @Override
    public void restorePower() {
        // Uniform command: Recursively restore grid energization to all children
        for (ZoneComponent child : children) {
            child.restorePower();
        }
    }

    @Override
    public boolean isPowerActive() {
        if (children.isEmpty()) {
            return false;
        }
        // Considered active if at least one child zone or building has active power
        for (ZoneComponent child : children) {
            if (child.isPowerActive()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public double reportEnergyUsageKw() {
        // Uniform operation: Recursively sum energy across the subtree
        double totalKw = 0.0;
        for (ZoneComponent child : children) {
            totalKw += child.reportEnergyUsageKw();
        }
        return totalKw;
    }

    @Override
    public ZoneMetrics getAggregatedMetrics() {
        int totalBuildings = 0;
        int onlineBuildings = 0;
        int offlineBuildings = 0;
        double totalPowerKw = 0.0;
        double totalDailyKWh = 0.0;
        int totalSensors = 0;
        double totalBackupKw = 0.0;

        for (ZoneComponent child : children) {
            ZoneMetrics childMetrics = child.getAggregatedMetrics();
            totalBuildings += childMetrics.getTotalBuildings();
            onlineBuildings += childMetrics.getOnlineBuildings();
            offlineBuildings += childMetrics.getOfflineBuildings();
            totalPowerKw += childMetrics.getTotalPowerConsumptionKw();
            totalDailyKWh += childMetrics.getDailyEnergyKWh();
            totalSensors += childMetrics.getActiveSensors();
            totalBackupKw += childMetrics.getBackupGeneratorCapacityKw();
        }

        return new ZoneMetrics(
            totalBuildings,
            onlineBuildings,
            offlineBuildings,
            totalPowerKw,
            totalDailyKWh,
            totalSensors,
            totalBackupKw
        );
    }

    @Override
    public void add(ZoneComponent component) {
        if (component != null && !children.contains(component)) {
            children.add(component);
        }
    }

    @Override
    public void remove(ZoneComponent component) {
        if (component != null) {
            children.remove(component);
        }
    }

    @Override
    public List<ZoneComponent> getChildren() {
        return Collections.unmodifiableList(new ArrayList<>(children));
    }

    @Override
    public ZoneComponent findById(String targetId) {
        if (this.id.equalsIgnoreCase(targetId)) {
            return this;
        }
        for (ZoneComponent child : children) {
            ZoneComponent match = child.findById(targetId);
            if (match != null) {
                return match;
            }
        }
        return null;
    }
}
