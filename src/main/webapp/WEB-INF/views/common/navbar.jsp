<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<nav class="navbar navbar-expand-lg navbar-dark navbar-sc sticky-top">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">
            <i class="fas fa-city text-info"></i>
            <span>SmartCity360</span>
            <span class="brand-badge">JIAT OODP II</span>
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#scNavbar" 
                aria-controls="scNavbar" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="scNavbar">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link ${activePage == 'dashboard' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/dashboard">
                        <i class="fas fa-tachometer-alt me-1"></i> Dashboard
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${activePage == 'security-stream' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/security-stream">
                        <i class="fas fa-shield-alt me-1 text-primary"></i> Part A: Decorator
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${activePage == 'zone-hierarchy' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/zone-hierarchy">
                        <i class="fas fa-sitemap me-1 text-success"></i> Part B: Composite
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${activePage == 'complaints' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/complaints">
                        <i class="fas fa-users-cog me-1 text-warning"></i> Part C: Chain of Resp.
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${activePage == 'streetlights' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/streetlights">
                        <i class="fas fa-lightbulb me-1 text-info"></i> Part D: Flyweight
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${activePage == 'policies' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/policies">
                        <i class="fas fa-code me-1 text-danger"></i> Part E: Interpreter
                    </a>
                </li>
            </ul>

            <div class="d-flex align-items-center gap-2">
                <form action="${pageContext.request.contextPath}/reset-demo-data" method="POST" class="d-inline"
                      onsubmit="return confirm('Reset all repository records back to initial realistic demo seed data?');">
                    <button type="submit" class="btn btn-outline-light btn-sm" title="Reload clean seed data">
                        <i class="fas fa-undo-alt me-1"></i> Reset Data
                    </button>
                </form>
                <span class="badge bg-secondary text-light px-2 py-1" style="font-size:0.75rem;">
                    <i class="fas fa-server me-1"></i> Payara 6 / EE 10
                </span>
            </div>
        </div>
    </div>
</nav>
