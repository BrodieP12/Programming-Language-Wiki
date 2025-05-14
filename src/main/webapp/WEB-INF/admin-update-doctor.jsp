<div class="container py-4">
    <a href="doctor-list" class="btn btn-primary" role="button">View All Doctors</a>
    <h1>Update Doctors</h1>
    <c:choose>
        <c:when test="${empty doctor}">
            <p class="lead">Doctor not found</p>
        </c:when>
        <c:otherwise>
            <c:if test="${not empty doctorUpdated}">
                <div class="alert <c:choose><c:when test="${doctorUpdated == true}">alert-success</c:when><c:when test="${doctorUpdated == false}">alert-danger</c:when><c:otherwise></c:otherwise></c:choose>"
                     role="alert">
                        ${doctorUpdatedMessage}
                </div>
            </c:if>
            <%-- A Bootstrap row contains a grid of 12 columns --%>
            <form class="row g-3" method="POST" action="update-doctor?id=${id}">
                    <%-- col-md-4 means the column will be 1/3 of the row's width  --%>
                <div class="col-md-4">
                    <label for="firstName" class="form-label">First Name</label>
                    <input type="text"
                           class="form-control <c:choose><c:when test="${firstNameError == true}">is-invalid</c:when><c:when test="${firstNameError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>"
                           id="firstName" name="firstName" value="${doctor.firstName}">
                    <div class="<c:choose><c:when test="${firstNameError == true}">invalid-feedback</c:when><c:when test="${firstNameError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${firstNameMessage}
                    </div>
                </div>
                    <%-- col-md-8 means the column will be 2/3 of the row's width  --%>
                <div class="col-md-4">
                    <label for="lastName" class="form-label">Last Name</label>
                    <input type="text"
                           class="form-control <c:choose><c:when test="${lastNameError == true}">is-invalid</c:when><c:when test="${lastNameError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>"
                           id="lastName" name="lastName" value="${doctor.lastName}">
                    <div class="<c:choose><c:when test="${lastNameError == true}">invalid-feedback</c:when><c:when test="${lastNameError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${lastNameMessage}
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card card-body shadow p-4 mb-4">
                        <!-- Title -->
                        <h4 class="mb-2">Specialties</h4>
                        <c:forEach var="specialty" items="${specialties}">
                            <!-- Checkbox -->
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="filter-${specialty.id}"
                                       name="specialties" value="${specialty.id}"
                                       <c:if test="${cfn:contains(specialtyArr, specialty.id)}">checked</c:if>>
                                <label class="form-check-label" for="filter-${specialty.id}">${specialty.name}</label>
                            </div>
                        </c:forEach>
                    </div>
                    <div class="<c:choose><c:when test="${specialtyError == true}">invalid-feedback</c:when><c:when test="${specialtyError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${specialtyMessage}
                    </div>
                </div>
                <input type="hidden" name="id" value="${id}">
                <div class="col-12">
                    <button class="btn btn-secondary" type="submit">Submit form</button>
                </div>
            </form>
        </c:otherwise>
    </c:choose>
</div>