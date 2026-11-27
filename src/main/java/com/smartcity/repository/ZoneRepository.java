package com.smartcity.repository;

import com.smartcity.model.ZoneType;
import com.smartcity.pattern.composite.BuildingZone;
import com.smartcity.pattern.composite.CityZone;
import com.smartcity.pattern.composite.DistrictZone;
import com.smartcity.pattern.composite.StreetZone;
import com.smartcity.pattern.composite.ZoneComponent;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory thread-safe repository managing the hierarchical smart zone tree (Part B).
 */
public class ZoneRepository {

    private ZoneComponent rootCity;

    public ZoneRepository() {
        seedSampleData();
    }

    public synchronized void seedSampleData() {
        // Root Metropolis
        CityZone city = new CityZone("ZONE-CITY-01", "Metro City 360 Metropolis");

        // District 1: Downtown Financial
        DistrictZone downtown = new DistrictZone("ZONE-DIST-01", "Downtown Financial & Civic District");
        StreetZone grandAve = new StreetZone("ZONE-STR-01", "Grand Avenue");
        grandAve.add(new BuildingZone("BLD-001", "Metro City Hall & Civic Center", "Civic / Admin", 1250.0, 180.0, 320, 750.0));
        grandAve.add(new BuildingZone("BLD-002", "First Central Commercial Bank Tower", "Commercial Banking", 890.0, 95.0, 180, 500.0));
        grandAve.add(new BuildingZone("BLD-003", "Grand Metropolitan Plaza Hotel", "Hospitality", 620.0, 75.0, 140, 350.0));

        StreetZone marketSt = new StreetZone("ZONE-STR-02", "Market Street Commercial Arcade");
        marketSt.add(new BuildingZone("BLD-004", "Metro Galleria Mall & Superstore", "Retail", 740.0, 85.0, 210, 400.0));
        marketSt.add(new BuildingZone("BLD-005", "Stock Exchange Plaza Office", "Financial Office", 580.0, 60.0, 160, 300.0));

        downtown.add(grandAve);
        downtown.add(marketSt);

        // District 2: Innovation & Tech Park
        DistrictZone techDistrict = new DistrictZone("ZONE-DIST-02", "Innovation & Technology Park");
        StreetZone turingBlvd = new StreetZone("ZONE-STR-03", "Alan Turing Boulevard");
        turingBlvd.add(new BuildingZone("BLD-006", "UrbanTech Solutions HQ & Cloud Lab", "Tech Center", 1100.0, 120.0, 450, 800.0));
        turingBlvd.add(new BuildingZone("BLD-007", "Advanced Cybernetics Institute", "Research Lab", 690.0, 80.0, 260, 450.0));

        StreetZone siliconWay = new StreetZone("ZONE-STR-04", "Silicon Way Innovation Corridor");
        siliconWay.add(new BuildingZone("BLD-008", "SmartGrid Master Control Substation", "Critical Infrastructure", 450.0, 50.0, 500, 1000.0));

        techDistrict.add(turingBlvd);
        techDistrict.add(siliconWay);

        // District 3: Green Valley Residential
        DistrictZone greenValley = new DistrictZone("ZONE-DIST-03", "Green Valley Eco-Residential District");
        StreetZone mapleTerrace = new StreetZone("ZONE-STR-05", "Maple Terrace Avenue");
        mapleTerrace.add(new BuildingZone("BLD-009", "Green Valley Community Elementary", "Educational", 310.0, 30.0, 95, 150.0));
        mapleTerrace.add(new BuildingZone("BLD-010", "Parkview Eco-Apartments Tower A", "Residential", 420.0, 40.0, 130, 200.0));
        mapleTerrace.add(new BuildingZone("BLD-011", "Parkview Eco-Apartments Tower B", "Residential", 410.0, 40.0, 125, 200.0));

        greenValley.add(mapleTerrace);

        // District 4: Harbor & Maritime Logistics
        DistrictZone harbor = new DistrictZone("ZONE-DIST-04", "Harbor & Maritime Logistics Hub");
        StreetZone docksideWay = new StreetZone("ZONE-STR-06", "Dockside Maritime Highway");
        docksideWay.add(new BuildingZone("BLD-012", "Harbor Container Terminal HQ", "Logistics", 1450.0, 200.0, 380, 900.0));
        docksideWay.add(new BuildingZone("BLD-013", "Maritime Automated Cold Storage", "Industrial Storage", 880.0, 110.0, 190, 600.0));

        harbor.add(docksideWay);

        // Assemble Metropolis root
        city.add(downtown);
        city.add(techDistrict);
        city.add(greenValley);
        city.add(harbor);

        this.rootCity = city;
    }

    public synchronized ZoneComponent getRootCity() {
        return rootCity;
    }

    public synchronized ZoneComponent findById(String id) {
        if (rootCity == null) return null;
        return rootCity.findById(id);
    }

    public synchronized List<ZoneComponent> getAllDistricts() {
        if (rootCity == null) return new ArrayList<>();
        return rootCity.getChildren();
    }

    public synchronized boolean addBuilding(String parentStreetId, BuildingZone building) {
        ZoneComponent parent = findById(parentStreetId);
        if (parent != null && parent.getType() == ZoneType.STREET) {
            parent.add(building);
            return true;
        }
        return false;
    }
}
