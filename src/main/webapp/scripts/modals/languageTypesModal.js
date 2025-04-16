let languageTypes = [];

function openLanguageTypesModal() {
    const modal = document.querySelector("#languageTypesModal");
    loadLanguageTypeOptions();
    restoreLanguageTypes();
    new bootstrap.Modal(modal).show();
}

function loadLanguageTypeOptions() {
    fetch(`${contextPath}/api/lookup?type=languageType`)
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById("languageTypeSelect");
            select.innerHTML = "";

            data.forEach(typeObj => {
                const option = document.createElement("option");
                option.value = typeObj.type;
                option.textContent = typeObj.type;
                option.dataset.description = typeObj.description || "";
                select.appendChild(option);
            });

            // Auto-fill description when selected
            select.addEventListener("change", () => {
                const selectedOption = select.options[select.selectedIndex];
                const descInput = document.getElementById("languageTypeDescriptionInput");
                descInput.value = selectedOption.dataset.description || "";
            });
        });
}

function addLanguageTypeFromSelect() {
    const select = document.getElementById("languageTypeSelect");
    const selectedOption = select.options[select.selectedIndex];
    const typeValue = selectedOption.value;
    const descriptionValue = selectedOption.dataset.description || "";

    if (typeValue && !languageTypes.some(t => t.type === typeValue)) {
        languageTypes.push({ type: typeValue, description: descriptionValue });
        updateLanguageTypesPreview();
    }
}

function addLanguageTypeFromInput() {
    const typeInput = document.getElementById("languageTypeInput");
    const descriptionInput = document.getElementById("languageTypeDescriptionInput");
    const typeValue = typeInput.value.trim();
    const descriptionValue = descriptionInput.value.trim();

    if (!typeValue) return;

    if (!languageTypes.some(t => t.type === typeValue)) {
        languageTypes.push({ type: typeValue, description: descriptionValue });
        updateLanguageTypesPreview();
        typeInput.value = "";
        descriptionInput.value = "";
    }
}

function removeLanguageType(typeToRemove) {
    languageTypes = languageTypes.filter(t => t.type !== typeToRemove);
    updateLanguageTypesPreview();
}

function updateLanguageTypesPreview() {
    const modalPreview = document.getElementById("languageTypePreviewList");
    if (!modalPreview) return;

    modalPreview.innerHTML = "";

    languageTypes.forEach(obj => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            <span>
                <span class="badge text-bg-info me-2">Type</span>
                <strong>${obj.type}</strong><br/>
                <small class="text-muted">${obj.description || "No description provided"}</small>
            </span>
            <button class="btn btn-sm btn-danger" onclick="removeLanguageType('${obj.type}')">
                <i class="bi bi-x-circle"></i>
            </button>
        `;
        modalPreview.appendChild(li);
    });

    // Save to hidden JSON field
    document.getElementById("languageTypesJson").value = JSON.stringify(languageTypes);

    // ---- External Preview on Main Form ----
    const outsideList = document.getElementById("languageTypesPreview");
    if (!outsideList) return;

    outsideList.innerHTML = "";

    if (languageTypes.length === 0) {
        outsideList.innerHTML = "<li class='list-group-item text-muted'>Nothing added yet.</li>";
    } else {
        languageTypes.forEach(obj => {
            const li = document.createElement("li");
            li.className = "list-group-item";
            li.innerHTML = `
                <strong>${obj.type}</strong><br/>
                <small class="text-muted">${obj.description || "No description provided"}</small>
            `;
            outsideList.appendChild(li);
        });
    }
}

function restoreLanguageTypes() {
    try {
        const hidden = document.getElementById("languageTypesJson");
        languageTypes = JSON.parse(hidden.value) || [];
    } catch {
        languageTypes = [];
    }
    updateLanguageTypesPreview();
}