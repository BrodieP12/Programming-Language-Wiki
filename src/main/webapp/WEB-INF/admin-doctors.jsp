<div class="container py-4">
    <div class="row">
        <!-- Main content START -->
        <div class="col-xl-12">
            <!-- Title -->
            <h1>All Doctors</h1>
            <p class="lead">
                <c:choose>
                    <c:when test="${doctors.size() == 1}">There is 1 doctor</c:when>
                    <c:otherwise>There are ${doctors.size()} doctors</c:otherwise>
                </c:choose>
            </p>
            <a href="add-doctor" class="btn btn-primary" role="button">Add New Doctor</a>
            <c:if test="${doctors.size() > 0}">
                <div class="table-responsive-xxl">
                    <table class="table table-striped">
                        <thead>
                        <tr>
                            <th scope="col"></th>
                            <th scope="col">Doctor ID</th>
                            <th scope="col">First name</th>
                            <th scope="col">Last name</th>
                            <th scope="col">Specialties</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${doctors}" var="doctor">
                        <tr>
                            <td>
                                <a href="update-doctor?id=${doctor.ID}" class="btn btn-sm btn-outline-primary">Edit</a>
                                <a href="delete-doctor?id=${doctor.ID}" class="btn btn-sm btn-outline-danger">Delete</a>
                            </td>
                            <td>${doctor.ID}</td>
                            <td>${doctor.firstName}</td>
                            <td>${doctor.lastName}</td>
                            <td>
                                <ul>
                                    <c:forEach items="${doctor.specialties}" var="specialty">
                                        <li>${specialty}</li>
                                    </c:forEach>
                                </ul>
                            </td>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div> <%-- Col END --%>
    </div> <%-- Row END --%>
</div> <%-- Container END --%>