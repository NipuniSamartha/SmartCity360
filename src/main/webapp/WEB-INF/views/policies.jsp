<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="common/header.jsp">
    <jsp:param name="pageTitle" value="Part E: Interpreter Pattern - SmartCity360" />
</jsp:include>
<jsp:include page="common/navbar.jsp" />

<div class="page-title-box">
    <div class="container-fluid px-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center">
            <div>
                <div class="mb-1">
                    <span class="badge bg-danger me-2">Part E</span>
                    <span class="pattern-tag">
                        <i class="fas fa-terminal text-danger"></i> Interpreter Design Pattern
                    </span>
                </div>
                <h1 class="page-title">Interpreting City Policies Defined in DSL</h1>
                <p class="text-muted mb-0">
                    Parse and dynamically evaluate municipal bylaws (noise limits, delivery windows, congestion pricing) via a Domain-Specific Language (DSL).
                </p>
            </div>
            <div class="mt-2 mt-md-0 d-flex gap-2">
                <button type="button" class="btn btn-outline-danger btn-sm" data-bs-toggle="modal" data-bs-target="#addPolicyModal">
                    <i class="fas fa-plus me-1"></i> Register New Policy DSL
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
    <div class="alert alert-light border border-danger-subtle shadow-sm mb-4">
        <div class="d-flex align-items-start gap-3">
            <i class="fas fa-code text-danger fs-3 mt-1"></i>
            <div>
                <h6 class="fw-bold text-dark mb-1">Design Pattern Selection & Architectural Justification</h6>
                <p class="mb-0 small text-secondary">
                    City operational bylaws change frequently based on city council resolutions and seasonal factors. 
                    Hardcoding these logic checks in Java requires continuous redeployment and testing cycles. 
                    The <strong>Interpreter Pattern</strong> defines a Domain-Specific Language (DSL) grammar with a recursive descent parser 
                    that compiles rule strings into an executable <strong>Abstract Syntax Tree (AST)</strong> of 
                    <em>Terminal Expressions</em> (<code>ComparisonExpression</code>, <code>TimeRangeExpression</code>, <code>BooleanLiteralExpression</code>) 
                    and <em>Non-Terminal Expressions</em> (<code>AndExpression</code>, <code>OrExpression</code>, <code>NotExpression</code>). 
                    Each rule interprets an ambient <code>PolicyContext</code> container dynamically at runtime.
                </p>
            </div>
        </div>
    </div>

    <div class="row g-4">
        <!-- Left: Telemetry Ambient Context Simulator -->
        <div class="col-lg-5">
            <div class="sc-card">
                <div class="sc-card-header bg-light">
                    <div>
                        <i class="fas fa-satellite-dish text-primary me-2"></i>
                        <strong>Ambient City Telemetry Simulator (PolicyContext)</strong>
                    </div>
                    <span class="badge bg-primary">Evaluation Context</span>
                </div>
                <div class="sc-card-body">
                    <p class="text-muted small">
                        Adjust ambient environmental variables to evaluate compliance or trigger municipal enforcement actions.
                    </p>

                    <form action="${pageContext.request.contextPath}/policies" method="POST">
                        <input type="hidden" name="action" value="evaluateAll" />

                        <div class="row g-2 mb-3">
                            <div class="col-6">
                                <label for="zoneSelect" class="form-label fw-semibold small">Zoning Jurisdiction:</label>
                                <select class="form-select form-select-sm" id="zoneSelect" name="zone">
                                    <option value="RESIDENTIAL" ${zone == 'RESIDENTIAL' ? 'selected' : ''}>RESIDENTIAL</option>
                                    <option value="COMMERCIAL" ${zone == 'COMMERCIAL' ? 'selected' : ''}>COMMERCIAL</option>
                                    <option value="DOWNTOWN" ${zone == 'DOWNTOWN' ? 'selected' : ''}>DOWNTOWN</option>
                                    <option value="INDUSTRIAL" ${zone == 'INDUSTRIAL' ? 'selected' : ''}>INDUSTRIAL</option>
                                    <option value="SCHOOL" ${zone == 'SCHOOL' ? 'selected' : ''}>SCHOOL PRECINCT</option>
                                </select>
                            </div>
                            <div class="col-6">
                                <label for="vehicleSelect" class="form-label fw-semibold small">Vehicle Class:</label>
                                <select class="form-select form-select-sm" id="vehicleSelect" name="vehicleType">
                                    <option value="SEDAN" ${vehicleType == 'SEDAN' ? 'selected' : ''}>SEDAN</option>
                                    <option value="TRUCK" ${vehicleType == 'TRUCK' ? 'selected' : ''}>TRUCK (Heavy Freight)</option>
                                    <option value="BUS" ${vehicleType == 'BUS' ? 'selected' : ''}>PUBLIC BUS</option>
                                    <option value="EV" ${vehicleType == 'EV' ? 'selected' : ''}>ELECTRIC VEHICLE (EV)</option>
                                </select>
                            </div>
                        </div>

                        <!-- Hour Slider -->
                        <div class="mb-3">
                            <div class="d-flex justify-content-between">
                                <label class="form-label fw-semibold small">Time of Day (24h Clock):</label>
                                <span id="hourDisplay" class="fw-bold text-primary small">${hour}h:00</span>
                            </div>
                            <input type="range" class="form-range" min="0" max="23" step="1" id="hourRange" name="hour" value="${hour}">
                        </div>

                        <!-- Noise Level Slider -->
                        <div class="mb-3">
                            <div class="d-flex justify-content-between">
                                <label class="form-label fw-semibold small">Ambient Acoustic Sound Level:</label>
                                <span id="noiseDisplay" class="fw-bold text-warning small">${noiseLevel} dB</span>
                            </div>
                            <input type="range" class="form-range" min="30" max="100" step="1" id="noiseRange" name="noiseLevel" value="${noiseLevel}">
                        </div>

                        <!-- Air Quality AQI Slider -->
                        <div class="mb-3">
                            <div class="d-flex justify-content-between">
                                <label class="form-label fw-semibold small">Particulate Air Quality (AQI):</label>
                                <span id="aqiDisplay" class="fw-bold text-danger small">${airQualityAqi} AQI</span>
                            </div>
                            <input type="range" class="form-range" min="20" max="250" step="5" id="aqiRange" name="airQualityAqi" value="${airQualityAqi}">
                        </div>

                        <!-- Speed Slider -->
                        <div class="mb-3">
                            <div class="d-flex justify-content-between">
                                <label class="form-label fw-semibold small">Vehicle Speed:</label>
                                <span id="speedDisplay" class="fw-bold text-info small">${speedKmh} km/h</span>
                            </div>
                            <input type="range" class="form-range" min="10" max="120" step="5" id="speedRange" name="speedKmh" value="${speedKmh}">
                        </div>

                        <div class="form-check form-switch mb-3">
                            <input class="form-check-input" type="checkbox" id="weekendCheck" name="isWeekend" value="true" ${isWeekend ? 'checked' : ''}>
                            <label class="form-check-label fw-semibold small" for="weekendCheck">Weekend / Statutory Public Holiday</label>
                        </div>

                        <button type="submit" class="btn btn-danger w-100 py-2 fw-bold">
                            <i class="fas fa-play me-1"></i> Evaluate All Active Policies Against Telemetry
                        </button>
                    </form>
                </div>
            </div>

            <!-- Custom Rule Playground Card -->
            <div class="sc-card mt-4">
                <div class="sc-card-header bg-light">
                    <div>
                        <i class="fas fa-terminal text-dark me-2"></i>
                        <strong>Ad-Hoc Custom DSL Expression Playground</strong>
                    </div>
                </div>
                <div class="sc-card-body">
                    <form action="${pageContext.request.contextPath}/policies" method="POST">
                        <input type="hidden" name="action" value="evaluateCustom" />
                        <input type="hidden" name="zone" value="${zone}" />
                        <input type="hidden" name="hour" value="${hour}" />
                        <input type="hidden" name="noiseLevel" value="${noiseLevel}" />
                        <input type="hidden" name="isWeekend" value="${isWeekend}" />
                        <input type="hidden" name="vehicleType" value="${vehicleType}" />
                        <input type="hidden" name="airQualityAqi" value="${airQualityAqi}" />
                        <input type="hidden" name="speedKmh" value="${speedKmh}" />

                        <div class="mb-3">
                            <label for="customDslInput" class="form-label fw-semibold small">DSL Expression (Mini-Language):</label>
                            <textarea class="form-control font-monospace small" id="customDslInput" name="customDsl" rows="2" required>${customDsl != null ? customDsl : "zone == 'RESIDENTIAL' AND hour BETWEEN 22 AND 6 AND noiseLevel > 55.0"}</textarea>
                            <small class="text-muted d-block mt-1">
                                Supports: <code>AND</code>, <code>OR</code>, <code>NOT</code>, <code>BETWEEN x AND y</code>, <code>==</code>, <code>!=</code>, <code>&gt;=</code>, <code>&lt;=</code>, parentheses <code>(...)</code>
                            </small>
                        </div>

                        <button type="submit" class="btn btn-outline-dark btn-sm w-100">
                            <i class="fas fa-cogs me-1"></i> Parse & Interpret Custom Expression
                        </button>
                    </form>
                </div>
            </div>
        </div>

        <!-- Right: Evaluation Results & Rules Registry -->
        <div class="col-lg-7">
            <!-- Evaluation Results -->
            <c:if test="${not empty evaluationResults}">
                <div class="sc-card mb-4 border-primary">
                    <div class="sc-card-header bg-primary-subtle">
                        <div>
                            <i class="fas fa-check-circle text-primary me-2"></i>
                            <strong>Policy Interpretation & Enforcement Decisions</strong>
                        </div>
                        <span class="badge bg-primary">${evaluationResults.size()} Evaluated</span>
                    </div>
                    <div class="sc-card-body p-0">
                        <div class="list-group list-group-flush">
                            <c:forEach var="res" items="${evaluationResults}">
                                <div class="list-group-item p-3 ${res.matched ? 'bg-danger-subtle border-start border-danger border-4' : 'bg-light'}">
                                    <div class="d-flex justify-content-between align-items-center mb-1">
                                        <h6 class="fw-bold mb-0 text-dark">${res.ruleName} <small class="text-muted">(${res.ruleId})</small></h6>
                                        <span class="badge ${res.matched ? 'bg-danger' : 'bg-success'} fs-7">
                                            ${res.resultStatus}
                                        </span>
                                    </div>
                                    <div class="mb-2">
                                        <code class="text-primary small">${res.dslExpression}</code>
                                    </div>
                                    <div class="small text-secondary mb-1">
                                        <strong>Trace:</strong> <span class="font-monospace">${res.evaluationTrace}</span>
                                    </div>
                                    <div class="small">
                                        <strong>Action Enacted:</strong> 
                                        <span class="${res.matched ? 'text-danger fw-bold' : 'text-muted'}">${res.triggeredAction}</span>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </div>
                </div>
            </c:if>

            <!-- Policy Rules Registry -->
            <div class="sc-card">
                <div class="sc-card-header">
                    <div>
                        <i class="fas fa-book text-secondary me-2"></i>
                        <strong>Registered Municipal Policy Rules</strong>
                    </div>
                    <span class="badge bg-secondary">${policies.size()} Rules</span>
                </div>
                <div class="sc-card-body p-0">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle mb-0" style="font-size:0.85rem;">
                            <thead class="table-light">
                                <tr>
                                    <th>Rule ID & Name</th>
                                    <th>Category</th>
                                    <th>DSL Grammar Expression</th>
                                    <th>Enforcement Consequence</th>
                                    <th>Status</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="p" items="${policies}">
                                    <tr>
                                        <td>
                                            <strong class="text-dark">${p.name}</strong>
                                            <div class="font-monospace text-muted" style="font-size:0.75rem;">${p.id}</div>
                                        </td>
                                        <td><span class="badge bg-light text-dark border">${p.category}</span></td>
                                        <td>
                                            <code class="text-primary" style="font-size:0.78rem;">${p.dslExpression}</code>
                                        </td>
                                        <td class="small text-secondary">${p.penaltyOrAction}</td>
                                        <td>
                                            <form action="${pageContext.request.contextPath}/policies" method="POST" class="d-inline">
                                                <input type="hidden" name="action" value="toggle" />
                                                <input type="hidden" name="ruleId" value="${p.id}" />
                                                <input type="hidden" name="zone" value="${zone}" />
                                                <input type="hidden" name="hour" value="${hour}" />
                                                <input type="hidden" name="noiseLevel" value="${noiseLevel}" />
                                                <input type="hidden" name="isWeekend" value="${isWeekend}" />
                                                <input type="hidden" name="vehicleType" value="${vehicleType}" />
                                                <input type="hidden" name="airQualityAqi" value="${airQualityAqi}" />
                                                <input type="hidden" name="speedKmh" value="${speedKmh}" />
                                                <button type="submit" class="btn btn-sm ${p.active ? 'btn-success' : 'btn-secondary'} py-0 px-2" style="font-size:0.75rem;">
                                                    ${p.active ? 'Active' : 'Disabled'}
                                                </button>
                                            </form>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Modal to add new policy rule -->
