let namedAfterList = [];

function openNamedAfterModal() {
    const modal = document.getElementById("namedAfterModal");
    loadNamedAfterOptions();
    restoreNamedAfter();
    new bootstrap.Modal(modal).show();
}

function loadNamedAfterOptions() {
    fetch(`${contextPath}/api/lookup?type=namedAfter`)
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById("namedAfterSelect");
            select.innerHTML = "";
            data.forEach(item => {
                const option = document.createElement("option");
                option.value = item.name;
                option.textContent = item.name;
                select.appendChild(option);
            });
        });
}

function addNamedAfterFromSelect() {
    const select = document.getElementById("namedAfterSelect");
    const value = select.value.trim();
    if (value && !namedAfterList.includes(value)) {
        namedAfterList.push(value);
        updateNamedAfterPreview();
    }
}

function addNamedAfterFromInput() {
    const input = document.getElementById("namedAfterInput");
    const value = input.value.trim();
    if (value && !namedAfterList.includes(value)) {
        namedAfterList.push(value);
        updateNamedAfterPreview();
        input.value = "";
    }
}

function removeNamedAfter(nameToRemove) {
    namedAfterList = namedAfterList.filter(n => n !== nameToRemove);
    updateNamedAfterPreview();
}

function updateNamedAfterPreview() {
    const preview = document.getElementById("namedAfterPreviewList");
    if (!preview) return;

    preview.innerHTML = "";

    namedAfterList.forEach(name => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            <span><i class="bi bi-person-fill"></i> ${name}</span>
            <button class="btn btn-sm btn-danger" onclick="removeNamedAfter('${name}')">
                <i class="bi bi-x-circle"></i>
            </button>
        `;
        preview.appendChild(li);
    });

    // Store to hidden JSON field
    document.getElementById("namedAfterJson").value = JSON.stringify(namedAfterList);

    // Main form live preview
    const outside = document.getElementById("namedAfterPreview");
    if (outside) {
        outside.innerHTML = "";
        if (namedAfterList.length === 0) {
            outside.innerHTML = `<li class="list-group-item text-muted">Nothing added yet.</li>`;
        } else {
            namedAfterList.forEach(name => {
                const li = document.createElement("li");
                li.className = "list-group-item";
                li.innerHTML = `<i class="bi bi-person-fill"></i> ${name}`;
                outside.appendChild(li);
            });
        }
    }
}

function restoreNamedAfter() {
    try {
        const hidden = document.getElementById("namedAfterJson");
        namedAfterList = JSON.parse(hidden.value) || [];
    } catch {
        namedAfterList = [];
    }
    updateNamedAfterPreview();
}