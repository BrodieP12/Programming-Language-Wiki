<div class="container py-4 my-5">
  <div class="d-flex justify-content-between align-items-center mb-4">
    <h1><i class="fas fa-plus-circle me-2"></i>Add Programming Language</h1>
    <a href="list" class="btn btn-outline-primary" role="button"><i class="fas fa-list me-2"></i>View All Languages</a>
  </div>

  <c:if test="${not empty programmingLanguageAdded}">
    <div class="alert <c:choose><c:when test="${programmingLanguageAdded == true}">alert-success</c:when><c:when test="${programmingLanguageAdded == false}">alert-danger</c:when><c:otherwise>alert-info</c:otherwise></c:choose> alert-dismissible fade show" role="alert">
        ${programmingLanguageAddedMessage}
      <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
  </c:if>

  <form method="POST" action="add-programming-language" novalidate>
    <%-- A Bootstrap row contains a grid of 12 columns --%>

    <div class="card mb-4 shadow-sm">
      <div class="card-header bg-primary text-white">
        <h5 class="mb-0">Basic Information</h5>
      </div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-md-6">
            <label for="languageName" class="form-label">Programming Language Name</label>
            <input type="text" class="form-control <c:choose><c:when test="${languageNameError == true}">is-invalid</c:when><c:when test="${languageNameError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="languageName" name="languageName" value="${languageName}" required>
            <div class="<c:choose><c:when test="${languageNameError == true}">invalid-feedback</c:when><c:when test="${languageNameError == false}">valid-feedback</c:when><c:otherwise>Please enter a language name.</c:otherwise></c:choose>">
              ${languageNameMessage}
            </div>
          </div>

          <%-- col-md-3 means the column will be 1/4 of the row's width --%>
          <%-- Adjusted to col-md-6 for a two-column layout within this card section --%>
          <div class="col-md-6">
            <label for="version" class="form-label">Version</label>
            <input type="text" class="form-control <c:choose><c:when test="${versionError == true}">is-invalid</c:when><c:when test="${versionError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="version" name="version" value="${version}">
            <div class="<c:choose><c:when test="${versionError == true}">invalid-feedback</c:when><c:when test="${versionError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${versionMessage}
            </div>
          </div>

          <div class="col-md-8">
            <label for="iconURL" class="form-label"><i class="fas fa-image me-1"></i>Icon URL</label>
            <div class="input-group">
              <input type="url" class="form-control <c:choose><c:when test="${iconURLError == true}">is-invalid</c:when><c:when test="${iconURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="iconURL" name="iconURL" value="${iconURL}" placeholder="https://example.com/icon.png">
              <button class="btn btn-outline-secondary" type="button" id="previewIconButton">Preview</button>
              <div class="<c:choose><c:when test="${iconURLError == true}">invalid-feedback</c:when><c:when test="${iconURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                ${iconURLMessage}
              </div>
            </div>
          </div>
          <div class="col-md-4 d-flex align-items-center justify-content-center">
            <img id="iconPreview" src="#" alt="Icon Preview" class="img-thumbnail" style="max-height: 60px; display: none;">
          </div>

          <div class="col-12">
            <label for="description" class="form-label">Description</label>
            <textarea class="form-control <c:choose><c:when test="${descriptionError == true}">is-invalid</c:when><c:when test="${descriptionError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="description" name="description" rows="3">${description}</textarea>
            <div class="<c:choose><c:when test="${descriptionError == true}">invalid-feedback</c:when><c:when test="${descriptionError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${descriptionMessage}
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="card mb-4 shadow-sm">
      <div class="card-header bg-info text-white">
        <h5 class="mb-0">Online Presence & Resources</h5>
      </div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-md-6">
            <label for="wikipediaURL" class="form-label"><i class="fab fa-wikipedia-w me-1"></i>Wikipedia URL</label>
            <input type="url" class="form-control <c:choose><c:when test="${wikipediaURLError == true}">is-invalid</c:when><c:when test="${wikipediaURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="wikipediaURL" name="wikipediaURL" value="${wikipediaURL}" placeholder="https://en.wikipedia.org/wiki/Language">
            <div class="<c:choose><c:when test="${wikipediaURLError == true}">invalid-feedback</c:when><c:when test="${wikipediaURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${wikipediaURLMessage}
            </div>
          </div>

          <div class="col-md-6">
            <label for="homepageURL" class="form-label"><i class="fas fa-home me-1"></i>Homepage URL</label>
            <input type="url" class="form-control <c:choose><c:when test="${homepageURLError == true}">is-invalid</c:when><c:when test="${homepageURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="homepageURL" name="homepageURL" value="${homepageURL}" placeholder="https://example.com">
            <div class="<c:choose><c:when test="${homepageURLError == true}">invalid-feedback</c:when><c:when test="${homepageURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${homepageURLMessage}
            </div>
          </div>

          <div class="col-md-6">
            <label for="githubRepoURL" class="form-label"><i class="fab fa-github me-1"></i>Github Repo URL</label>
            <input type="url" class="form-control <c:choose><c:when test="${githubRepoURLError == true}">is-invalid</c:when><c:when test="${githubRepoURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="githubRepoURL" name="githubRepoURL" value="${githubRepoURL}" placeholder="https://github.com/user/repo">
            <div class="<c:choose><c:when test="${githubRepoURLError == true}">invalid-feedback</c:when><c:when test="${githubRepoURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${githubRepoURLMessage}
            </div>
          </div>

          <div class="col-md-6">
            <label for="stackoverflowURL" class="form-label"><i class="fab fa-stack-overflow me-1"></i>Stack Overflow Tag URL</label>
            <input type="url" class="form-control <c:choose><c:when test="${stackoverflowURLError == true}">is-invalid</c:when><c:when test="${stackoverflowURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="stackoverflowURL" name="stackoverflowURL" value="${stackoverflowURL}" placeholder="https://stackoverflow.com/questions/tagged/language">
            <div class="<c:choose><c:when test="${stackoverflowURLError == true}">invalid-feedback</c:when><c:when test="${stackoverflowURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${stackoverflowURLMessage}
            </div>
          </div>

          <div class="col-md-6">
            <label for="wikidataURL" class="form-label"><i class="fas fa-database me-1"></i>Wikidata URL</label>
            <input type="url" class="form-control <c:choose><c:when test="${wikidataURLError == true}">is-invalid</c:when><c:when test="${wikidataURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="wikidataURL" name="wikidataURL" value="${wikidataURL}" placeholder="https://www.wikidata.org/wiki/Qxxxx">
            <div class="<c:choose><c:when test="${wikidataURLError == true}">invalid-feedback</c:when><c:when test="${wikidataURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${wikidataURLMessage}
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="card mb-4 shadow-sm">
      <div class="card-header bg-secondary text-white">
        <h5 class="mb-0">Community & Discussion</h5>
      </div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-md-6">
            <label for="quoraURL" class="form-label"><i class="fab fa-quora me-1"></i>Quora Topic URL</label>
            <input type="url" class="form-control <c:choose><c:when test="${quoraURLError == true}">is-invalid</c:when><c:when test="${quoraURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="quoraURL" name="quoraURL" value="${quoraURL}" placeholder="https://www.quora.com/topic/Language">
            <div class="<c:choose><c:when test="${quoraURLError == true}">invalid-feedback</c:when><c:when test="${quoraURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${quoraURLMessage}
            </div>
          </div>

          <div class="col-md-6">
            <label for="redditURL" class="form-label"><i class="fab fa-reddit-alien me-1"></i>Reddit Topic URL</label>
            <input type="url" class="form-control <c:choose><c:when test="${redditURLError == true}">is-invalid</c:when><c:when test="${redditURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="redditURL" name="redditURL" value="${redditURL}" placeholder="https://www.reddit.com/r/language">
            <div class="<c:choose><c:when test="${redditURLError == true}">invalid-feedback</c:when><c:when test="${redditURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${redditURLMessage}
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="card mb-4 shadow-sm">
      <div class="card-header">
        <h5 class="mb-0">Additional Details</h5>
      </div>
      <div class="card-body">
        <div class="row g-3">
          <div class="col-md-6">
            <label for="createdYear" class="form-label">Created Year</label>
            <input type="number" class="form-control <c:choose><c:when test="${createdYearError == true}">is-invalid</c:when><c:when test="${createdYearError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="createdYear" name="createdYear" value="${createdYear}" placeholder="e.g., 1995" min="1900" max="2099">
            <div class="<c:choose><c:when test="${createdYearError == true}">invalid-feedback</c:when><c:when test="${createdYearError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
              ${createdYearMessage}
            </div>
          </div>

          <div class="col-12">
            <div class="form-check mt-3">
              <input type="checkbox" class="form-check-input <c:if test="${not empty availableForCompiler}">is-invalid</c:if>" value="compilerCompatible" id="availableForCompiler" name="availableForCompiler" <c:if test="${availableForCompiler eq 'compilerCompatible'}">checked</c:if>>
              <label class="form-check-label" for="availableForCompiler">
                Can the programming language be compiled on the details page?
              </label>
              <c:if test="${not empty availableForCompiler}">
                <div class="invalid-feedback">
                  Please confirm compiler compatibility.
                </div>
              </c:if>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="col-12 text-center mt-4">
      <button class="btn btn-success btn-lg" type="submit"><i class="fas fa-check-circle me-2"></i>Submit Language</button>
    </div>
  </form>

  <script>
    // JavaScript for Icon Preview
    const iconUrlInput = document.getElementById('iconURL');
    const previewIconButton = document.getElementById('previewIconButton');
    const iconPreviewImg = document.getElementById('iconPreview');

    function updateIconPreview() {
      const url = iconUrlInput.value;
      if (url) {
        iconPreviewImg.src = url;
        iconPreviewImg.style.display = 'block';
        // Optional: Add error handling for broken image links
        iconPreviewImg.onerror = function() {
          iconPreviewImg.style.display = 'none';
          // You could show a placeholder or an error message here
          console.warn("Icon URL could not be loaded: " + url);
        };
      } else {
        iconPreviewImg.style.display = 'none';
        iconPreviewImg.src = "#"; // Reset src
      }
    }

    if (iconUrlInput && previewIconButton && iconPreviewImg) {
      previewIconButton.addEventListener('click', updateIconPreview);
      iconUrlInput.addEventListener('input', updateIconPreview); // Preview as user types/pastes

      // Initial preview if a URL is already present (e.g. when editing)
      if(iconUrlInput.value) {
        updateIconPreview();
      }
    }
  </script>
</div>