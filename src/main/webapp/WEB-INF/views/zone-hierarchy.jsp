<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="common/header.jsp">
    <jsp:param name="pageTitle" value="Part B: Composite Pattern - SmartCity360" />
</jsp:include>
<jsp:include page="common/navbar.jsp" />

<div class="page-title-box">
    <div class="container-fluid px-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center">
            <div>
                <div class="mb-1">
                    <span class="badge bg-success me-2">Part B</span>
                    <span class="pattern-tag">
                        <i class="fas fa-sitemap text-success"></i> Composite Design Pattern
                    </span>
                </div>
                <h1 class="page-title">Hierarchical Structure of Smart Zones</h1>
                <p class="text-muted mb-0">
                    City &rarr; District &rarr; Street &rarr; Building: Apply uniform operations across the urban tree hierarchy.
                </p>
            </div>
            <div class="mt-2 mt-md-0 d-flex gap-2">
                <button type="button" class="btn btn-outline-primary btn-sm" data-bs-toggle="modal" data-bs-target="#addBuildingModal">
                    <i class="fas fa-plus me-1"></i> Add Facility Leaf
                </button>
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-outline-secondary btn-sm">
                    <i class="fas fa-arrow-left me-1"></i> Dashboard
                </a>
            </div>
        </div>
    </div>
</div>

