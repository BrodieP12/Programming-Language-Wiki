<script>
  const contextPath = "${pageContext.request.contextPath}";
</script>
<%@ include file="modals/page/aliasModal.jspf" %>
<%@ include file="modals/page/bestUsedForModal.jspf" %>
<%@ include file="modals/page/developerModal.jspf" %>
<%@ include file="modals/page/designerModal.jspf" %>
<%@ include file="modals/page/fileExtensionsModal.jspf" %>
<%@ include file="modals/page/implementedInModal.jspf" %>
<%@ include file="modals/page/languageRelationModal.jspf"%>
<%@ include file="modals/page/languageTypesModal.jspf" %>
<%@ include file="modals/page/namedAfterModal.jspf" %>
<%@ include file="modals/page/paradigmsModal.jspf" %>
<%@ include file="modals/page/operatingSystemsModal.jspf" %>
<%@ include file="modals/page/proConsModal.jspf" %>
<style>
  #svgPreview {
    width: 100%;
    height: auto;
    /*border: 1px dashed #ccc;*/
    padding: 10px;
    margin-top: 10px;
    /*background-color: #f8f9fa;*/
  }
  /*.sidebar {*/
  /*  background: #f1f1f1;*/
  /*  padding: 1rem;*/
  /*  height: 100vh;*/
  /*}*/
  .form-section {
    margin-bottom: 2rem;
  }
  /*.card-header {*/
  /*  background-color: #e9ecef;*/
  /*  font-weight: bold;*/
  /*}*/
  .btn-outline-primary i,
  .btn-outline-warning i,
  .btn-outline-info i,
  .btn-outline-success i,
  .btn-outline-secondary i,
  .btn-outline-dark i {
    margin-right: 5px;
  }
  /*.list-group-item {*/
  /*  padding: 0.5rem 1rem;*/
  /*}*/
</style>
<div class=" container py-4" data-bs-theme="dark">
<h2 class="mb-4 text-primary">Add a Programming Language</h2>

