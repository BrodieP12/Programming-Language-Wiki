let aliasList = [];

function addAliasField() {
    const index = aliasList.length;
    const container = document.getElementById("aliasFields");

    const div = document.createElement("div");
    div.classList.add("mb-2");
    div.innerHTML = `
        <div class="input-group">
            <input type="text" class="form-control" id="alias-${index}" placeholder="Alias name" required>
            <button class="btn btn-outline-danger" type="button" onclick="removeAliasField(this)">Remove</button>
        </div>
    `;
    container.appendChild(div);
    aliasList.push(""); // Placeholder
}

function removeAliasField(button) {
    button.closest(".input-group").remove();
}

function saveAliases() {
    aliasList = [];
    const inputs = document.querySelectorAll("#aliasFields input");
    inputs.forEach(input => {
        const value = input.value.trim();
        if (value) {
            aliasList.push({ alias_id: 0, language_id: 0, alias: value });
        }
    });

    document.getElementById("languageAliasesJson").value = JSON.stringify(aliasList);
    renderAliasPreview();
}

function renderAliasPreview() {
    const list = document.getElementById("aliasPreviewList");
    list.innerHTML = "";

    aliasList.forEach((item, index) => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";

        const content = document.createElement("div");
        content.className = "d-flex align-items-center";
        content.innerHTML = `
            <span id="alias-text-${index}">${item.alias}</span>
            <input type="text" class="form-control form-control-sm d-none ms-2" id="alias-edit-${index}" value="${item.alias}" style="width: 200px;">
        `;

        const controls = document.createElement("div");
        controls.innerHTML = `
            <button class="btn btn-sm btn-outline-primary me-1" onclick="toggleEditAlias(${index})" id="edit-btn-${index}">Edit</button>
            <button class="btn btn-sm btn-success d-none me-1" onclick="saveAliasEdit(${index})" id="save-btn-${index}">Save</button>
            <button class="btn btn-sm btn-outline-danger" onclick="deleteAlias(${index})">Remove</button>
        `;

        li.appendChild(content);
        li.appendChild(controls);
        list.appendChild(li);
    });

    // Update the hidden field
    document.getElementById("languageAliasesJson").value = JSON.stringify(aliasList);
}

function toggleEditAlias(index) {
    document.getElementById(`alias-text-${index}`).classList.add("d-none");
    document.getElementById(`alias-edit-${index}`).classList.remove("d-none");

    document.getElementById(`edit-btn-${index}`).classList.add("d-none");
    document.getElementById(`save-btn-${index}`).classList.remove("d-none");
}

function saveAliasEdit(index) {
    const input = document.getElementById(`alias-edit-${index}`);
    const newValue = input.value.trim();
    if (newValue) {
        aliasList[index].alias = newValue;
        document.getElementById(`alias-text-${index}`).textContent = newValue;
    }

    input.classList.add("d-none");
    document.getElementById(`alias-text-${index}`).classList.remove("d-none");

    document.getElementById(`save-btn-${index}`).classList.add("d-none");
    document.getElementById(`edit-btn-${index}`).classList.remove("d-none");

    document.getElementById("languageAliasesJson").value = JSON.stringify(aliasList);
}

function deleteAlias(index) {
    aliasList.splice(index, 1);
    renderAliasPreview(); // Re-render after removal
}