<div class="container-fluid px-4 mb-5">
    <jsp:include page="common/alerts.jsp" />

    <!-- Architectural Justification Callout -->
    <div class="alert alert-light border border-success-subtle shadow-sm mb-4">
        <div class="d-flex align-items-start gap-3">
            <i class="fas fa-network-wired text-success fs-3 mt-1"></i>
            <div>
                <h6 class="fw-bold text-success mb-1">Design Pattern Selection & Architectural Justification</h6>
                <p class="mb-0 small text-secondary">
                    Managing a metropolis requires uniform administrative control across arbitrary geographic scales. 
                    The <strong>Composite Pattern</strong> unifies individual facilities (<em>BuildingZone</em> leaves) and 
                    hierarchical groupings (<em>ZoneComposite</em>: City, District, Street) under the common <code>ZoneComponent</code> interface. 
                    Commands such as <code>shutdownPower()</code>, <code>restorePower()</code>, and <code>reportEnergyUsageKw()</code> 
                    are invoked with the <strong>exact same method signature</strong> at any tier, propagating recursively through child branches 
                    without client code needing to inspect concrete types or hierarchy depths.
                </p>
            </div>
        </div>
    </div>

    <!-- Aggregated City Metrics Banner -->
    <div class="row g-3 mb-4">
        <div class="col-md-3">
            <div class="kpi-card kpi-blue">
                <div class="kpi-icon"><i class="fas fa-building"></i></div>
                <div>
                    <div class="kpi-value">${overallMetrics.totalBuildings}</div>
                    <div class="kpi-label">Total Facilities</div>
                    <small class="text-success fw-bold">${overallMetrics.onlineBuildings} Energized</small> &bull; 
                    <small class="text-danger fw-bold">${overallMetrics.offlineBuildings} Cut Off</small>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="kpi-card kpi-green">
                <div class="kpi-icon"><i class="fas fa-bolt"></i></div>
                <div>
                    <div class="kpi-value">
                        <fmt:formatNumber value="${overallMetrics.totalPowerConsumptionKw}" maxFractionDigits="1" /> <small class="fs-6">kW</small>
                    </div>
                    <div class="kpi-label">Aggregated City Load</div>
                    <small class="text-muted">Calculated recursively</small>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="kpi-card kpi-orange">
                <div class="kpi-icon"><i class="fas fa-microchip"></i></div>
                <div>
                    <div class="kpi-value">${overallMetrics.activeSensors}</div>
                    <div class="kpi-label">Active IoT Sensors</div>
                    <small class="text-muted">Monitoring telemetry</small>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="kpi-card kpi-purple">
                <div class="kpi-icon"><i class="fas fa-charging-station"></i></div>
                <div>
                    <div class="kpi-value">
                        <fmt:formatNumber value="${overallMetrics.backupGeneratorCapacityKw}" maxFractionDigits="0" /> <small class="fs-6">kW</small>
                    </div>
                    <div class="kpi-label">Backup Gen Capacity</div>
                    <small class="text-muted">Emergency standby</small>
                </div>
            </div>
        </div>
    </div>

    <!-- Hierarchical Tree Container -->
    <div class="sc-card">
        <div class="sc-card-header">
            <div>
                <i class="fas fa-sitemap me-2 text-success"></i>
                <strong>Metropolitan Smart Zone Hierarchy Tree</strong>
            </div>
            <span class="badge bg-secondary">Uniform Commands at Any Node</span>
        </div>
        <div class="sc-card-body p-4">

            <!-- LEVEL 1: ROOT CITY -->
            <div class="tree-node tree-node-city d-flex flex-wrap justify-content-between align-items-center mb-3 p-3">
                <div class="d-flex align-items-center gap-2">
                    <i class="fas fa-city fs-4 text-primary"></i>
                    <div>
                        <span class="fs-5 fw-bold text-dark">${rootCity.name}</span>
                        <span class="badge bg-dark ms-2">Root Composite (${rootCity.type.displayName})</span>
                        <div class="small text-muted">
                            Recursive Power Draw: <strong class="text-primary"><fmt:formatNumber value="${rootCity.reportEnergyUsageKw()}" maxFractionDigits="1" /> kW</strong>
                        </div>
                    </div>
                </div>
                <div class="d-flex gap-2 mt-2 mt-md-0">
                    <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST" class="d-inline">
                        <input type="hidden" name="action" value="shutdown" />
                        <input type="hidden" name="zoneId" value="${rootCity.id}" />
                        <button type="submit" class="btn btn-outline-danger btn-sm" onclick="return confirm('Shutdown power to ENTIRE METROPOLIS? (Recursively cuts power to all districts)');">
                            <i class="fas fa-power-off me-1"></i> Shutdown Entire City
                        </button>
                    </form>
                    <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST" class="d-inline">
                        <input type="hidden" name="action" value="restore" />
                        <input type="hidden" name="zoneId" value="${rootCity.id}" />
                        <button type="submit" class="btn btn-success btn-sm">
                            <i class="fas fa-plug me-1"></i> Restore Entire City
                        </button>
                    </form>
                </div>
            </div>

            <!-- LEVEL 2: DISTRICTS -->
            <c:forEach var="district" items="${rootCity.children}">
                <div class="tree-node tree-node-district mb-3 p-3">
                    <div class="d-flex flex-wrap justify-content-between align-items-center mb-2">
                        <div class="d-flex align-items-center gap-2">
                            <i class="fas fa-map-marked-alt text-info fs-5"></i>
                            <div>
                                <span class="fw-bold text-dark fs-6">${district.name}</span>
                                <span class="badge bg-info text-dark ms-2">${district.type.displayName}</span>
                                <div class="small text-muted">
                                    Subtree Energy: <strong class="text-success"><fmt:formatNumber value="${district.reportEnergyUsageKw()}" maxFractionDigits="1" /> kW</strong> &bull; 
                                    Status: <span class="badge ${district.isPowerActive() ? 'bg-success' : 'bg-danger'}">${district.isPowerActive() ? 'ENERGIZED' : 'BLACKOUT'}</span>
                                </div>
                            </div>
                        </div>
                        <div class="d-flex gap-2">
                            <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST" class="d-inline">
                                <input type="hidden" name="action" value="shutdown" />
                                <input type="hidden" name="zoneId" value="${district.id}" />
                                <button type="submit" class="btn btn-outline-danger btn-sm py-1">
                                    <i class="fas fa-power-off me-1"></i> Shutdown District
                                </button>
                            </form>
                            <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST" class="d-inline">
                                <input type="hidden" name="action" value="restore" />
                                <input type="hidden" name="zoneId" value="${district.id}" />
                                <button type="submit" class="btn btn-outline-success btn-sm py-1">
                                    <i class="fas fa-plug me-1"></i> Restore District
                                </button>
                            </form>
                        </div>
                    </div>

                    <!-- LEVEL 3: STREETS -->
                    <c:forEach var="street" items="${district.children}">
                        <div class="tree-node tree-node-street mb-2 p-2 ps-3">
                            <div class="d-flex flex-wrap justify-content-between align-items-center mb-2">
                                <div class="d-flex align-items-center gap-2">
                                    <i class="fas fa-road text-secondary"></i>
                                    <div>
                                        <span class="fw-semibold text-dark">${street.name}</span>
                                        <span class="badge bg-secondary ms-2">${street.type.displayName}</span>
                                        <small class="text-muted ms-2">
                                            Usage: <strong><fmt:formatNumber value="${street.reportEnergyUsageKw()}" maxFractionDigits="1" /> kW</strong>
                                        </small>
                                    </div>
                                </div>
                                <div class="d-flex gap-1">
                                    <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST" class="d-inline">
                                        <input type="hidden" name="action" value="shutdown" />
                                        <input type="hidden" name="zoneId" value="${street.id}" />
                                        <button type="submit" class="btn btn-outline-danger btn-sm py-0 px-2" style="font-size:0.75rem;">
                                            Shutdown Street
                                        </button>
                                    </form>
                                    <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST" class="d-inline">
                                        <input type="hidden" name="action" value="restore" />
                                        <input type="hidden" name="zoneId" value="${street.id}" />
                                        <button type="submit" class="btn btn-outline-success btn-sm py-0 px-2" style="font-size:0.75rem;">
                                            Restore Street
                                        </button>
                                    </form>
                                </div>
                            </div>

                            <!-- LEVEL 4: BUILDINGS (LEAVES) -->
                            <div class="d-flex flex-column gap-1">
                                <c:forEach var="building" items="${street.children}">
                                    <div class="tree-node tree-node-building d-flex flex-wrap justify-content-between align-items-center py-1 px-3">
                                        <div class="d-flex align-items-center gap-2">
                                            <i class="fas fa-door-open text-muted"></i>
                                            <div>
                                                <strong>${building.name}</strong>
                                                <span class="badge bg-light text-dark border ms-1">${building.buildingUse}</span>
                                                <small class="text-muted ms-2">
                                                    Load: <strong class="${building.isPowerActive() ? 'text-primary' : 'text-muted'}"><fmt:formatNumber value="${building.reportEnergyUsageKw()}" maxFractionDigits="1" /> kW</strong> &bull; 
                                                    Sensors: ${building.activeSensors}
                                                </small>
                                            </div>
                                        </div>
                                        <div class="d-flex align-items-center gap-2">
                                            <span class="badge ${building.isPowerActive() ? 'bg-success' : 'bg-danger'}">
                                                ${building.isPowerActive() ? 'POWER ON' : 'STANDBY OFF'}
                                            </span>
                                            <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST" class="d-inline">
                                                <input type="hidden" name="action" value="${building.isPowerActive() ? 'shutdown' : 'restore'}" />
                                                <input type="hidden" name="zoneId" value="${building.id}" />
                                                <button type="submit" class="btn btn-sm ${building.isPowerActive() ? 'btn-outline-danger' : 'btn-outline-success'} py-0 px-2" style="font-size:0.75rem;">
                                                    ${building.isPowerActive() ? 'Turn Off' : 'Turn On'}
                                                </button>
                                            </form>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:forEach>
        </div>
    </div>