<!-- Form container -->
<form class="needs-validation" novalidate>

  <!-- Language Info Section -->
  <section id="languageInfo" class="form-section">
    <div class="card">
      <div class="card-header"><i class="fas fa-info-circle"></i> Language Information</div>
      <div class="card-body row g-3">
        <div class="col-md-6">
          <label for="language" class="form-label">Language</label>
          <input type="text" class="form-control" id="language" name="language" required>
        </div>
        <div class="col-md-6">
          <label for="version" class="form-label">Version</label>
          <input type="text" class="form-control" id="version" name="version">
        </div>
        <div class="col-md-6">
          <label for="createdYear" class="form-label">Created Year</label>
          <input type="number" class="form-control" id="createdYear" name="createdYear" min="1950" max="2099">
        </div>

        <!-- Image Upload beside Created Year -->
        <div class="col-md-6">
          <label for="iconFile" class="form-label">
            <i class="fas fa-image"></i> Upload Language Icon
          </label>
          <input type="file" class="form-control" id="iconFile" name="iconFile" accept="image/*" required>
          <div id="iconPreview" class="bg-white border rounded text-center mt-2 p-2">
            <span class="text-muted">Image preview will appear here...</span>
          </div>
        </div>

        <!-- Description full width and larger -->
        <div class="col-12">
          <label for="description" class="form-label">Description</label>
          <textarea class="form-control" id="description" name="description" rows="5"></textarea>
        </div>
      </div>
    </div>
  </section>

  <!-- URLs Section -->
  <section id="urls" class="form-section">
    <div class="card">
      <div class="card-header"><i class="fas fa-link"></i> URLs & Resources</div>
      <div class="card-body row g-3">
        <div class="col-md-6">
          <label for="wikipediaUrl" class="form-label"><i class="fab fa-wikipedia-w"></i> Wikipedia</label>
          <input type="url" class="form-control" id="wikipediaUrl" name="wikipediaUrl">
        </div>
        <div class="col-md-6">
          <label for="homepageUrl" class="form-label"><i class="fas fa-home"></i> Homepage</label>
          <input type="url" class="form-control" id="homepageUrl" name="homepageUrl">
        </div>
        <div class="col-md-6">
          <label for="githubUrl" class="form-label"><i class="fab fa-github"></i> GitHub</label>
          <input type="url" class="form-control" id="githubUrl" name="githubUrl">
        </div>
        <div class="col-md-6">
          <label for="wikidataUrl" class="form-label"><i class="fas fa-database"></i> Wikidata</label>
          <input type="url" class="form-control" id="wikidataUrl" name="wikidataUrl">
        </div>
        <div class="col-md-6">
          <label for="stackoverflowUrl" class="form-label"><i class="fab fa-stack-overflow"></i> StackOverflow</label>
          <input type="url" class="form-control" id="stackoverflowUrl" name="stackoverflowUrl">
        </div>
        <div class="col-md-6">
          <label for="quoraUrl" class="form-label"><i class="fab fa-quora"></i> Quora</label>
          <input type="url" class="form-control" id="quoraUrl" name="quoraUrl">
        </div>
        <div class="col-md-6">
          <label for="redditUrl" class="form-label"><i class="fab fa-reddit"></i> Reddit</label>
          <input type="url" class="form-control" id="redditUrl" name="redditUrl">
        </div>
      </div>
    </div>
  </section>

  <!-- Metadata Section -->
  <section id="metadata" class="form-section">
    <div class="card">
      <div class="card-header"><i class="fas fa-layer-group"></i> Metadata</div>
      <div class="card-body">
        <div class="d-flex flex-wrap gap-2 mb-3">
          <button type="button" class="btn" style="background-color: #6f42c1; color: #fff;" data-bs-toggle="modal" data-bs-target="#aliasModal">
            <i class="fas fa-pen-nib"></i> Add Aliases
          </button>
          <button type="button" class="btn" style="background-color: #d63384; color: #fff;" data-bs-toggle="modal" data-bs-target="#bestUsedForModal">
            <i class="fas fa-star"></i> Add Best Use Cases
          </button>
          <button type="button" class="btn" style="background-color: #198754; color: #fff;" data-bs-toggle="modal" data-bs-target="#designerModal">
            <i class="fas fa-user-edit"></i> Add Designers
          </button>
          <button type="button" class="btn" style="background-color: #0dcaf0; color: #fff;" data-bs-toggle="modal" data-bs-target="#developerModal">
            <i class="fas fa-user-cog"></i> Add Developers
          </button>
          <button type="button" class="btn" style="background-color: #fd7e14; color: #fff;" data-bs-toggle="modal" data-bs-target="#fileExtensionsModal">
            <i class="fas fa-file-code"></i> Add File Extensions
          </button>
          <button type="button" class="btn" style="background-color: #dc3545; color: #fff;" data-bs-toggle="modal" data-bs-target="#implementedInModal">
            <i class="fas fa-code"></i> Add Implemented In
          </button>
        </div>

        <div class="d-flex flex-wrap gap-2 mb-3">
          <button type="button" class="btn" style="background-color: #ffc107; color: #212529;" data-bs-toggle="modal" data-bs-target="#languageRelationModal" data-relation-type="influencedBy">
            <i class="fas fa-brain"></i> Add Influenced By
          </button>
          <button type="button" class="btn" style="background-color: #0d6efd; color: #fff;" data-bs-toggle="modal" data-bs-target="#languageRelationModal" data-relation-type="influenced">
            <i class="fas fa-rocket"></i> Add Influenced
          </button>
          <button type="button" class="btn" style="background-color: #6610f2; color: #fff;" data-bs-toggle="modal" data-bs-target="#languageTypesModal">
            <i class="fas fa-tags"></i> Add Language Types
          </button>
          <button type="button" class="btn" style="background-color: #20c997; color: #fff;" data-bs-toggle="modal" data-bs-target="#namedAfterModal">
            <i class="fas fa-user-tag"></i> Add Named After
          </button>
          <button type="button" class="btn" style="background-color: #adb5bd; color: #212529;" data-bs-toggle="modal" data-bs-target="#operatingSystemsModal">
            <i class="fas fa-desktop"></i> Add Operating Systems
          </button>
          <button type="button" class="btn" style="background-color: #198754; color: #fff;" data-bs-toggle="modal" data-bs-target="#paradigmsModal">
            <i class="fas fa-project-diagram"></i> Add Paradigms
          </button>
          <button type="button" class="btn" style="background-color: #e83e8c; color: #fff;" data-bs-toggle="modal" data-bs-target="#proConsModal">
            <i class="fas fa-thumbs-up"></i> Add Pros & Cons
          </button>
        </div>
      </div>
    </div>
  </section>
