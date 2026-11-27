<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="common/header.jsp">
    <jsp:param name="pageTitle" value="Part C: Chain of Responsibility - SmartCity360" />
</jsp:include>
<jsp:include page="common/navbar.jsp" />

<div class="page-title-box">
    <div class="container-fluid px-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center">
            <div>
                <div class="mb-1">
                    <span class="badge bg-warning text-dark me-2">Part C</span>
                    <span class="pattern-tag">
                        <i class="fas fa-users-cog text-warning"></i> Chain of Responsibility Pattern
                    </span>
                </div>
                <h1 class="page-title">Escalation of Citizen Incident Complaints</h1>
                <p class="text-muted mb-0">
                    Dynamic severity-based escalation: Local Field Staff &rarr; Supervisor &rarr; City Manager &rarr; Emergency Director.
                </p>
            </div>
            <div class="mt-2 mt-md-0">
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
    <div class="alert alert-light border border-warning-subtle shadow-sm mb-4">
        <div class="d-flex align-items-start gap-3">
            <i class="fas fa-project-diagram text-warning fs-3 mt-1"></i>
            <div>
                <h6 class="fw-bold text-dark mb-1">Design Pattern Selection & Architectural Justification</h6>
                <p class="mb-0 small text-secondary">
                    Citizen complaints vary widely in severity, urgency, and jurisdictional authority. 
                    The <strong>Chain of Responsibility Pattern</strong> completely decouples the citizen portal 
                    from specific municipal departments. The complaint is passed along an ordered chain of handlers 
                    (<em>LocalStaffHandler</em> &rarr; <em>SupervisorHandler</em> &rarr; <em>CityManagerHandler</em> &rarr; <em>EmergencyDirectorHandler</em>). 
                    Each handler determines whether it possesses the authority to resolve the complaint or records an inspection 
                    entry and escalates it to its successor. This pattern provides <strong>complete audit traceability</strong> 
                    via <code>EscalationLogEntry</code> without coupling the client to individual receiver classes.
                </p>
            </div>
        </div>
    </div>

    <div class="row g-4">
        <!-- Left: Lodge New Complaint Form -->
        <div class="col-lg-5">
            <div class="sc-card">
                <div class="sc-card-header">
                    <div>
                        <i class="fas fa-file-medical text-warning me-2"></i>
                        <strong>Lodge Citizen Incident / Complaint</strong>
                    </div>
                    <span class="badge bg-warning text-dark">Portal Intake</span>
                </div>
                <div class="sc-card-body">
                    <!-- Quick Presets -->
                    <label class="form-label fw-bold small text-muted">Quick Simulation Presets:</label>
                    <div class="d-flex flex-wrap gap-1 mb-3">
                        <button type="button" class="btn btn-sm btn-outline-secondary" 
                                onclick="loadComplaintPreset('LOW', 'Lighting', 'Streetlight flickering periodically on sidewalk.', '12 Elm Street', 'Green Valley Eco-Residential District')">
                            Low (Staff)
                        </button>
                        <button type="button" class="btn btn-sm btn-outline-secondary" 
                                onclick="loadComplaintPreset('MEDIUM', 'Water Infrastructure', 'Persistent water main leak flooding curb.', '45 Market St', 'Downtown Financial & Civic District')">
                            Medium (Supervisor)
                        </button>
                        <button type="button" class="btn btn-sm btn-outline-secondary" 
                                onclick="loadComplaintPreset('HIGH', 'Electrical Grid', 'District transformer fault cutting power to block.', '10 Turing Blvd', 'Innovation & Technology Park')">
                            High (City Mgr)
                        </button>
                        <button type="button" class="btn btn-sm btn-outline-danger" 
                                onclick="loadComplaintPreset('CRITICAL', 'Life Safety / Hazmat', 'Gas trunk rupture with active ignition risk.', 'Pier 7 Dockside', 'Harbor & Maritime Logistics Hub')">
                            Critical (Emergency)
                        </button>
                    </div>

                    <form action="${pageContext.request.contextPath}/complaints" method="POST">
                        <input type="hidden" name="action" value="lodge" />

                        <div class="row g-2 mb-2">
                            <div class="col-md-6">
                                <label for="citizenName" class="form-label fw-semibold small">Citizen Full Name:</label>
                                <input type="text" class="form-control form-control-sm" id="citizenName" name="citizenName" value="Sophia Adams" required />
                            </div>
                            <div class="col-md-6">
                                <label for="contactNumber" class="form-label fw-semibold small">Contact Telephone:</label>
                                <input type="text" class="form-control form-control-sm" id="contactNumber" name="contactNumber" value="+1-555-8392" required />
                            </div>
                        </div>

                        <div class="mb-2">
                            <label for="complaintAddress" class="form-label fw-semibold small">Incident Location Address:</label>
                            <input type="text" class="form-control form-control-sm" id="complaintAddress" name="locationAddress" value="45 Market Street Arcade" required />
                        </div>

                        <div class="row g-2 mb-2">
                            <div class="col-md-6">
                                <label for="complaintDistrict" class="form-label fw-semibold small">Municipal District:</label>
                                <select class="form-select form-select-sm" id="complaintDistrict" name="district" required>
                                    <option value="Downtown Financial & Civic District">Downtown Financial & Civic</option>
                                    <option value="Innovation & Technology Park">Innovation & Technology Park</option>
                                    <option value="Green Valley Eco-Residential District">Green Valley Eco-Residential</option>
                                    <option value="Harbor & Maritime Logistics Hub">Harbor & Maritime Logistics</option>
                                </select>
                            </div>
                            <div class="col-md-6">
                                <label for="complaintCategory" class="form-label fw-semibold small">Incident Category:</label>
                                <input type="text" class="form-control form-control-sm" id="complaintCategory" name="category" value="Water Infrastructure" required />
                            </div>
                        </div>

                        <div class="mb-2">
                            <label for="complaintSeverity" class="form-label fw-semibold small">
                                <i class="fas fa-exclamation-triangle text-danger me-1"></i> Incident Severity Level:
                            </label>
                            <select class="form-select form-select-sm" id="complaintSeverity" name="severity" required>
                                <option value="LOW">LOW - Minor local disturbance (Resolved by Local Field Staff)</option>
                                <option value="MEDIUM" selected>MEDIUM - Localized utility fault (Resolved by Municipal Supervisor)</option>
                                <option value="HIGH">HIGH - Major district outage (Escalated to City Manager)</option>
                                <option value="CRITICAL">CRITICAL - Catastrophic emergency (Escalated to Emergency Director)</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="complaintDesc" class="form-label fw-semibold small">Incident Description & Telemetry Observations:</label>
                            <textarea class="form-control form-control-sm" id="complaintDesc" name="description" rows="3" required>High-pressure water distribution pipe leaking onto sidewalk near retail stalls; localized water puddles forming.</textarea>
                        </div>

                        <button type="submit" class="btn btn-warning w-100 py-2 text-dark fw-bold">
                            <i class="fas fa-paper-plane me-1"></i> Dispatch Through Escalation Chain
                        </button>
                    </form>
                </div>
            </div>
        </div>

        <!-- Right: Escalation Trail & Complaints Table -->
        <div class="col-lg-7">
            <!-- Detailed Audit Trail if a complaint is selected -->
            <c:if test="${not empty selectedComplaint}">
                <div class="sc-card mb-4 border-warning">
                    <div class="sc-card-header bg-warning-subtle">
                        <div>
                            <i class="fas fa-history text-dark me-2"></i>
                            <strong>Traceable Escalation Audit Trail: ${selectedComplaint.id}</strong>
                        </div>
                        <span class="badge ${selectedComplaint.status.badgeClass}">${selectedComplaint.status.label}</span>
                    </div>
                    <div class="sc-card-body">
                        <div class="row g-2 mb-3 p-2 bg-light rounded small">
                            <div class="col-sm-4"><strong>Citizen:</strong> ${selectedComplaint.citizenName}</div>
                            <div class="col-sm-4"><strong>Severity:</strong> <span class="badge bg-dark">${selectedComplaint.severity.label}</span></div>
                            <div class="col-sm-4"><strong>Resolved By:</strong> ${selectedComplaint.resolvedBy != null ? selectedComplaint.resolvedBy : 'Pending'}</div>
                            <div class="col-12 text-muted"><strong>Description:</strong> ${selectedComplaint.description}</div>
                        </div>

                        <h6 class="fw-bold text-secondary mb-3">Chronological Chain Execution Trail:</h6>
                        <ul class="timeline">
                            <c:forEach var="log" items="${selectedComplaint.escalationHistory}">
                                <li class="timeline-item">
                                    <div class="timeline-marker ${log.terminalResolution ? 'resolved' : ''}"></div>
                                    <div class="timeline-content">
                                        <div class="d-flex justify-content-between align-items-center mb-1">
                                            <strong class="text-dark">${log.handlerRole}</strong>
                                            <small class="text-muted">${log.formattedTimestamp}</small>
                                        </div>
                                        <div class="small text-secondary mb-1">
                                            <strong>Officer:</strong> ${log.handlerName} &bull; 
                                            <span class="badge ${log.terminalResolution ? 'bg-success' : 'bg-warning text-dark'}">${log.actionTaken}</span>
                                        </div>
                                        <div class="small text-dark p-2 rounded bg-light border">
                                            ${log.notes}
                                        </div>
                                    </div>
                                </li>
                            </c:forEach>
                        </ul>
                    </div>
                </div>
            </c:if>

            <!-- All Complaints Table -->
            <div class="sc-card">
                <div class="sc-card-header">
                    <div>
                        <i class="fas fa-list-alt text-secondary me-2"></i>
                        <strong>Registered Incident Complaints</strong>
                    </div>
                    <span class="badge bg-secondary">${complaints.size()} Incidents</span>
                </div>
                <div class="sc-card-body p-0">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle mb-0" style="font-size:0.875rem;">
                            <thead class="table-light">
                                <tr>
                                    <th>ID</th>
                                    <th>Citizen</th>
                                    <th>District / Category</th>
                                    <th>Severity</th>
                                    <th>Status</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="c" items="${complaints}">
                                    <tr class="${selectedComplaint != null && selectedComplaint.id == c.id ? 'table-warning' : ''}">
                                        <td class="font-monospace fw-bold text-dark">${c.id}</td>
                                        <td>
                                            ${c.citizenName}
                                            <div class="text-muted" style="font-size:0.75rem;">${c.contactNumber}</div>
                                        </td>
                                        <td>
                                            ${c.district}
                                            <div class="text-muted" style="font-size:0.75rem;">${c.category}</div>
                                        </td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${c.severity.name() == 'LOW'}"><span class="badge bg-secondary">Low</span></c:when>
                                                <c:when test="${c.severity.name() == 'MEDIUM'}"><span class="badge bg-info text-dark">Medium</span></c:when>
                                                <c:when test="${c.severity.name() == 'HIGH'}"><span class="badge bg-warning text-dark">High</span></c:when>
                                                <c:when test="${c.severity.name() == 'CRITICAL'}"><span class="badge bg-danger">Critical</span></c:when>
                                            </c:choose>
                                        </td>
                                        <td>
                                            <span class="badge ${c.status.badgeClass}">${c.status.label}</span>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/complaints?id=${c.id}" class="btn btn-outline-primary btn-sm py-0 px-2" style="font-size:0.75rem;">
                                                <i class="fas fa-eye me-1"></i> Audit Trail
                                            </a>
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

<jsp:include page="common/footer.jsp" />
