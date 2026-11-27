<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="common/header.jsp">
    <jsp:param name="pageTitle" value="SmartCity360 - Municipal Executive Dashboard" />
</jsp:include>
<jsp:include page="common/navbar.jsp" />

<div class="page-title-box">
    <div class="container-fluid px-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center">
            <div>
                <h1 class="page-title">
                    <i class="fas fa-tachometer-alt text-primary me-2"></i>SmartCity360 Executive Dashboard
                </h1>
                <p class="text-muted mb-0">
                    UrbanTech Solutions &bull; Integrated Municipal Infrastructure, Sensor Networks & Public Administration
                </p>
            </div>
            <div class="mt-2 mt-md-0">
                <span class="pattern-tag me-2">
                    <i class="fas fa-check-double text-success"></i> All 5 Patterns Active
                </span>
                <span class="badge bg-dark px-3 py-2">
                    <i class="fas fa-calendar-alt me-1"></i> Academic Assessment Demo
                </span>
            </div>
        </div>
    </div>
</div>

<div class="container-fluid px-4 mb-5">
    <jsp:include page="common/alerts.jsp" />

    <!-- Top KPI Row -->
    <div class="row g-3 mb-4">
        <!-- KPI 1: Grid Energy -->
        <div class="col-xl-3 col-md-6">
            <div class="kpi-card kpi-blue">
                <div class="kpi-icon">
                    <i class="fas fa-bolt"></i>
                </div>
                <div>
                    <div class="kpi-value">
                        <fmt:formatNumber value="${summary.cityMetrics.totalPowerConsumptionKw}" maxFractionDigits="1" /> <small class="fs-6">kW</small>
                    </div>
                    <div class="kpi-label">Metropolitan Grid Load</div>
                    <small class="text-muted">
                        ${summary.cityMetrics.onlineBuildings} / ${summary.cityMetrics.totalBuildings} Facilities Online
                    </small>
                </div>
            </div>
        </div>

        <!-- KPI 2: Citizen Incidents -->
        <div class="col-xl-3 col-md-6">
            <div class="kpi-card kpi-orange">
                <div class="kpi-icon">
                    <i class="fas fa-ticket-alt"></i>
                </div>
                <div>
                    <div class="kpi-value">${summary.totalComplaints}</div>
                    <div class="kpi-label">Citizen Complaints</div>
                    <small class="text-muted">
                        <span class="text-success fw-bold">${summary.resolvedComplaints} Resolved</span> &bull; 
                        <span class="text-warning fw-bold">${summary.escalatedComplaints} Escalated</span>
                    </small>
                </div>
            </div>
        </div>

        <!-- KPI 3: Smart Streetlights (Flyweight) -->
        <div class="col-xl-3 col-md-6">
            <div class="kpi-card kpi-green">
                <div class="kpi-icon">
                    <i class="fas fa-lightbulb"></i>
                </div>
                <div>
                    <div class="kpi-value">${summary.totalStreetlights}</div>
                    <div class="kpi-label">Deployed Streetlights</div>
                    <small class="text-muted">
                        Drawing ${summary.streetlightKwDraw} kW &bull; 4 Shared Models
                    </small>
                </div>
            </div>
        </div>

        <!-- KPI 4: Active Policies -->
        <div class="col-xl-3 col-md-6">
            <div class="kpi-card kpi-purple">
                <div class="kpi-icon">
                    <i class="fas fa-gavel"></i>
                </div>
                <div>
                    <div class="kpi-value">${summary.activePoliciesCount}</div>
                    <div class="kpi-label">Active DSL Policies</div>
                    <small class="text-muted">
                        Interpreter AST Rules Active
                    </small>
                </div>
            </div>
        </div>
    </div>

    <!-- Five Compulsory Patterns Grid -->
    <h4 class="fw-bold mb-3 text-secondary">
        <i class="fas fa-cubes me-2 text-primary"></i>Compulsory Design Pattern Modules
    </h4>

    <div class="row g-4 mb-4">
        <!-- Module A: Decorator -->
        <div class="col-lg-4 col-md-6">
            <div class="sc-card h-100">
                <div class="sc-card-header">
                    <div>
                        <span class="badge bg-primary me-2">Part A</span>
                        <strong>Decorator Pattern</strong>
                    </div>
                    <i class="fas fa-shield-alt text-primary fs-5"></i>
                </div>
                <div class="sc-card-body d-flex flex-column">
                    <h6 class="fw-bold text-dark">Dynamic Security Wrappers for Data Streams</h6>
                    <p class="text-muted small mb-3">
                        Composes authentication (HMAC-SHA256), encryption (AES-CBC), and compression (GZIP) 
                        around raw energy meter telemetry dynamically without altering core stream logic.
                    </p>
                    <div class="p-2 bg-light rounded small mb-3">
                        <i class="fas fa-code-branch me-1 text-primary"></i>
                        <code>EnergyMeterDataStream</code> &rarr; <code>SecurityDecorator</code>
                    </div>
                    <div class="mt-auto">
                        <a href="${pageContext.request.contextPath}/security-stream" class="btn btn-outline-primary btn-sm w-100">
                            <i class="fas fa-play me-1"></i> Open Decorator Workbench
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Module B: Composite -->
        <div class="col-lg-4 col-md-6">
            <div class="sc-card h-100">
                <div class="sc-card-header">
                    <div>
                        <span class="badge bg-success me-2">Part B</span>
                        <strong>Composite Pattern</strong>
                    </div>
                    <i class="fas fa-sitemap text-success fs-5"></i>
                </div>
                <div class="sc-card-body d-flex flex-column">
                    <h6 class="fw-bold text-dark">Hierarchical Structure of Smart Zones</h6>
                    <p class="text-muted small mb-3">
                        Models city hierarchy (City &rarr; District &rarr; Street &rarr; Building). Executes 
                        uniform commands like <em>shutdown power</em> or <em>aggregate energy usage</em> identically at any level.
                    </p>
                    <div class="p-2 bg-light rounded small mb-3">
                        <i class="fas fa-code-branch me-1 text-success"></i>
                        <code>ZoneComponent</code> (Leaf: BuildingZone, Composite: ZoneComposite)
                    </div>
                    <div class="mt-auto">
                        <a href="${pageContext.request.contextPath}/zone-hierarchy" class="btn btn-outline-success btn-sm w-100">
                            <i class="fas fa-network-wired me-1"></i> Explore Zone Hierarchy
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Module C: Chain of Responsibility -->
        <div class="col-lg-4 col-md-6">
            <div class="sc-card h-100">
                <div class="sc-card-header">
                    <div>
                        <span class="badge bg-warning text-dark me-2">Part C</span>
                        <strong>Chain of Responsibility</strong>
                    </div>
                    <i class="fas fa-users-cog text-warning fs-5"></i>
                </div>
                <div class="sc-card-body d-flex flex-column">
                    <h6 class="fw-bold text-dark">Escalation of Citizen Complaints</h6>
                    <p class="text-muted small mb-3">
                        Decouples complaint dispatching through an escalation hierarchy based on severity: 
                        Local Field Staff (Low) &rarr; Supervisor (Medium) &rarr; City Manager (High) &rarr; Emergency Director (Critical).
                    </p>
                    <div class="p-2 bg-light rounded small mb-3">
                        <i class="fas fa-history me-1 text-warning"></i>
                        Full chronological audit trail and escalation history tracking
                    </div>
                    <div class="mt-auto">
                        <a href="${pageContext.request.contextPath}/complaints" class="btn btn-outline-warning btn-sm w-100 text-dark">
                            <i class="fas fa-clipboard-list me-1"></i> Manage Complaints Chain
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Module D: Flyweight -->
        <div class="col-lg-6 col-md-6">
            <div class="sc-card h-100">
                <div class="sc-card-header">
                    <div>
                        <span class="badge bg-info text-dark me-2">Part D</span>
                        <strong>Flyweight Pattern</strong>
                    </div>
                    <i class="fas fa-memory text-info fs-5"></i>
                </div>
                <div class="sc-card-body d-flex flex-column">
                    <h6 class="fw-bold text-dark">Efficient Management of Smart Streetlights</h6>
                    <p class="text-muted small mb-3">
                        Minimizes memory usage across tens of thousands of deployed streetlights by sharing 
                        invariant intrinsic luminaire specifications (model, wattage, manufacturer, optical curve) 
                        and maintaining lightweight extrinsic context (coordinates, dimming level, live status).
                    </p>
                    <div class="alert alert-info py-2 px-3 small mb-3">
                        <i class="fas fa-microchip me-1"></i>
                        <strong>Memory Benchmark:</strong> Simulating 10,000 streetlights yields ~<strong>${summary.streetlightBenchmark.savingsPercentage}% heap reduction</strong> 
                        (Saved: ${summary.streetlightBenchmark.memorySavedMb} MB vs. Naive approach).
                    </div>
                    <div class="mt-auto">
                        <a href="${pageContext.request.contextPath}/streetlights" class="btn btn-outline-info btn-sm w-100 text-dark">
                            <i class="fas fa-sliders-h me-1"></i> Inspect Flyweight Fleet & Benchmark
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Module E: Interpreter -->
        <div class="col-lg-6 col-md-6">
            <div class="sc-card h-100">
                <div class="sc-card-header">
                    <div>
                        <span class="badge bg-danger me-2">Part E</span>
                        <strong>Interpreter Pattern</strong>
                    </div>
                    <i class="fas fa-terminal text-danger fs-5"></i>
                </div>
                <div class="sc-card-body d-flex flex-column">
                    <h6 class="fw-bold text-dark">Interpreting City Policies Defined in DSL</h6>
                    <p class="text-muted small mb-3">
                        Parses and evaluates municipal regulations defined in a mini-language (e.g. noise limits, 
                        delivery windows, congestion pricing, speed zones) into an Abstract Syntax Tree (AST) 
                        of Terminal and Non-Terminal Expressions evaluated against ambient sensor telemetry.
                    </p>
                    <div class="p-2 bg-light rounded small mb-3">
                        <i class="fas fa-code me-1 text-danger"></i>
                        <code>zone == 'RESIDENTIAL' AND hour BETWEEN 22 AND 6 AND noiseLevel > 55</code>
                    </div>
                    <div class="mt-auto">
                        <a href="${pageContext.request.contextPath}/policies" class="btn btn-outline-danger btn-sm w-100">
                            <i class="fas fa-check-circle me-1"></i> Test Policy DSL Engine
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp" />