<%--<div class="container mt-5">--%>
<%--  <h2 class="mb-4">Add a Programming Language</h2>--%>

<%--  <form action="${pageContext.request.contextPath}/uploadSVG" method="post" enctype="multipart/form-data" class="row g-3 needs-validation" novalidate onsubmit="handleSubmit(event)">--%>
<%--    <!-- Language Info -->--%>
<%--    <div class="card mb-4">--%>
<%--      <div class="card-header fw-bold">Language Info</div>--%>
<%--      <div class="card-body row g-3">--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="language" class="form-label">Language</label>--%>
<%--          <input type="text" class="form-control" id="language" name="language" required>--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="version" class="form-label">Version</label>--%>
<%--          <input type="text" class="form-control" id="version" name="version">--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="createdYear" class="form-label">Created Year</label>--%>
<%--          <input type="number" class="form-control" id="createdYear" name="createdYear" min="1950" max="2099">--%>
<%--        </div>--%>

<%--        <div class="card-body">--%>
<%--          <label for="description" class="form-label">Description</label>--%>
<%--          <textarea class="form-control" id="description" name="description" rows="3"></textarea>--%>
<%--        </div>--%>

<%--      </div>--%>
<%--    </div>--%>

<%--    <!-- URLs -->--%>
<%--    <div class="card mb-4">--%>
<%--      <div class="card-header fw-bold">URLs & Resources</div>--%>
<%--      <div class="card-body row g-3">--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="wikipediaUrl" class="form-label">Wikipedia</label>--%>
<%--          <input type="url" class="form-control" id="wikipediaUrl" name="wikipediaUrl">--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="homepageUrl" class="form-label">Homepage</label>--%>
<%--          <input type="url" class="form-control" id="homepageUrl" name="homepageUrl">--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="githubUrl" class="form-label">GitHub</label>--%>
<%--          <input type="url" class="form-control" id="githubUrl" name="githubUrl">--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="wikidataUrl" class="form-label">Wikidata</label>--%>
<%--          <input type="url" class="form-control" id="wikidataUrl" name="wikidataUrl">--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="stackoverflowUrl" class="form-label">StackOverflow</label>--%>
<%--          <input type="url" class="form-control" id="stackoverflowUrl" name="stackoverflowUrl">--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="quoraUrl" class="form-label">Quora</label>--%>
<%--          <input type="url" class="form-control" id="quoraUrl" name="quoraUrl">--%>
<%--        </div>--%>
<%--        <div class="col-md-6">--%>
<%--          <label for="redditUrl" class="form-label">Reddit</label>--%>
<%--          <input type="url" class="form-control" id="redditUrl" name="redditUrl">--%>
<%--        </div>--%>
<%--      </div>--%>
<%--    </div>--%>

<%--    <!-- Options -->--%>
<%--    <div class="card mb-4">--%>
<%--      <div class="card-header fw-bold">Options</div>--%>
<%--      <div class="card-body row g-3">--%>
<%--        <div class="col-md-4 d-flex align-items-center">--%>
<%--          <input class="form-check-input me-2" type="checkbox" id="availableForCompiler" name="availableForCompiler" value="true">--%>
<%--          <label class="form-check-label" for="availableForCompiler">Available for Compiler</label>--%>
<%--        </div>--%>
<%--        <div class="col-md-4 d-flex align-items-center">--%>
<%--          <input class="form-check-input me-2" type="checkbox" id="displayedOnHomepage" name="displayedOnHomepage" value="true">--%>
<%--          <label class="form-check-label" for="displayedOnHomepage">Display on Homepage</label>--%>
<%--        </div>--%>
<%--        <div class="col-md-4 flex align-items-center">--%>
<%--          <input class="form-check-input me-2" type="checkbox" id="premium" name="premium" value="false">--%>
<%--          <label class="form-check-label" for="premium">Premium</label>--%>
<%--        </div>--%>
<%--      </div>--%>
<%--    </div>--%>

