let bestUsedForList = [];

function addBestUsedForField() {
    const index = bestUsedForList.length;
    const container = document.getElementById("bestUsedForFields");

    const div = document.createElement("div");
    div.classList.add("mb-3");
    div.innerHTML = `
        <div class="row g-2 align-items-center">
            <div class="col-md-5">
                <input type="text" class="form-control" id="projectType-${index}" placeholder="Project Type">
            </div>
            <div class="col-md-6">
                <input type="text" class="form-control" id="reason-${index}" placeholder="Reason">
            </div>
            <div class="col-md-1">
                <button type="button" class="btn btn-outline-danger" onclick="removeBestUsedForField(this)">✖</button>
            </div>
        </div>
    `;
    container.appendChild(div);
    bestUsedForList.push("");
}

function removeBestUsedForField(button) {
    button.closest(".row").remove();
}

function saveBestUsedFor() {
    bestUsedForList = [];
    const projectTypes = document.querySelectorAll('[id^="projectType-"]');
    const reasons = document.querySelectorAll('[id^="reason-"]');
    const preview = document.getElementById("bestUsedForPreviewList");
    preview.innerHTML = "";

    for (let i = 0; i < projectTypes.length; i++) {
        const typeVal = projectTypes[i].value.trim();
        const reasonVal = reasons[i].value.trim();

        if (typeVal && reasonVal) {
            bestUsedForList.push({ id: 0, projectType: typeVal, reason: reasonVal });
        }
    }

    document.getElementById("bestUsedForJson").value = JSON.stringify(bestUsedForList);
    renderBestUsedForPreview();
    localStorage.setItem("bestUsedFor", JSON.stringify(bestUsedForList));
}

function renderBestUsedForPreview() {
    const preview = document.getElementById("bestUsedForPreviewList");
    preview.innerHTML = "";

    bestUsedForList.forEach((item, index) => {
        const li = document.createElement("li");
        li.className = "list-group-item";
        li.innerHTML = `
            <div id="view-mode-${index}" class="d-flex justify-content-between align-items-start">
                <div class="me-auto">
                    <strong>${item.projectType}</strong><br>
                    <small class="text-muted">${item.reason}</small>
                </div>
                <div>
                    <button type="button" class="btn btn-sm btn-outline-primary me-1" onclick="enterEditBestUsedFor(${index})">Edit</button>
                    <button type="button" class="btn btn-sm btn-outline-danger" onclick="deleteBestUsedFor(${index})">Remove</button>
                </div>
            </div>
            <div id="edit-mode-${index}" class="d-none">
                <div class="row g-2 mb-2">
                    <div class="col-md-5">
                        <input type="text" class="form-control" id="editProjectType-${index}" value="${item.projectType}">
                    </div>
                    <div class="col-md-6">
                        <input type="text" class="form-control" id="editReason-${index}" value="${item.reason}">
                    </div>
                    <div class="col-md-1 d-flex">
                        <button type="button" class="btn btn-success me-1" onclick="saveEditBestUsedFor(${index})">✔</button>
                        <button type="button" class="btn btn-secondary" onclick="cancelEditBestUsedFor(${index})">✖</button>
                    </div>
                </div>
            </div>
        `;
        preview.appendChild(li);
    });

    document.getElementById("bestUsedForJson").value = JSON.stringify(bestUsedForList);
    localStorage.setItem("bestUsedFor", JSON.stringify(bestUsedForList));
}

function enterEditBestUsedFor(index) {
    document.getElementById(`view-mode-${index}`).classList.add("d-none");
    document.getElementById(`edit-mode-${index}`).classList.remove("d-none");
}

function cancelEditBestUsedFor(index) {
    document.getElementById(`edit-mode-${index}`).classList.add("d-none");
    document.getElementById(`view-mode-${index}`).classList.remove("d-none");
}

function saveEditBestUsedFor(index) {
    const type = document.getElementById(`editProjectType-${index}`).value.trim();
    const reason = document.getElementById(`editReason-${index}`).value.trim();

    if (type && reason) {
        bestUsedForList[index] = { id: 0, projectType: type, reason: reason };
        renderBestUsedForPreview();
    }
}

function deleteBestUsedFor(index) {
    bestUsedForList.splice(index, 1);
    renderBestUsedForPreview();
}

function restoreBestUsedForData() {
    const stored = localStorage.getItem("bestUsedFor");
    if (stored) {
        bestUsedForList = JSON.parse(stored);
        renderBestUsedForPreview();
    }
}
window.addEventListener("DOMContentLoaded", restoreBestUsedForData);
