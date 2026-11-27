package com.smartcity.pattern.composite;

import com.smartcity.model.ZoneType;

/**
 * Composite node representing an intermediate administrative District.
 */
public class DistrictZone extends ZoneComposite {
    private static final long serialVersionUID = 1L;

    public DistrictZone(String id, String name) {
        super(id, name, ZoneType.DISTRICT);
    }
}