<%--    <!-- Aliases Section -->--%>
<%--    <div class="mb-3">--%>
<%--      <button type="button" class="btn btn-outline-primary" data-bs-toggle="modal" data-bs-target="#aliasModal">--%>
<%--        Add Aliases--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <!-- Live Editable Preview -->--%>
<%--    <div class="card mb-3">--%>
<%--      <div class="card-header">Current Aliases</div>--%>
<%--      <div class="card-body">--%>
<%--        <ul id="aliasPreviewList" class="list-group list-group-flush"></ul>--%>
<%--      </div>--%>
<%--    </div>--%>

<%--    <!-- Trigger Modal -->--%>
<%--    <button type="button" class="btn btn-outline-primary mb-2" data-bs-toggle="modal" data-bs-target="#bestUsedForModal">--%>
<%--      Add Best Use Cases--%>
<%--    </button>--%>

<%--    <!-- Live Preview -->--%>
<%--    <div class="card mb-3">--%>
<%--      <div class="card-header">Best Used For</div>--%>
<%--      <div class="card-body">--%>
<%--        <ul id="bestUsedForPreviewList" class="list-group list-group-flush"></ul>--%>
<%--      </div>--%>
<%--    </div>--%>

<%--    <!-- Designer Modal Trigger -->--%>
<%--    <button type="button" class="btn btn-outline-primary mb-2" data-bs-toggle="modal" data-bs-target="#designerModal">--%>
<%--      Add Designers--%>
<%--    </button>--%>

<%--    <!-- Designer Preview -->--%>
<%--    <div class="card mb-3">--%>
<%--      <div class="card-header">Selected Designers</div>--%>
<%--      <ul id="designerPreviewList" class="list-group list-group-flush"></ul>--%>
<%--    </div>--%>



<%--    <!-- Developer Modal Trigger -->--%>
<%--    <button type="button" class="btn btn-outline-primary mb-2" data-bs-toggle="modal" data-bs-target="#developerModal">--%>
<%--      Add Developers--%>
<%--    </button>--%>

<%--    <!-- Developer Preview -->--%>
<%--    <div class="card mb-3">--%>
<%--      <div class="card-header">Selected Developers</div>--%>
<%--      <ul id="developerPreviewList" class="list-group list-group-flush"></ul>--%>
<%--    </div>--%>



<%--    <!-- Trigger button -->--%>
<%--    <button type="button" class="btn btn-outline-primary mb-2" data-bs-toggle="modal" data-bs-target="#fileExtensionsModal">--%>
<%--      Add File Extensions--%>
<%--    </button>--%>

<%--    <!-- Preview -->--%>
<%--    <div class="card mb-3">--%>
<%--      <div class="card-header">File Extensions</div>--%>
<%--      <ul id="fileExtensionPreviewList" class="list-group list-group-flush"></ul>--%>
<%--    </div>--%>



<%--    <!-- Modal trigger -->--%>
<%--    <button type="button" class="btn btn-outline-primary mb-2" data-bs-toggle="modal" data-bs-target="#implementedInModal">--%>
<%--      Add Implemented In--%>
<%--    </button>--%>

<%--    <!-- Preview -->--%>
<%--    <div class="card mb-3">--%>
<%--      <div class="card-header">Implemented In</div>--%>
<%--      <ul id="implementedInPreviewList" class="list-group list-group-flush"></ul>--%>
<%--    </div>--%>



<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Influenced By</label>--%>
<%--      <button type="button" class="btn btn-outline-warning" onclick="openLanguageRelationModal('influencedBy')">--%>
<%--        <i class="bi bi-brain"></i> Add Influenced By--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Influenced</label>--%>
<%--      <button type="button" class="btn btn-outline-primary" onclick="openLanguageRelationModal('influenced')">--%>
<%--        <i class="bi bi-rocket-takeoff"></i> Add Influenced--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <input type="hidden" id="influencedByJson" name="influencedByJson" />--%>
<%--    <input type="hidden" id="influencedJson" name="influencedJson" />--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Influenced By</label>--%>
<%--      <ul class="list-group" id="influencedByPreview">--%>
<%--        <li class="list-group-item text-muted">Nothing added yet.</li>--%>
<%--      </ul>--%>
<%--    </div>--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Influenced</label>--%>
<%--      <ul class="list-group" id="influencedPreview">--%>
<%--        <li class="list-group-item text-muted">Nothing added yet.</li>--%>
<%--      </ul>--%>
<%--    </div>--%>


