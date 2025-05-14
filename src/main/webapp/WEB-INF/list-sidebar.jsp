<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String multipleListDataJson = (String) request.getAttribute("categories");
    if(multipleListDataJson == null){
        multipleListDataJson = "{}";
    }

%>
<div class="col-lg-3">
    <!-- Responsive offcanvas body START -->
    <div class="offcanvas-lg offcanvas-end" tabindex="-1" id="offcanvasSidebar">
        <div class="offcanvas-header bg-light">
            <h5 class="offcanvas-title" id="offcanvasNavbarLabel">Advanced Filter</h5>
            <button type="button" class="btn-close" data-bs-dismiss="offcanvas" data-bs-target="#offcanvasSidebar"
                    aria-label="Close"></button>
        </div>
        <div class="offcanvas-body p-3" style="max-height: 360px">
            <form method="GET" action="${appURL}/list">
                <input type="hidden" name="page" value="${page}">

                <!-- Category START -->
                <div class="card card-body shadow p-4 mb-4">
                    <!-- Title -->
                    <h4 class="mb-2">Category</h4>

                    <!-- Added Dropdowns -->
                    <div class="mb-3">
                        <!-- First Dropdown -->
                        <label for="filterType" class="form-label">Filter By</label>
                        <select class="form-select mb-3" id="filterType" name="filterType">
                            <option value="" <c:if test="${filterType eq ''}">selected</c:if>>Select Filter Type</option>
                            <option value="best_used_for" <c:if test="${filterType eq 'best_used_for'}">selected</c:if>>Best Used For</option>
                            <option value="types" <c:if test="${filterType eq 'types'}">selected</c:if>>Types</option>
                            <option value="paradigms" <c:if test="${filterType eq 'paradigms'}">selected</c:if>>Paradigm</option>
                        </select>

                        <!-- Second Dropdown (Dynamic) -->
                        <label for="dynamicFilter" class="form-label">Select Value</label>
                        <select class="form-select" id="dynamicFilter" name="dynamicFilter" <c:if test="${empty filterType}">disabled</c:if>>
                            <option value="">Select a filter type first</option>
                            <!-- Dynamic options will be populated here -->
                        </select>
                    </div>
                    <!-- Category END -->

                    <!-- Rest of the code remains the same -->
                    <!-- Limit START -->

                        <!-- Title -->
                        <h4 class="mb-2">Show</h4>
                        <div class="btn-group" role="group" aria-label="Show radio toggle button group">
                            <input type="radio" class="btn-check" id="show-5" autocomplete="off" name="limit" value="5"
                                   <c:if test="${limit eq 5}">checked</c:if>>
                            <label class="btn btn-outline-success" for="show-5">5</label>

                            <input type="radio" class="btn-check" id="show-10" autocomplete="off" name="limit"
                                   value="10" <c:if test="${limit eq 10}">checked</c:if>>
                            <label class="btn btn-outline-success" for="show-10">10</label>

                            <input type="radio" class="btn-check" id="show-20" autocomplete="off" name="limit"
                                   value="20" <c:if test="${limit eq 20}">checked</c:if>>
                            <label class="btn btn-outline-success" for="show-20">20</label>
                        </div>
                    </div>
                    <!-- Limit END -->

                    <!-- Submit Button -->
                    <div class="d-grid text-center m-4">
                        <button type="submit" class="btn btn-primary">Filter Results</button>
                    </div>
            </form><!-- Form End -->
            <ul>
            <c:forEach var="bufp" items="${bestUsedForProjects}">
                <li>${bufp}</li>
            </c:forEach>
            </ul>
        </div><!-- offcanvas-body End -->
    </div><!-- Responsive offcanvas body END -->
</div>
<!-- Right sidebar END -->
<script>


    document.addEventListener('DOMContentLoaded', function () {
        const submittedFilterType = "<c:out value='${filterType}'/>";
        const submittedDynamicFilter = "<c:out value='${dynamicFilter}'/>";

        const filterTypeDropdown = document.getElementById('filterType');
        const dynamicFilterDropdown = document.getElementById('dynamicFilter');

        const categoryOptions = <%= multipleListDataJson %>;

        function populateDynamicFilter(selectedType, valueToSelect){
            if(selectedType){
                dynamicFilterDropdown.disabled = false;
                dynamicFilterDropdown.innerHTML = '<option value="">Select a value</option>';

                const optionsData = {
                    best_used_for: categoryOptions["BestUsedForProjects"],
                    types: categoryOptions["LanguageTypes"],
                    paradigms: categoryOptions["Paradigms"]
                };

                const currentOptions = optionsData[selectedType];
                if(currentOptions && Array.isArray(currentOptions)) {
                    currentOptions.forEach(optionText => {
                        const opt = document.createElement('option');

                        const optValue = optionText.toLowerCase().replace(/ /g, '_');
                        opt.value = optValue;
                        opt.textContent = optionText;
                        dynamicFilterDropdown.appendChild(opt);

                        if(valueToSelect && optValue === valueToSelect) {
                            opt.selected = true;
                        }
                    });
                }
            } else {
                dynamicFilterDropdown.disabled = true;
                dynamicFilterDropdown.innerHTML = '<option value="">Select a filter type first</option>';
                dynamicFilter.selectedIndex = 0;
            }
        }

        // Add event listener to the first dropdown
        filterType.addEventListener('change', function () {
            populateDynamicFilter(this.value, null);
        });

        if(filterTypeDropdown.value) {
            populateDynamicFilter(filterTypeDropdown.value, submittedDynamicFilter);
        } else {
            dynamicFilterDropdown.disabled = true;
            dynamicFilterDropdown.innerHTML = '<option value="">Select a filter type first</option>';
            dynamicFilterDropdown.selectedIndex = 0;
        }
    });
</script>