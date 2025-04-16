<main>
    <div class="container pt-5">
        <div class="row">
            <div class="col-12 text-center">
                <c:choose>
                    <c:when test="${initParam['debugging'] eq 'true'}">
                        <h2>Debug Mode Active</h2>
                        <div class="alert alert-danger text-start" style="white-space: pre-wrap;">
                                ${errorMsg}
                        </div>
                    </c:when>
                    <c:otherwise>
                        <h2>Oh no!</h2>
                        <p class="mb-4">Something went wrong. We are sorry for the inconvenience.</p>
                        <a href="${appURL}" class="btn btn-primary">Take me to the Homepage</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</main>