<div class="modal fade" id="addPolicyModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="${pageContext.request.contextPath}/policies" method="POST">
                <input type="hidden" name="action" value="addPolicy" />
                <input type="hidden" name="zone" value="${zone}" />
                <input type="hidden" name="hour" value="${hour}" />
                <input type="hidden" name="noiseLevel" value="${noiseLevel}" />
                <input type="hidden" name="isWeekend" value="${isWeekend}" />
                <input type="hidden" name="vehicleType" value="${vehicleType}" />
                <input type="hidden" name="airQualityAqi" value="${airQualityAqi}" />
                <input type="hidden" name="speedKmh" value="${speedKmh}" />

                <div class="modal-header">
                    <h5 class="modal-title">
                        <i class="fas fa-plus-circle text-danger me-2"></i>Register New Municipal Policy Rule
                    </h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-2">
                        <label class="form-label fw-semibold small">Rule ID:</label>
                        <input type="text" class="form-control form-control-sm font-monospace" name="ruleId" value="POL-006" required />
                    </div>

                    <div class="mb-2">
                        <label class="form-label fw-semibold small">Rule Title:</label>
                        <input type="text" class="form-control form-control-sm" name="ruleName" value="Hospital Zone Noise & Siren Quota" required />
                    </div>

                    <div class="mb-2">
                        <label class="form-label fw-semibold small">Bylaw Category:</label>
                        <input type="text" class="form-control form-control-sm" name="category" value="Public Health & Silence" required />
                    </div>

                    <div class="mb-2">
                        <label class="form-label fw-semibold small">Description:</label>
                        <textarea class="form-control form-control-sm" name="description" rows="2" required>Strict silence enforcement within 500m of healthcare facilities.</textarea>
                    </div>

                    <div class="mb-2">
                        <label class="form-label fw-semibold small">DSL Expression:</label>
                        <textarea class="form-control form-control-sm font-monospace" name="dslExpression" rows="2" required>zone == 'HOSPITAL' AND noiseLevel > 50.0</textarea>
                    </div>

                    <div class="mb-2">
                        <label class="form-label fw-semibold small">Violation Penalty or Action:</label>
                        <input type="text" class="form-control form-control-sm" name="penaltyOrAction" value="Sound acoustic deterrent; issue immediate $500 citation." required />
                    </div>

                    <div class="mb-2">
                        <label class="form-label fw-semibold small">Severity Classification:</label>
                        <input type="text" class="form-control form-control-sm" name="severity" value="Class A Municipal Offense" required />
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary btn-sm" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-danger btn-sm">
                        <i class="fas fa-save me-1"></i> Register Policy
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp" />
