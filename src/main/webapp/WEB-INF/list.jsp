<style>
    #description {
        width: 300px;
        display: -webkit-box;
        -webkit-box-orient: vertical;
        -webkit-line-clamp: 3;
        overflow: hidden;
    }

</style>
<main>
    <%-- 12 means full-width, 6 means half-width, 4 means one-third width, 3 means one-forth width   --%>
    <div class="container py-4">
        <div class="row g-4">
            <c:forEach items="${programmingLanguages}" var="language">
                <div class="col-sm-12 col-md-6 col-lg-4">
                    <div class="card shadow-sm">
                        <div class="card-header py-2">
                            <h4 class="my-0 text-center">${language.displayName}</h4>
                            <img class="card-img-top" src="..." alt="Card image cap">
                        </div>
                        <div class="card-body">
                            <p class="card-text" id="description">${language.description}</p>
                            <div class="d-flex justify-content-between align-items-center">
                                <small class="fw-bold">${language.createdYear}</small>
                                <a href="${appURL}/language-details?language_id=${language.languageId}"
                                   class="btn btn-secondary">Details</a>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

</main>
