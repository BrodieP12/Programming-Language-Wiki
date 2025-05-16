<div class="container py-4">
    <div class="row">
        <!-- Main content START -->
        <div class="col-xl-12">
            <!-- Title -->
            <h1>All Users</h1>
            <p class="lead">
                <c:choose>
                    <c:when test="${languages.size() == 1}">There is 1 Programming Language</c:when>
                    <c:otherwise>There are ${languages.size()} Programming Languages</c:otherwise>
                </c:choose>
            </p>
            <c:if test="${languages.size() > 0}">
                <div class="table-responsive-xxl">
                    <table class="table table-striped">
                        <thead>
                        <tr>
                            <th scope="col"></th>
                            <th scope="col">Name</th>
                            <th scope="col">Version</th>
                            <th scope="col">Description</th>
                            <th scope="col">Created Year</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${languages}" var="language">
                        <tr>
                            <td>
                                <a href="${appURL}/edit-programming-language?language_id=${language.languageId}"
                                   class="btn btn-sm btn-outline-primary me-2" title="Edit">
                                    <i class="fas fa-pencil-alt"></i>
                                </a>
                                <a href="${appURL}/language-details?language_id=${language.languageId}"
                                   class="btn btn-sm btn-secondary">Details</a>
                            </td>
                            <td>${language.languageName}</td>
                            <td>${language.version}</td>
                            <td>${language.description}</td>
                            <td>${language.createdYear}</td>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div> <%-- Col END --%>
    </div> <%-- Row END --%>
</div> <%-- Container END --%>