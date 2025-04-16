let proCons = [];

function openProConsModal() {
    restoreProCons();
    new bootstrap.Modal(document.getElementById("proConsModal")).show();
}

function addProCon() {
    const reasonInput = document.getElementById("proConReason");
    const typeSelect = document.getElementById("proConType");

    const reason = reasonInput.value.trim();
    const pro = typeSelect.value === "true";

    if (!reason) return;

    proCons.push({ pro: pro, reason: reason });
    updateProConsPreview();

    reasonInput.value = "";
    typeSelect.value = "true";
}

function removeProCon(index) {
    proCons.splice(index, 1);
    updateProConsPreview();
}

function updateProConsPreview() {
    const tableBody = document.getElementById("proConPreviewTable");
    const mainPreview = document.getElementById("proConsPreview");
    const hiddenInput = document.getElementById("proConsJson");

    if (!tableBody || !hiddenInput) return;

    tableBody.innerHTML = "";

    const pros = proCons.filter(p => p.pro);
    const cons = proCons.filter(p => !p.pro);
    const maxLength = Math.max(pros.length, cons.length);

    for (let i = 0; i < maxLength; i++) {
        const row = document.createElement("tr");

        const proCell = document.createElement("td");
        proCell.innerHTML = pros[i]
            ? `<div class="d-flex justify-content-between align-items-center">
                <span>${pros[i].reason}</span>
                <button class="btn btn-sm btn-danger" onclick="removeProCon(${proCons.indexOf(pros[i])})">
                    <i class="bi bi-x-circle"></i>
                </button>
              </div>`
            : "";

        const conCell = document.createElement("td");
        conCell.innerHTML = cons[i]
            ? `<div class="d-flex justify-content-between align-items-center">
                <span>${cons[i].reason}</span>
                <button class="btn btn-sm btn-danger" onclick="removeProCon(${proCons.indexOf(cons[i])})">
                    <i class="bi bi-x-circle"></i>
                </button>
              </div>`
            : "";

        row.appendChild(proCell);
        row.appendChild(conCell);
        tableBody.appendChild(row);
    }

    hiddenInput.value = JSON.stringify(proCons);

    // Main form preview
    if (mainPreview) {
        mainPreview.innerHTML = "";

        if (proCons.length === 0) {
            mainPreview.innerHTML = "<tr><td colspan='2' class='text-muted text-center'>Nothing added yet.</td></tr>";
        } else {
            const proRows = proCons.filter(p => p.pro).map(p => `<li>${p.reason}</li>`).join("");
            const conRows = proCons.filter(p => !p.pro).map(p => `<li>${p.reason}</li>`).join("");

            mainPreview.innerHTML = `
                <tr>
                    <td><ul class="mb-0">${proRows}</ul></td>
                    <td><ul class="mb-0">${conRows}</ul></td>
                </tr>
            `;
        }
    }
}

function restoreProCons() {
    try {
        const hidden = document.getElementById("proConsJson");
        proCons = JSON.parse(hidden.value) || [];
    } catch {
        proCons = [];
    }
    updateProConsPreview();
}