</div>

<!-- Modal to add new building leaf -->
<div class="modal fade" id="addBuildingModal" tabindex="-1" aria-labelledby="addBuildingModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="${pageContext.request.contextPath}/zone-hierarchy" method="POST">
                <input type="hidden" name="action" value="addBuilding" />
                <div class="modal-header">
                    <h5 class="modal-title" id="addBuildingModalLabel">
                        <i class="fas fa-plus-circle text-primary me-2"></i>Register New Facility (Leaf Node)
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label for="streetSelect" class="form-label fw-semibold">Target Parent Street (Composite):</label>
                        <select class="form-select form-select-sm" id="streetSelect" name="streetId" required>
                            <option value="ZONE-STR-01">Grand Avenue (Downtown Financial)</option>
                            <option value="ZONE-STR-02">Market Street Commercial Arcade (Downtown)</option>
                            <option value="ZONE-STR-03">Alan Turing Boulevard (Innovation Park)</option>
                            <option value="ZONE-STR-04">Silicon Way Innovation Corridor (Tech Park)</option>
                            <option value="ZONE-STR-05">Maple Terrace Avenue (Green Valley)</option>
                            <option value="ZONE-STR-06">Dockside Maritime Highway (Harbor)</option>
                        </select>
                    </div>

                    <div class="mb-2">
                        <label for="bldIdInput" class="form-label fw-semibold">Building ID:</label>
                        <input type="text" class="form-control form-control-sm font-monospace" id="bldIdInput" name="buildingId" value="BLD-NEW-99" required />
                    </div>

                    <div class="mb-2">
                        <label for="bldNameInput" class="form-label fw-semibold">Building / Facility Name:</label>
                        <input type="text" class="form-control form-control-sm" id="bldNameInput" name="buildingName" value="Metropolitan AI Supercomputing Hub" required />
                    </div>

                    <div class="mb-2">
                        <label for="bldUseInput" class="form-label fw-semibold">Building Use Category:</label>
                        <input type="text" class="form-control form-control-sm" id="bldUseInput" name="buildingUse" value="Data Center / Research" required />
                    </div>

                    <div class="row g-2 mb-2">
                        <div class="col-6">
                            <label class="form-label fw-semibold small">Normal Load (kW):</label>
                            <input type="number" step="0.1" class="form-control form-control-sm" name="normalKw" value="950.0" required />
                        </div>
                        <div class="col-6">
                            <label class="form-label fw-semibold small">Standby Load (kW):</label>
                            <input type="number" step="0.1" class="form-control form-control-sm" name="standbyKw" value="110.0" required />
                        </div>
                    </div>

                    <div class="row g-2">
                        <div class="col-6">
                            <label class="form-label fw-semibold small">Active Sensors Count:</label>
                            <input type="number" class="form-control form-control-sm" name="sensors" value="340" required />
                        </div>
                        <div class="col-6">
                            <label class="form-label fw-semibold small">Backup Generator (kW):</label>
                            <input type="number" step="0.1" class="form-control form-control-sm" name="backupKw" value="600.0" required />
                        </div>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary btn-sm" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-success btn-sm">
                        <i class="fas fa-save me-1"></i> Add Facility to Tree
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp" />
