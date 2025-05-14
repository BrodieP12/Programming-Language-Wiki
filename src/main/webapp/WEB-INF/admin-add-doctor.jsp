<div class="container py-4">
    <a href="doctor-list" class="btn btn-primary" role="button">View All Doctors</a>
    <h1>Add Doctor</h1>
    <c:if test="${not empty doctorAdded}">
        <div class="alert <c:choose><c:when test="${doctorAdded == true}">alert-success</c:when><c:when test="${doctorAdded == false}">alert-danger</c:when><c:otherwise></c:otherwise></c:choose>" role="alert">
                ${doctorAddedMessage}
        </div>
    </c:if>
    <%-- A Bootstrap row contains a grid of 12 columns --%>
    <form class="row g-3" method="POST" action="add-doctor">
        <div class="col-md-4">
            <label for="firstName" class="form-label">First Name</label>
            <input type="text" class="form-control <c:choose><c:when test="${firstNameError == true}">is-invalid</c:when><c:when test="${firstNameError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="firstName" name="firstName" value="${firstName}">
            <div class="<c:choose><c:when test="${firstNameError == true}">invalid-feedback</c:when><c:when test="${firstNameError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                ${firstNameMessage}
            </div>
        </div>
        <%-- col-md-3 means the column will be 1/4 of the row's width  --%>
        <div class="col-md-4">
            <label for="lastName" class="form-label">Last Name</label>
            <input type="text" class="form-control <c:choose><c:when test="${lastNameError == true}">is-invalid</c:when><c:when test="${lastNameError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="lastName" name="lastName" value="${lastName}">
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
                        <input class="form-check-input" type="checkbox" id="filter-${specialty.id}" name="specialties" value="${specialty.id}" <c:if test="${cfn:contains(specialtyArr, specialty.id)}">checked</c:if>>
                        <label class="form-check-label" for="filter-${specialty.id}">${specialty.name}</label>
                    </div>
                </c:forEach>
            </div>
            <div class="<c:choose><c:when test="${specialtyError == true}">invalid-feedback</c:when><c:when test="${specialtyError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
            ${specialtyMessage}
            </div>
        </div>
        <div class="col-12">
            <button class="btn btn-secondary" type="submit">Submit</button>
        </div>
    </form>
</div>