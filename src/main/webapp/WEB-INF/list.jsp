<style>
    #description {
        width: 100%; /* Changed from 300px */
        display: -webkit-box;
        -webkit-box-orient: vertical;
        -webkit-line-clamp: 3;
        overflow: hidden;
    }

    .favorite-star {
        transition: all 0.3s ease-in-out;
        transform: scale(1);
        position: absolute;
        top: 10px;
        right: 15px;
        font-size: 1.5rem;
        color: #ccc;
        cursor: pointer;
        z-index: 10;
        text-shadow: 0 0 2px rgba(0, 0, 0, 0.3);
    }

    .favorite-star.favorited {
        color: gold;
        transform: scale(1.2);
    }

    .card-wrapper {
        position: relative;
    }

    /* Ensure all cards have the same height */
    .card {
        height: 100%;
    }
</style>
<main>
    <div class="container py-4">
        <%-- 12 means full-width, 6 means half-width, 4 means one-third width, 3 means one-forth width   --%>
        <div class="row">
            <div class="col-lg-9">
                <a href="add-programming-language" class="btn btn-primary" role="button">Add New Programming Language</a>
                <div class="col d-flex justify-content-between align-items-center">
                    <p class="lead">Showing Programming Languages ${firstLanguageShown}-${lastLanguageShown}
                        of ${totalLanguages}</p>
                    <%@include file="/WEB-INF/pagination.jspf" %>
                </div>
                <div class="row g-4">
                    <c:forEach items="${programmingLanguages}" var="language">
                        <div class="col-sm-12 col-md-6 col-lg-4">
                            <div class="card-wrapper">
                                <div class="card shadow-sm">
                                    <div class="card-header py-2 position-relative">
                                        <h4 class="my-0 text-center">${language.displayName}</h4>

                                        <c:if test="${not empty sessionScope.activeUser}">
                                            <form class="favorite-form" method="POST"
                                                  action="${appURL}/api/add-favorite-programming-language">
                                                <input type="hidden" name="user_id" value="${userid}"/>
                                                <input type="hidden" name="prog_lang_id" value="${language.languageId}">
                                                <button type="button" onclick="submitFavorite(this)"
                                                        class="btn p-0 border-0 bg-transparent position-absolute"
                                                        style="top: 10px; right: 15px; z-index: 5;">
                                                    <i class="fas fa-star favorite-star ${favoritedProgrammingLanguageId == language.languageId ? 'favorited' : ''}"
                                                       data-is-favorited="${favoritedProgrammingLanguage.hasLanguage(language.languageId)}"></i>
                                                </button>
                                            </form>
                                        </c:if>
                                    </div>
                                    <div class="card-body">
                                        <p class="card-text" id="description">${language.description}</p>
                                        <div class="d-flex justify-content-between align-items-center">
                                            <small class="fw-bold">
                                                <c:if test="${language.createdYear > 0}">
                                                    ${language.createdYear}
                                                </c:if>
                                            </small>
                                            <div>
                                                    <%-- Pencil Icon for Editing --%>
                                                        <c:if test="${not empty sessionScope.activeUser && sessionScope.activeUser.privileges eq 'admin'}">
                                                    <a href="${appURL}/edit-programming-language?language_id=${language.languageId}"
                                                       class="btn btn-sm btn-outline-primary me-2" title="Edit">
                                                        <i class="fas fa-pencil-alt"></i>
                                                    </a>
                                                        </c:if>
                                                <a href="${appURL}/language-details?language_id=${language.languageId}"
                                                   class="btn btn-sm btn-secondary">Details</a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </div>
            <%@include file="list-sidebar.jsp" %>
</main>
<script>
    function submitFavorite(button) {
        const form = button.closest('form');
        const starIcon = button.querySelector('i');
        const isFavorited = starIcon.classList.contains('favorited');
        const progLangId = form.querySelector('input[name="prog_lang_id"]').value;
        const formData = new URLSearchParams();
        formData.append('prog_lang_id', progLangId);
        formData.append('action', isFavorited ? 'remove' : 'add');

        fetch(form.action, {
            method: form.method,
            body: formData
        })
            .then(result => {
                // Toggle the star appearance
                starIcon.classList.toggle('favorited');
                console.log("✅ Server response:", result);
            })
            .catch(err => {
                console.error("Fetch failed:", err);
            });
    }
</script>