<%--    <!--<script src=${appURL}/scripts/modals/languageRelationModal.js></script>-->--%>

<%--    <!-- LANGUAGE TYPES BUTTON -->--%>
<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Language Types</label>--%>
<%--      <button type="button" class="btn btn-outline-info" onclick="openLanguageTypesModal()">--%>
<%--        <i class="bi bi-tags"></i> Add Language Types--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <!-- PREVIEW LIST -->--%>
<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Selected Language Types</label>--%>
<%--      <ul class="list-group" id="languageTypesPreview">--%>
<%--        <li class="list-group-item text-muted">Nothing added yet.</li>--%>
<%--      </ul>--%>
<%--    </div>--%>

<%--    <!-- HIDDEN JSON INPUT -->--%>
<%--    <input type="hidden" id="languageTypesJson" name="languageTypesJson" />--%>

<%--    <!-- MODAL INCLUDE -->--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Named After</label>--%>
<%--      <button type="button" class="btn btn-outline-secondary" onclick="openNamedAfterModal()">--%>
<%--        <i class="bi bi-person-bounding-box"></i> Add Named After--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Named After</label>--%>
<%--      <ul class="list-group" id="namedAfterPreview">--%>
<%--        <li class="list-group-item text-muted">Nothing added yet.</li>--%>
<%--      </ul>--%>
<%--    </div>--%>

<%--    <input type="hidden" id="namedAfterJson" name="namedAfterJson" />--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Operating Systems</label>--%>
<%--      <button type="button" class="btn btn-outline-dark" onclick="openOperatingSystemsModal()">--%>
<%--        <i class="bi bi-laptop"></i> Add Operating Systems--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Preview</label>--%>
<%--      <ul class="list-group" id="operatingSystemsPreview">--%>
<%--        <li class="list-group-item text-muted">Nothing added yet.</li>--%>
<%--      </ul>--%>
<%--    </div>--%>

<%--    <input type="hidden" id="operatingSystemsJson" name="operatingSystemsJson" />--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Paradigms</label>--%>
<%--      <button type="button" class="btn btn-outline-success" onclick="openParadigmsModal()">--%>
<%--        <i class="bi bi-diagram-3"></i> Add Paradigms--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Preview</label>--%>
<%--      <ul class="list-group" id="paradigmsPreview">--%>
<%--        <li class="list-group-item text-muted">Nothing added yet.</li>--%>
<%--      </ul>--%>
<%--    </div>--%>

<%--    <input type="hidden" id="paradigmsJson" name="paradigmsJson" />--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Pros & Cons</label>--%>

<%--      <button type="button" data-bs-toggle="modal" data-bs-target="#proConsModal" class="btn btn-outline-warning">--%>
<%--        <i class="bi bi-clipboard-check"></i> Add Pros & Cons--%>
<%--      </button>--%>
<%--    </div>--%>

<%--    <div class="mb-3">--%>
<%--      <label class="form-label">Preview</label>--%>
<%--      <div class="table-responsive">--%>
<%--        <table class="table table-bordered">--%>
<%--          <thead class="table-light">--%>
<%--          <tr>--%>
<%--            <th><i class="bi bi-hand-thumbs-up"></i> Pros</th>--%>
<%--            <th><i class="bi bi-hand-thumbs-down"></i> Cons</th>--%>
<%--          </tr>--%>
<%--          </thead>--%>
<%--          <tbody id="proConsPreview">--%>
<%--          <tr><td colspan="2" class="text-muted text-center">Nothing added yet.</td></tr>--%>
<%--          </tbody>--%>
<%--        </table>--%>
<%--      </div>--%>
<%--    </div>--%>

<%--    <input type="hidden" id="proConsJson" name="proConsJson" />--%>

