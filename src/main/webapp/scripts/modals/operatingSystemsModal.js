let operatingSystems = [];

function openOperatingSystemsModal() {
    const modal = document.getElementById("operatingSystemsModal");
    loadOperatingSystemOptions();
    restoreOperatingSystems();
    new bootstrap.Modal(modal).show();
}

function loadOperatingSystemOptions() {
    fetch(`${contextPath}/api/lookup?type=operatingSystem`)
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById("osSelect");
            select.innerHTML = "";
            data.forEach(os => {
                const option = document.createElement("option");
                option.value = os.operatingSystem;
                option.textContent = os.operatingSystem;
                select.appendChild(option);
            });
        });
}

function addOperatingSystemFromSelect() {
    const select = document.getElementById("osSelect");
    const value = select.value.trim();
    if (value && !operatingSystems.includes(value)) {
        operatingSystems.push(value);
        updateOperatingSystemsPreview();
    }
}

function addOperatingSystemFromInput() {
    const input = document.getElementById("osInput");
    const value = input.value.trim();
    if (value && !operatingSystems.includes(value)) {
        operatingSystems.push(value);
        updateOperatingSystemsPreview();
        input.value = "";
    }
}

function removeOperatingSystem(value) {
    operatingSystems = operatingSystems.filter(os => os !== value);
    updateOperatingSystemsPreview();
}

function updateOperatingSystemsPreview() {
    const modalPreview = document.getElementById("osPreviewList");
    if (!modalPreview) return;

    modalPreview.innerHTML = "";

    operatingSystems.forEach(os => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            <span><i class="bi bi-laptop"></i> ${os}</span>
            <button class="btn btn-sm btn-danger" onclick="removeOperatingSystem('${os}')">
                <i class="bi bi-x-circle"></i>
            </button>
        `;
        modalPreview.appendChild(li);
    });

    document.getElementById("operatingSystemsJson").value = JSON.stringify(operatingSystems);

    const mainPreview = document.getElementById("operatingSystemsPreview");
    if (mainPreview) {
        mainPreview.innerHTML = "";
        if (operatingSystems.length === 0) {
            mainPreview.innerHTML = `<li class="list-group-item text-muted">Nothing added yet.</li>`;
        } else {
            operatingSystems.forEach(os => {
                const li = document.createElement("li");
                li.className = "list-group-item";
                li.innerHTML = `<i class="bi bi-laptop"></i> ${os}`;
                mainPreview.appendChild(li);
            });
        }
    }
}

function restoreOperatingSystems() {
    try {
        const hidden = document.getElementById("operatingSystemsJson");
        operatingSystems = JSON.parse(hidden.value) || [];
    } catch {
        operatingSystems = [];
    }
    updateOperatingSystemsPreview();
}
