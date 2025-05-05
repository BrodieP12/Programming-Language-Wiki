<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<style>
    .language-icon {
        max-width: 150px;
        max-height: 150px;
        object-fit: contain;
    }
    
    .info-section {
        margin-bottom: 30px;
    }
    
    .info-section h3 {
        border-bottom: 2px solid #dee2e6;
        padding-bottom: 8px;
        margin-bottom: 20px;
    }
    
    .badge-section {
        margin-top: 10px;
    }
    
    .badge-section .badge {
        margin-right: 5px;
        margin-bottom: 5px;
        font-size: 0.9rem;
        padding: 6px 12px;
    }
    
    .language-urls a {
        display: block;
        margin-bottom: 8px;
    }
    
    .language-urls i {
        margin-right: 8px;
        width: 16px;
        text-align: center;
    }
    
    .pro-con-list .pro-item {
        color: #198754;
    }
    
    .pro-con-list .con-item {
        color: #dc3545;
    }
</style>

<main>
    <div class="container py-5">
        <div class="row mb-4">
            <div class="col-md-12">
                <a href="${appURL}/programming-languages" class="btn btn-secondary mb-3">
                    <i class="fas fa-arrow-left"></i> Back to List
                </a>
                <div class="card">
                    <div class="card-body">
                        <div class="row">
                            <!-- Language Icon and Basic Info -->
                            <div class="col-md-3 text-center mb-3 mb-md-0">
                                <img src="${language.iconData}" alt="${language.displayName} logo" class="language-icon mb-3">
                                <h2>${language.displayName}</h2>
                                <div class="text-muted mb-2">
                                    <c:if test="${language.createdYear > 0}">
                                        Created in ${language.createdYear}
                                    </c:if>
                                </div>
                                
                                <c:if test="${language.premium}">
                                    <span class="badge bg-warning text-dark">Premium</span>
                                </c:if>
                                <c:if test="${language.availableForCompiler}">
                                    <span class="badge bg-success">Available for Compiler</span>
                                </c:if>
                            </div>
                            
                            <!-- Language Description -->
                            <div class="col-md-9">
                                <h3>Description</h3>
                                <p>${language.description}</p>
                                
                                <!-- Display Version Information -->
                                <c:if test="${not empty language.version}">
                                    <div class="mb-3">
                                        <strong>Version:</strong> ${language.version}
                                    </div>
                                </c:if>
                                
                                <!-- Display Last Updated -->
                                <div class="mb-3">
                                    <strong>Last Updated:</strong> 
                                    <fmt:formatDate value="${language.lastUpdated}" pattern="MMMM d, yyyy" />
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="row">
            <div class="col-md-4">
                <!-- File Extensions Section -->
                <div class="card info-section">
                    <div class="card-body">
                        <h3>File Extensions</h3>
                        <div class="badge-section">
                            <c:choose>
                                <c:when test="${not empty language.fileExtensions}">
                                    <c:forEach items="${language.fileExtensions}" var="ext">
                                        <span class="badge bg-secondary">.${ext.fileExtension}</span>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <p class="text-muted">No file extensions available</p>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
                
                <!-- Language Types Section -->
                <div class="card info-section">
                    <div class="card-body">
                        <h3>Language Types</h3>
                        <div class="badge-section">
                            <c:choose>
                                <c:when test="${not empty language.languageTypes}">
                                    <c:forEach items="${language.languageTypes}" var="type">
                                        <span class="badge bg-primary">${type.type}</span>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <p class="text-muted">No language types available</p>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
                
                <!-- Paradigms Section -->
                <div class="card info-section">
                    <div class="card-body">
                        <h3>Programming Paradigms</h3>
                        <div class="badge-section">
                            <c:choose>
                                <c:when test="${not empty language.paradigms}">
                                    <c:forEach items="${language.paradigms}" var="paradigm">
                                        <span class="badge bg-success">${paradigm.paradigm}</span>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <p class="text-muted">No paradigms available</p>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
                
                <!-- Aliases Section -->
                <div class="card info-section">
                    <div class="card-body">
                        <h3>Also Known As</h3>
                        <c:choose>
                            <c:when test="${not empty language.languageAliases}">
                                <ul class="list-group list-group-flush">
                                    <c:forEach items="${language.languageAliases}" var="alias">
                                        <li class="list-group-item">${alias.alias}</li>
                                    </c:forEach>
                                </ul>
                            </c:when>
                            <c:otherwise>
                                <p class="text-muted">No aliases available</p>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
            
            <div class="col-md-8">
                <!-- Best Used For Section -->
                <div class="card info-section">
                    <div class="card-body">
                        <h3>Best Used For</h3>
                        <c:choose>
                            <c:when test="${not empty language.bestUsedFor}">
                                <div class="list-group">
                                    <c:forEach items="${language.bestUsedFor}" var="useCase">
                                        <div class="list-group-item">
                                            <h5 class="mb-1">${useCase.projectType}</h5>
                                            <p class="mb-1">${useCase.reason}</p>
                                        </div>
                                    </c:forEach>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <p class="text-muted">No use cases available</p>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                
                <!-- Pros and Cons Section -->
                <div class="card info-section">
                    <div class="card-body">
                        <h3>Pros & Cons</h3>
                        <c:choose>
                            <c:when test="${not empty language.proCons}">
                                <div class="row">
                                    <div class="col-md-6">
                                        <h5><i class="fas fa-thumbs-up text-success"></i> Pros</h5>
                                        <ul class="list-group list-group-flush pro-con-list">
                                            <c:forEach items="${language.proCons}" var="proCon">
                                                <c:if test="${proCon.pro}">
                                                    <li class="list-group-item pro-item">
                                                        <i class="fas fa-plus-circle"></i> ${proCon.reason}
                                                    </li>
                                                </c:if>
                                            </c:forEach>
                                        </ul>
                                    </div>
                                    <div class="col-md-6">
                                        <h5><i class="fas fa-thumbs-down text-danger"></i> Cons</h5>
                                        <ul class="list-group list-group-flush pro-con-list">
                                            <c:forEach items="${language.proCons}" var="proCon">
                                                <c:if test="${!proCon.pro}">
                                                    <li class="list-group-item con-item">
                                                        <i class="fas fa-minus-circle"></i> ${proCon.reason}
                                                    </li>
                                                </c:if>
                                            </c:forEach>
                                        </ul>
                                    </div>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <p class="text-muted">No pros and cons available</p>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                
                <!-- External Links Section -->
                <div class="card info-section">
                    <div class="card-body">
                        <h3>External Resources</h3>
                        <div class="language-urls">
                            <c:if test="${not empty language.homepageUrl}">
                                <a href="${language.homepageUrl}" target="_blank" class="d-block">
                                    <i class="fas fa-home"></i> Official Website
                                </a>
                            </c:if>
                            <c:if test="${not empty language.wikipediaUrl}">
                                <a href="${language.wikipediaUrl}" target="_blank" class="d-block">
                                    <i class="fab fa-wikipedia-w"></i> Wikipedia
                                </a>
                            </c:if>
                            <c:if test="${not empty language.githubRepoUrl}">
                                <a href="${language.githubRepoUrl}" target="_blank" class="d-block">
                                    <i class="fab fa-github"></i> GitHub Repository
                                </a>
                            </c:if>
                            <c:if test="${not empty language.stackoverflowUrl}">
                                <a href="${language.stackoverflowUrl}" target="_blank" class="d-block">
                                    <i class="fab fa-stack-overflow"></i> Stack Overflow
                                </a>
                            </c:if>
                            <c:if test="${not empty language.quoraUrl}">
                                <a href="${language.quoraUrl}" target="_blank" class="d-block">
                                    <i class="fab fa-quora"></i> Quora
                                </a>
                            </c:if>
                            <c:if test="${not empty language.redditUrl}">
                                <a href="${language.redditUrl}" target="_blank" class="d-block">
                                    <i class="fab fa-reddit"></i> Reddit
                                </a>
                            </c:if>
                            <c:if test="${not empty language.wikidataUrl}">
                                <a href="${language.wikidataUrl}" target="_blank" class="d-block">
                                    <i class="fas fa-database"></i> Wikidata
                                </a>
                            </c:if>
                            <c:if test="${empty language.homepageUrl && empty language.wikipediaUrl && empty language.githubRepoUrl && empty language.stackoverflowUrl && empty language.quoraUrl && empty language.redditUrl && empty language.wikidataUrl}">
                                <p class="text-muted">No external resources available</p>
                            </c:if>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</main>