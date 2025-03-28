<div class="container py-4">
  <a href="add-vendor" class="btn btn-primary" role="button">Add New Vendor</a>
  <h2>Admin - All Vendors</h2>
  <div class="table-responsive small">
    <table class="table table-striped table-sm" style="">
      <thead>
      <tr>
        <th scope="col">Edit/Delete</th>
        <th scope="col">Vendor</th>
        <th scope="col">Vendor Address</th>
        <th scope="col">Vendor Country</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach items="${vendors}" var="vendor">
        <tr>
          <td>
            <a href="${appURL}/update-vendor?vendor_id=${vendor.vend_id}" class="btn btn-sm btn-outline-primary">Edit</a>
            <a href="${appURL}/delete-vendor?vendor_id=${vendor.vend_id}" class="btn btn-sm btn-outline-danger">Delete</a>
          </td>
          <td>${vendor.vend_id}</td>
          <td><a href="${appURL}/view-vendor?cust_id=${vendor.vend_id}">${vendor.vend_name}</a></td>
          <td>${vendor.address.address}</td>
          <td>${vendor.address.country}</td>
          <td></td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>
</div>