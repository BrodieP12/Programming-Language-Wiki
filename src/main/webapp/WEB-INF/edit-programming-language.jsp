<div class="container py-4 my-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1><i class="fas fa-plus-circle me-2"></i>Edit Programming Language</h1>
        <a href="list" class="btn btn-outline-primary" role="button"><i class="fas fa-list me-2"></i>View All Languages</a>
    </div>

    <c:if test="${not empty programmingLanguageAdded}">
        <div class="alert <c:choose><c:when test="${programmingLanguageAdded == true}">alert-success</c:when><c:when test="${programmingLanguageAdded == false}">alert-danger</c:when><c:otherwise>alert-info</c:otherwise></c:choose> alert-dismissible fade show" role="alert">
                ${programmingLanguageAddedMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>
    <button type="button" id="delete" class="btn btn-danger" onclick()>Delete</button>
    <form method="POST" action="edit-programming-language?id=${language_id}" novalidate>
        <%-- A Bootstrap row contains a grid of 12 columns --%>

        <div class="card mb-4 shadow-sm">
            <div class="card-header bg-primary text-white">
                <h5 class="mb-0">Basic Information</h5>
            </div>
            <div class="card-body">
                <div class="row g-3">
                    <div class="col-md-6">
                        <label for="languageName" class="form-label">Programming Language Name</label>
                        <input type="text" class="form-control <c:choose><c:when test="${languageNameError == true}">is-invalid</c:when><c:when test="${languageNameError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="languageName" name="languageName" value="${language.languageName}" required>
                        <div class="<c:choose><c:when test="${languageNameError == true}">invalid-feedback</c:when><c:when test="${languageNameError == false}">valid-feedback</c:when><c:otherwise>Please enter a language name.</c:otherwise></c:choose>">
                            ${languageNameMessage}
                        </div>
                    </div>

                    <%-- col-md-3 means the column will be 1/4 of the row's width --%>
                    <%-- Adjusted to col-md-6 for a two-column layout within this card section --%>
                    <div class="col-md-6">
                        <label for="version" class="form-label">Version</label>
                        <input type="text" class="form-control <c:choose><c:when test="${versionError == true}">is-invalid</c:when><c:when test="${versionError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="version" name="version" value="${language.version}">
                        <div class="<c:choose><c:when test="${versionError == true}">invalid-feedback</c:when><c:when test="${versionError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${versionMessage}
                        </div>
                    </div>

                    <div class="col-md-8">
                        <label for="iconURL" class="form-label"><i class="fas fa-image me-1"></i>Icon URL</label>
                        <div class="input-group">
                            <input type="url" class="form-control <c:choose><c:when test="${iconURLError == true}">is-invalid</c:when><c:when test="${iconURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="iconURL" name="iconURL" value="${language.icon}" placeholder="https://example.com/icon.png">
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
                        <textarea class="form-control <c:choose><c:when test="${descriptionError == true}">is-invalid</c:when><c:when test="${descriptionError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="description" name="description" rows="3">${language.description}</textarea>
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
                        <input type="url" class="form-control <c:choose><c:when test="${wikipediaURLError == true}">is-invalid</c:when><c:when test="${wikipediaURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="wikipediaURL" name="wikipediaURL" value="${language.wikipediaUrl}" placeholder="https://en.wikipedia.org/wiki/Language">
                        <div class="<c:choose><c:when test="${wikipediaURLError == true}">invalid-feedback</c:when><c:when test="${wikipediaURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${wikipediaURLMessage}
                        </div>
                    </div>

                    <div class="col-md-6">
                        <label for="homepageURL" class="form-label"><i class="fas fa-home me-1"></i>Homepage URL</label>
                        <input type="url" class="form-control <c:choose><c:when test="${homepageURLError == true}">is-invalid</c:when><c:when test="${homepageURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="homepageURL" name="homepageURL" value="${language.homepageUrl}" placeholder="https://example.com">
                        <div class="<c:choose><c:when test="${homepageURLError == true}">invalid-feedback</c:when><c:when test="${homepageURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${homepageURLMessage}
                        </div>
                    </div>

                    <div class="col-md-6">
                        <label for="githubRepoURL" class="form-label"><i class="fab fa-github me-1"></i>Github Repo URL</label>
                        <input type="url" class="form-control <c:choose><c:when test="${githubRepoURLError == true}">is-invalid</c:when><c:when test="${githubRepoURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="githubRepoURL" name="githubRepoURL" value="${language.githubRepoUrl}" placeholder="https://github.com/user/repo">
                        <div class="<c:choose><c:when test="${githubRepoURLError == true}">invalid-feedback</c:when><c:when test="${githubRepoURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${githubRepoURLMessage}
                        </div>
                    </div>

                    <div class="col-md-6">
                        <label for="stackoverflowURL" class="form-label"><i class="fab fa-stack-overflow me-1"></i>Stack Overflow Tag URL</label>
                        <input type="url" class="form-control <c:choose><c:when test="${stackoverflowURLError == true}">is-invalid</c:when><c:when test="${stackoverflowURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="stackoverflowURL" name="stackoverflowURL" value="${language.stackoverflowUrl}" placeholder="https://stackoverflow.com/questions/tagged/language">
                        <div class="<c:choose><c:when test="${stackoverflowURLError == true}">invalid-feedback</c:when><c:when test="${stackoverflowURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${stackoverflowURLMessage}
                        </div>
                    </div>

                    <div class="col-md-6">
                        <label for="wikidataURL" class="form-label"><i class="fas fa-database me-1"></i>Wikidata URL</label>
                        <input type="url" class="form-control <c:choose><c:when test="${wikidataURLError == true}">is-invalid</c:when><c:when test="${wikidataURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="wikidataURL" name="wikidataURL" value="${language.wikidataUrl}" placeholder="https://www.wikidata.org/wiki/Qxxxx">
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
                        <input type="url" class="form-control <c:choose><c:when test="${quoraURLError == true}">is-invalid</c:when><c:when test="${quoraURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="quoraURL" name="quoraURL" value="${language.quoraUrl}" placeholder="https://www.quora.com/topic/Language">
                        <div class="<c:choose><c:when test="${quoraURLError == true}">invalid-feedback</c:when><c:when test="${quoraURLError == false}">valid-feedback</c:when><c:otherwise></c:otherwise></c:choose>">
                            ${quoraURLMessage}
                        </div>
                    </div>

                    <div class="col-md-6">
                        <label for="redditURL" class="form-label"><i class="fab fa-reddit-alien me-1"></i>Reddit Topic URL</label>
                        <input type="url" class="form-control <c:choose><c:when test="${redditURLError == true}">is-invalid</c:when><c:when test="${redditURLError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="redditURL" name="redditURL" value="${language.redditUrl}" placeholder="https://www.reddit.com/r/language">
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
                        <input type="number" class="form-control <c:choose><c:when test="${createdYearError == true}">is-invalid</c:when><c:when test="${createdYearError == false}">is-valid</c:when><c:otherwise></c:otherwise></c:choose>" id="createdYear" name="createdYear" value="${language.createdYear}" placeholder="e.g., 1995" min="1900" max="2099">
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
            <input type="hidden" name="language_id" value="${language_id}">
            <div class="row">
                <div class="col-6 text-start">
                    <button class="btn btn-danger btn-lg" type="button" data-bs-toggle="modal" data-bs-target="#deleteConfirmModal">
                        <i class="fas fa-trash-alt me-2"></i>Delete Language
                    </button>
                </div>
                <div class="col-6 text-end">
                    <button class="btn btn-success btn-lg" type="submit" name="action" value="update">
                        <i class="fas fa-save me-2"></i>Save Changes
                    </button>
                </div>
            </div>
    </form>

    <%-- Delete Confirmation Modal --%>
    <div class="modal fade" id="deleteConfirmModal" tabindex="-1" aria-labelledby="deleteModalLabel" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="deleteModalLabel">Confirm Deletion</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <form method="POST"
                      action="${appURL}/delete-programming-language"> <%-- Or a dedicated /delete-programming-language servlet --%>
                    <div class="modal-body">
                        <input type="hidden" name="language_id" value="${language.languageId}">
                        <input type="hidden" name="action"
                               value="delete"> <%-- To differentiate actions in the servlet --%>
                        <p>To confirm deletion, please type the display name of the programming language:
                            <strong><c:out value="${language.languageName}"/></strong>
                        </p>
                        <div class="mb-3">
                            <label for="confirmLangName" class="form-label">Programming Language Name:</label>
                            <input type="text" class="form-control" id="confirmLangName" name="confirmLangName"
                                   required>
                            <div class="invalid-feedback" id="confirmNameError" style="display: none;">
                                The entered name does not match.
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-danger" id="confirmDeleteButton" disabled>Delete</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

</div>
<script>
    // JavaScript for Icon Preview
    const iconUrlInput = document.getElementById('new_icon');
    const previewIconButton = document.getElementById('previewIconButton');
    const iconPreviewImg = document.getElementById('iconPreview');

    function updateIconPreview() {
        const url = iconUrlInput.value;
        if (url) {
            iconPreviewImg.src = url;
            iconPreviewImg.style.display = 'block';
            iconPreviewImg.onerror = function () {
                iconPreviewImg.style.display = 'none';
                console.warn("Icon URL could not be loaded: " + url);
            };
        } else {
            iconPreviewImg.style.display = 'none';
            iconPreviewImg.src = "#";
        }
    }

    if (iconUrlInput && previewIconButton && iconPreviewImg) {
        previewIconButton.addEventListener('click', updateIconPreview);
        iconUrlInput.addEventListener('input', updateIconPreview);
        if (iconUrlInput.value) { // Initial preview
            updateIconPreview();
        }
    }

    // Delete confirmation modal script
    const confirmLangNameInput = document.getElementById('confirmLangName');
    const confirmDeleteButton = document.getElementById('confirmDeleteButton');
    const expectedLangName = "${language.languageName}"; // Get the name from JSTL for comparison
    const confirmNameError = document.getElementById('confirmNameError');


    if (confirmLangNameInput && confirmDeleteButton) {
        confirmLangNameInput.addEventListener('input', function () {
            if (this.value === expectedLangName) {
                confirmDeleteButton.disabled = false;
                confirmNameError.style.display = 'none';
                this.classList.remove('is-invalid');
            } else {
                confirmDeleteButton.disabled = true;
                if (this.value.length > 0) { // Only show error if user typed something
                    confirmNameError.style.display = 'block';
                    this.classList.add('is-invalid');
                } else {
                    confirmNameError.style.display = 'none';
                    this.classList.remove('is-invalid');
                }
            }
        });
    }
</script>
