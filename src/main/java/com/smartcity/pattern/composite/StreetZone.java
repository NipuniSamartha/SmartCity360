package com.smartcity.pattern.composite;

import com.smartcity.model.ZoneType;

/**
 * Composite node representing a municipal Street containing Building facilities.
 */
public class StreetZone extends ZoneComposite {
    private static final long serialVersionUID = 1L;

    public StreetZone(String id, String name) {
        super(id, name, ZoneType.STREET);
    }
}
