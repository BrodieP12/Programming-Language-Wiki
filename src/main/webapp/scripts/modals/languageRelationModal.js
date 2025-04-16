// languageRelationModal.js
let relationList = [];
let currentRelationKey = "";

function openLanguageRelationModal(type) {
    const modal = document.querySelector("#languageRelationModal .modal-body");

    currentRelationKey = type;
    modal.dataset.relationType = type;
    modal.dataset.selectId = "relationSelect";
    modal.dataset.inputId = "relationInput";
    modal.dataset.previewListId = "relationPreviewList";
    modal.dataset.hiddenId = type + "Json";

    // Set modal title
    const title = document.querySelector("#languageRelationModalLabel");
    if (type === "influenced") {
        title.innerHTML = `<i class='bi bi-rocket-takeoff'></i> Influences`;
    } else {
        title.innerHTML = `<i class='bi bi-brain'></i> Influenced By`;
    }

    restoreLanguageRelation(); // Will trigger updateLanguageRelationPreview()
    loadLanguageOptions();

    const modalInstance = new bootstrap.Modal(document.getElementById("languageRelationModal"));
    modalInstance.show();
}

function loadLanguageOptions() {
    fetch(`${contextPath}/api/lookup?type=programmingLanguage`)
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById("relationSelect");
            select.innerHTML = "";
            data.forEach(lang => {
                const option = document.createElement("option");
                option.value = lang.displayName || lang.name;
                option.textContent = lang.displayName || lang.name;
                select.appendChild(option);
            });
        });
}

function addLanguageRelationFromInput() {
    const input = document.getElementById("relationInput");
    const value = input.value.trim();
    if (value && !relationList.includes(value)) {
        relationList.push(value);
        updateLanguageRelationPreview();
        input.value = "";
    }
}

function addLanguageRelationFromSelect() {
    const select = document.getElementById("relationSelect");
    const value = select.value;
    if (value && !relationList.includes(value)) {
        relationList.push(value);
        updateLanguageRelationPreview();
    }
}

function removeLanguageRelation(value) {
    relationList = relationList.filter(v => v !== value);
    updateLanguageRelationPreview();
}

function updateLanguageRelationPreview() {
    const list = document.getElementById("relationPreviewList");
    list.innerHTML = "";

    const badgeClass = currentRelationKey === "influenced" ? "text-bg-primary" : "text-bg-warning";
    const tooltipText = currentRelationKey === "influenced"
        ? "Languages that were influenced by this language"
        : "Languages that influenced this language";

    relationList.forEach(value => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            <span>
                <span class="badge ${badgeClass} me-2" data-bs-toggle="tooltip" title="${tooltipText}">
                    ${currentRelationKey === "influenced" ? "<i class=\"bi bi-box-arrow-right\"></i>" : "<i class=\"bi bi-box-arrow-in-right\"></i>"}
                </span>
                ${value}
            </span>
            <button class="btn btn-sm btn-danger" onclick="removeLanguageRelation('${value}')">
                <i class="bi bi-x-circle"></i>
            </button>
        `;
        list.appendChild(li);
    });

    document.getElementById(currentRelationKey + "Json").value = JSON.stringify(relationList);

    // 🔽 Outside preview logic STARTS HERE
    const outsidePreviewId = currentRelationKey === "influenced" ? "influencedPreview" : "influencedByPreview";
    const outsideList = document.getElementById(outsidePreviewId);

    if (outsideList) {
        outsideList.innerHTML = "";

        if (relationList.length === 0) {
            outsideList.innerHTML = "<li class='list-group-item text-muted'>Nothing added yet.</li>";
        } else {
            relationList.forEach(value => {
                const li = document.createElement("li");
                li.className = "list-group-item d-flex justify-content-between align-items-center";
                li.innerHTML = `
                    <span>
                        <span class="badge ${badgeClass} me-2" data-bs-toggle="tooltip" title="${tooltipText}">
                            ${currentRelationKey === "influenced" ? "<i class=\"bi bi-box-arrow-right\"></i>" : "<i class=\"bi bi-box-arrow-in-right\"></i>"}
                        </span>
                        ${value}
                    </span>
                `;
                outsideList.appendChild(li);
            });

            new bootstrap.Tooltip(outsideList, { selector: '[data-bs-toggle="tooltip\"]' });
        }
    }
}

function restoreLanguageRelation() {
    const hidden = document.getElementById(currentRelationKey + "Json");
    try {
        relationList = JSON.parse(hidden.value) || [];
    } catch (e) {
        relationList = [];
    }
    updateLanguageRelationPreview();
}
