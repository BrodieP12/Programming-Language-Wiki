let paradigms = [];

function openParadigmsModal() {
    const modal = document.getElementById("paradigmsModal");
    loadParadigmOptions();
    restoreParadigms();
    new bootstrap.Modal(modal).show();
}

function loadParadigmOptions() {
    fetch(`${contextPath}/api/lookup?type=paradigm`)
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById("paradigmSelect");
            select.innerHTML = "";

            data.forEach(item => {
                const option = document.createElement("option");
                option.value = item.paradigm;
                option.textContent = item.paradigm;
                option.dataset.description = item.description || "";
                select.appendChild(option);
            });

            select.addEventListener("change", () => {
                const selectedOption = select.options[select.selectedIndex];
                document.getElementById("paradigmDescriptionInput").value = selectedOption.dataset.description || "";
            });
        });
}

function addParadigmFromSelect() {
    const select = document.getElementById("paradigmSelect");
    const value = select.value;
    const desc = select.options[select.selectedIndex].dataset.description || "";

    if (value && !paradigms.some(p => p.paradigm === value)) {
        paradigms.push({ paradigm: value, description: desc });
        updateParadigmsPreview();
    }
}

function addParadigmFromInput() {
    const paradigmInput = document.getElementById("paradigmInput");
    const descriptionInput = document.getElementById("paradigmDescriptionInput");
    const paradigmValue = paradigmInput.value.trim();
    const descriptionValue = descriptionInput.value.trim();

    if (paradigmValue && !paradigms.some(p => p.paradigm === paradigmValue)) {
        paradigms.push({ paradigm: paradigmValue, description: descriptionValue });
        updateParadigmsPreview();
        paradigmInput.value = "";
        descriptionInput.value = "";
    }
}

function removeParadigm(name) {
    paradigms = paradigms.filter(p => p.paradigm !== name);
    updateParadigmsPreview();
}

function updateParadigmsPreview() {
    const modalList = document.getElementById("paradigmPreviewList");
    if (!modalList) return;

    modalList.innerHTML = "";

    paradigms.forEach(p => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-start";
        li.innerHTML = `
            <div>
                <strong>${p.paradigm}</strong><br />
                <small class="text-muted">${p.description || "No description provided"}</small>
            </div>
            <button class="btn btn-sm btn-danger" onclick="removeParadigm('${p.paradigm}')">
                <i class="bi bi-x-circle"></i>
            </button>
        `;
        modalList.appendChild(li);
    });

    document.getElementById("paradigmsJson").value = JSON.stringify(paradigms);

    const mainPreview = document.getElementById("paradigmsPreview");
    if (!mainPreview) return;

    mainPreview.innerHTML = "";

    if (paradigms.length === 0) {
        mainPreview.innerHTML = `<li class="list-group-item text-muted">Nothing added yet.</li>`;
    } else {
        paradigms.forEach(p => {
            const li = document.createElement("li");
            li.className = "list-group-item";
            li.innerHTML = `
                <strong>${p.paradigm}</strong><br/>
                <small class="text-muted">${p.description || "No description provided"}</small>
            `;
            mainPreview.appendChild(li);
        });
    }
}

function restoreParadigms() {
    try {
        const hidden = document.getElementById("paradigmsJson");
        paradigms = JSON.parse(hidden.value) || [];
    } catch {
        paradigms = [];
    }
    updateParadigmsPreview();
}