<%--    <!-- SVG Upload -->--%>
<%--    <div class="card mb-4">--%>
<%--      <div class="card-header fw-bold">Upload SVG Icon</div>--%>
<%--      <div class="card-body">--%>
<%--        <label for="svgFile" class="form-label">Choose SVG File</label>--%>
<%--        <input type="file" class="form-control" id="svgFile" name="svgFile" accept=".svg" required>--%>
<%--        <div id="svgPreview" class="bg-white mt-2 text-center"></div>--%>
<%--      </div>--%>
<%--    </div>--%>

<%--    <div class="text-end">--%>
<%--      <button type="submit" class="btn btn-primary">Submit</button>--%>
<%--    </div>--%>

<%--    <div id="uploadStatus" class="mt-3"></div>--%>
<%--  </form>--%>
<%--</div>--%>
</form>
</div>


<!-- Live SVG Preview + AJAX Upload -->
<script>
  document.addEventListener('DOMContentLoaded', function () {
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.forEach(function (tooltipTriggerEl) {
      new bootstrap.Tooltip(tooltipTriggerEl);
    });
  });

  document.getElementById('iconFile').addEventListener('change', function (event) {
    const preview = document.getElementById('iconPreview');
    const file = event.target.files[0];

    if (file && file.type.startsWith("image/")) {
      const reader = new FileReader();
      reader.onload = function (e) {
        preview.innerHTML = `<img src="${e.target.result}" class="img-fluid" alt="Language Icon Preview">`;
      };
      reader.readAsDataURL(file);
    } else {
      preview.innerHTML = "<em class='text-danger'>Please select a valid image file.</em>";
    }
  });

  // AJAX Form Submission
  document.getElementById("languageForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const form = e.target;
    const formData = new FormData(form);
    const status = document.getElementById("uploadStatus");
    status.innerHTML = "<p class='text-muted'>Uploading...</p>";

    fetch(form.action, {
      method: "POST",
      body: formData
    })
            .then(res => res.text())
            .then(html => status.innerHTML = html)
            .catch(err => {
              console.error(err);
              status.innerHTML = "<p class='text-danger'>Upload failed.</p>";
            });
  });

  function handleSubmit(event) {
    event.preventDefault(); // Stop normal form submit

    const fullData = {
      // ===== Basic Fields =====
      languageName: document.getElementById("languageName")?.value || "",
      version: document.getElementById("version")?.value || "",
      description: document.getElementById("description")?.value || "",
      createdYear: parseInt(document.getElementById("createdYear")?.value || "0"),
      premium: document.getElementById("premium")?.checked || false,
      availableForCompiler: document.getElementById("availableForCompiler")?.checked || false,

      // ===== Modal JSON Fields =====
      languageTypes: parseJsonField("languageTypesJson"),
      namedAfter: parseJsonField("namedAfterJson"),
      operatingSystems: parseJsonField("operatingSystemsJson"),
      paradigms: parseJsonField("paradigmsJson"),
      proCons: parseJsonField("proConsJson"),
      influenced: parseJsonField("influencedJson"),
      influencedBy: parseJsonField("influencedByJson"),

      // ===== Optional Fields (URLs etc.) =====
      wikipediaUrl: document.getElementById("wikipediaUrl")?.value || "",
      homepageUrl: document.getElementById("homepageUrl")?.value || "",
      githubUrl: document.getElementById("githubRepoUrl")?.value || "",
      wikidataUrl: document.getElementById("wikidataUrl")?.value || "",
      stackoverflowUrl: document.getElementById("stackoverflowUrl")?.value || "",
      quoraUrl: document.getElementById("quoraUrl")?.value || "",
      redditUrl: document.getElementById("redditUrl")?.value || "",
      displayName: document.getElementById("displayName")?.value || ""
    };

    console.log("📦 Full ProgrammingLanguage JSON:", fullData);
    alert("Check the browser console for the full JSON output.");

    // OPTIONAL: Send it to backend via fetch:
    // fetch("/api/saveLanguage", {
    //   method: "POST",
    //   headers: { "Content-Type": "application/json" },
    //   body: JSON.stringify(fullData)
    // });
  }

  function parseJsonField(id) {
    try {
      const val = document.getElementById(id)?.value;
      return val ? JSON.parse(val) : [];
    } catch (e) {
      console.warn(`❌ Failed to parse JSON from ${id}:`, e);
      return [];
    }
  }
</script>