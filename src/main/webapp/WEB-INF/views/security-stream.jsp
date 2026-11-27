<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="common/header.jsp">
    <jsp:param name="pageTitle" value="Part A: Decorator Pattern - SmartCity360" />
</jsp:include>
<jsp:include page="common/navbar.jsp" />

<div class="page-title-box">
    <div class="container-fluid px-4">
        <div class="d-flex flex-wrap justify-content-between align-items-center">
            <div>
                <div class="mb-1">
                    <span class="badge bg-primary me-2">Part A</span>
                    <span class="pattern-tag">
                        <i class="fas fa-shield-alt text-primary"></i> Decorator Design Pattern
                    </span>
                </div>
                <h1 class="page-title">Dynamic Security Wrappers for Data Streams</h1>
                <p class="text-muted mb-0">
                    Secure energy meter telemetry with composable, transparent layers: Authentication, Encryption, and Compression.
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
    <div class="alert alert-light border border-primary-subtle shadow-sm mb-4">
        <div class="d-flex align-items-start gap-3">
            <i class="fas fa-info-circle text-primary fs-3 mt-1"></i>
            <div>
                <h6 class="fw-bold text-primary mb-1">Design Pattern Selection & Architectural Justification</h6>
                <p class="mb-0 small text-secondary">
                    Energy meters transmit sensitive electrical telemetry across diverse, untrusted networks. 
                    Using the <strong>Decorator Pattern</strong>, security responsibilities (<em>AuthenticationDecorator</em>, 
                    <em>EncryptionDecorator</em>, and <em>CompressionDecorator</em>) wrap the core <code>DataStream</code> 
                    dynamically at runtime without modifying the underlying <code>EnergyMeterDataStream</code>. 
                    This adheres strictly to the <strong>Open/Closed Principle (OCP)</strong> and <strong>Single Responsibility Principle (SRP)</strong>, 
                    allowing layers to be composed, reordered, or removed seamlessly.
                </p>
            </div>
        </div>
    </div>

    <div class="row g-4">
        <!-- Left Column: Pipeline Configuration & Sender -->
        <div class="col-lg-6">
            <div class="sc-card">
                <div class="sc-card-header">
                    <div>
                        <i class="fas fa-paper-plane me-2 text-primary"></i>
                        <strong>Telemetry Sender / Stream Producer</strong>
                    </div>
                    <span class="badge bg-primary">Outbound Pipeline</span>
                </div>
                <div class="sc-card-body">
                    <!-- Quick Presets -->
                    <label class="form-label fw-bold small text-muted">Select Smart Meter Preset:</label>
                    <div class="d-flex flex-wrap gap-2 mb-3">
                        <c:forEach var="meter" items="${sampleMeters}">
                            <button type="button" class="btn btn-sm btn-outline-secondary" 
                                    onclick="loadSamplePayload('${meter.meterId}', '${meter.activePowerKw}', '${meter.voltageV}', '${meter.currentA}', '${meter.gridFrequencyHz}', '${meter.totalKWh}')">
                                <i class="fas fa-tachometer-alt me-1"></i> ${meter.meterId}
                            </button>
                        </c:forEach>
                    </div>

                    <form action="${pageContext.request.contextPath}/security-stream" method="POST">
                        <input type="hidden" name="action" value="encode" />

                        <div class="mb-3">
                            <label for="meterIdSelect" class="form-label fw-semibold">Target Energy Meter ID:</label>
                            <input type="text" class="form-control form-control-sm font-monospace" id="meterIdSelect" 
                                   name="meterId" value="${selectedMeterId != null ? selectedMeterId : 'MTR-DOWNTOWN-101'}" required />
                        </div>

                        <div class="mb-3">
                            <label for="rawPayloadInput" class="form-label fw-semibold">Raw Telemetry Data (JSON Payload):</label>
                            <textarea class="form-control font-monospace small" id="rawPayloadInput" name="rawPayload" rows="6" required>${rawPayload}</textarea>
                        </div>

                        <!-- Decorator Toggle Checkboxes -->
                        <div class="p-3 bg-light rounded border mb-3">
                            <label class="form-label fw-bold text-dark d-block mb-2">
                                <i class="fas fa-layer-group me-1 text-primary"></i> Attach Security Decorator Layers:
                            </label>

                            <div class="form-check form-switch mb-2">
                                <input class="form-check-input" type="checkbox" id="chkAuth" name="enableAuth" value="true" 
                                       ${enableAuth != null ? (enableAuth ? 'checked' : '') : 'checked'}>
                                <label class="form-check-label fw-semibold text-dark" for="chkAuth">
                                    <i class="fas fa-key text-success me-1"></i> Authentication Decorator
                                    <span class="badge bg-success-subtle text-success ms-2">HMAC-SHA256 Token</span>
                                </label>
                                <div class="text-muted small ps-4">Ensures message origin integrity and detects unauthorized packet tampering.</div>
                            </div>

                            <div class="form-check form-switch mb-2">
                                <input class="form-check-input" type="checkbox" id="chkEncrypt" name="enableEncrypt" value="true" 
                                       ${enableEncrypt != null ? (enableEncrypt ? 'checked' : '') : 'checked'}>
                                <label class="form-check-label fw-semibold text-dark" for="chkEncrypt">
                                    <i class="fas fa-lock text-primary me-1"></i> Encryption Decorator
                                    <span class="badge bg-primary-subtle text-primary ms-2">AES-CBC 128-bit</span>
                                </label>
                                <div class="text-muted small ps-4">Prevents eavesdropping of sensitive industrial power consumption patterns.</div>
                            </div>

                            <div class="form-check form-switch">
                                <input class="form-check-input" type="checkbox" id="chkCompress" name="enableCompress" value="true" 
                                       ${enableCompress != null ? (enableCompress ? 'checked' : '') : 'checked'}>
                                <label class="form-check-label fw-semibold text-dark" for="chkCompress">
                                    <i class="fas fa-file-archive text-purple me-1"></i> Compression Decorator
                                    <span class="badge bg-info-subtle text-info ms-2">GZIP Deflate</span>
                                </label>
                                <div class="text-muted small ps-4">Optimizes radio bandwidth for dense, high-frequency IoT smart grid sensor telemetry.</div>
                            </div>
                        </div>

                        <button type="submit" class="btn btn-primary w-100 py-2">
                            <i class="fas fa-shield-alt me-1"></i> Transmit Through Decorated Pipeline
                        </button>
                    </form>
                </div>
            </div>
        </div>

        <!-- Right Column: Processed Stream & Reversible Decoding -->
        <div class="col-lg-6">
            <!-- Active Pipeline Structure Display -->
            <c:if test="${not empty encodeResult}">
                <div class="sc-card mb-4">
                    <div class="sc-card-header">
                        <div>
                            <i class="fas fa-cubes text-success me-2"></i>
                            <strong>Active Decorated Pipeline Layers</strong>
                        </div>
                        <span class="badge bg-success">${encodeResult.appliedLayers.size()} Layers</span>
                    </div>
                    <div class="sc-card-body">
                        <div class="mb-3">
                            <c:forEach var="layer" items="${encodeResult.appliedLayers}" varStatus="loop">
                                <div class="pipeline-step ${layer.contains('Authentication') ? 'step-auth' : (layer.contains('Encryption') ? 'step-enc' : (layer.contains('Compression') ? 'step-comp' : ''))}">
                                    <span class="badge bg-secondary rounded-pill">${loop.index + 1}</span>
                                    <div>
                                        <strong>${layer}</strong>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>

                        <div class="row g-2 text-center p-2 bg-light rounded border mb-3">
                            <div class="col-4">
                                <small class="text-muted d-block">Raw Size</small>
                                <strong class="fs-6 text-dark">${encodeResult.originalBytes} Bytes</strong>
                            </div>
                            <div class="col-4 border-start border-end">
                                <small class="text-muted d-block">Secured Size</small>
                                <strong class="fs-6 text-primary">${encodeResult.processedBytes} Bytes</strong>
                            </div>
                            <div class="col-4">
                                <small class="text-muted d-block">Payload Ratio</small>
                                <strong class="fs-6 text-success">${encodeResult.compressionRatio}%</strong>
                            </div>
                        </div>

                        <label class="form-label fw-bold small text-muted">Secured Outbound Packet:</label>
                        <div class="position-relative">
                            <pre class="code-display" id="securedPacketCode">${encodeResult.processedData}</pre>
                            <button type="button" class="btn btn-sm btn-outline-light position-absolute top-0 end-0 m-2"
                                    onclick="copyToClipboard('securedPacketCode', this)">
                                <i class="fas fa-copy"></i>
                            </button>
                        </div>
                    </div>
                </div>
            </c:if>

            <!-- Reversible Decoder / Receiver -->
            <div class="sc-card">
                <div class="sc-card-header">
                    <div>
                        <i class="fas fa-unlock-alt me-2 text-success"></i>
                        <strong>Telemetry Receiver / Stream Consumer</strong>
                    </div>
                    <span class="badge bg-success">Inbound Verification</span>
                </div>
                <div class="sc-card-body">
                    <p class="text-muted small">
                        Demonstrates <strong>stream reversibility</strong>: Inbound packets are stripped, verified, 
                        decrypted, and decompressed layer-by-layer in exact reverse order back to the core stream.
                    </p>

                    <form action="${pageContext.request.contextPath}/security-stream" method="POST">
                        <input type="hidden" name="action" value="decode" />
                        <input type="hidden" name="meterId" value="${selectedMeterId != null ? selectedMeterId : 'MTR-DOWNTOWN-101'}" />
                        <input type="hidden" name="enableAuth" value="${enableAuth != null ? enableAuth : 'true'}" />
                        <input type="hidden" name="enableEncrypt" value="${enableEncrypt != null ? enableEncrypt : 'true'}" />
                        <input type="hidden" name="enableCompress" value="${enableCompress != null ? enableCompress : 'true'}" />

                        <div class="mb-3">
                            <label for="decodeInput" class="form-label fw-semibold">Incoming Secured Stream Payload:</label>
                            <textarea class="form-control font-monospace small" id="decodeInput" name="securedPayload" rows="4" required>${securedPayload}</textarea>
                        </div>

                        <button type="submit" class="btn btn-success w-100 py-2">
                            <i class="fas fa-key me-1"></i> Verify, Decrypt & Decompress
                        </button>
                    </form>

                    <c:if test="${not empty decodeResult}">
                        <hr />
                        <div class="mt-3">
                            <c:choose>
                                <c:when test="${decodeResult.successful}">
                                    <div class="alert alert-success d-flex align-items-center gap-2 py-2 small mb-2">
                                        <i class="fas fa-check-circle fs-5"></i>
                                        <div>${decodeResult.statusMessage}</div>
                                    </div>
                                    <label class="form-label fw-bold small text-muted">Recovered Plaintext Telemetry:</label>
                                    <pre class="code-display">${decodeResult.rawData}</pre>
                                </c:when>
                                <c:otherwise>
                                    <div class="alert alert-danger d-flex align-items-center gap-2 py-2 small mb-2">
                                        <i class="fas fa-exclamation-circle fs-5"></i>
                                        <div>${decodeResult.statusMessage}</div>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="common/footer.jsp" />
