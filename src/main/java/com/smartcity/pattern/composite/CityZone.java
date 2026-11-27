package com.smartcity.pattern.composite;

import com.smartcity.model.ZoneType;

/**
 * Composite node representing the Top-Level Municipal Entity (City).
 */
public class CityZone extends ZoneComposite {
    private static final long serialVersionUID = 1L;

    public CityZone(String id, String name) {
        super(id, name, ZoneType.CITY);
    }
}
