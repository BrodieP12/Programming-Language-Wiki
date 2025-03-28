<div class="container py-4">
    <h2>Admin - All Customers</h2>
    <div class="table-responsive small">
        <table class="table table-striped table-sm" style="">
            <thead>
            <tr>
                <th scope="col">Edit/Delete</th>
                <th scope="col">Customer</th>
                <th scope="col">Customer Address</th>
                <th scope="col">Customer Contact</th>
                <th scope="col">Customer Email</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${customers}" var="customer">
                <tr>
                    <td>
                        <a href="edit-customer?customer_id=${customer.customer_id}" class="btn btn-sm btn-outline-primary">Edit</a>
                        <a href="delete-customer?customer_id=${customer.customer_id}" class="btn btn-sm btn-outline-danger">Delete</a>
                    </td>
                    <td><a href="view-customer?cust_id=${customer.customer_id}">${customer.customer_name}</a></td>
                    <td>${customer.customer_address}</td>
                    <td>${customer.customer_contact}</td>
                    <td>${customer.customer_email}</td>
                    <td></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
