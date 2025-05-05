<div class="container py-4">
    <div class="row">
        <!-- Main content START -->
        <div class="col-xl-12">
            <!-- Title -->
            <h1>All Users</h1>
            <p class="lead">
                <c:choose>
                    <c:when test="${programming_languages.size() == 1}">There is 1 available programming language</c:when>
                    <c:otherwise>There are ${programming_languages.size()} programming languages available</c:otherwise>
                </c:choose>
            </p>
            <c:if test="${programming_languages.size() > 0}">
                <div class="table-responsive">
                    <table class="table table-bordered">
                        <thead>
                        <tr>
                            <th scope="col">Icon</th>
                            <th scope="col">Programming Language</th>
                            <th scope="col">Version</th>
                            <th scope="col">Aliases</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${programming_languages}" var="prog_lang">
                        <tr>
                            <td>
                                <a href="edit-user?programming_language_id=${prog_lang.languageId}" class="btn btn-sm btn-outline-primary">Edit</a>
                                <a href="delete-user?programming_language_id=${prog_lang.language_id}" class="btn btn-sm btn-outline-danger">Delete</a>
                            </td>
                            <td>${user.firstName}</td>
                            <td>${user.lastName}</td>
                            <td>${user.email}</td>
                            <td>${user.phone}</td>
                            <td>${user.language}</td>
                            <td>${user.status}</td>
                            <td>${user.privileges}</td>
                            <td>${user.createdAt}</td>
                            <td>${user.timezone}</td>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div> <%-- Col END --%>
    </div>
</div>