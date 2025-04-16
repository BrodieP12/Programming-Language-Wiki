let developerList = [];

function loadDevelopersFromServer() {
    fetch(`${contextPath}/api/lookup?type=developer`)
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById("developerSelect");
            select.innerHTML = "";

            data.forEach(d => {
                const option = document.createElement("option");
                option.value = d.id;
                option.textContent = d.name;

                if (developerList.some(stored => stored.id === d.id)) {
                    option.selected = true;
                }

                select.appendChild(option);
            });

            renderDeveloperPreview();
        })
        .catch(err => console.error("Fetch error:", error));
}

function addNewDeveloper() {
    const input = document.getElementById("newDeveloper");
    const name = input.value.trim();
    if (name && !developerList.some(d => d.name === name)) {
        developerList.push({ id: 0, name });
        input.value = "";
        renderDeveloperPreview();
        localStorage.setItem("developers", JSON.stringify(developerList));
    }
}

function saveDevelopers() {
    const select = document.getElementById("developerSelect");
    [...select.selectedOptions].forEach(opt => {
        const exists = developerList.some(d => d.id === parseInt(opt.value));
        if (!exists) {
            developerList.push({ id: parseInt(opt.value), name: opt.textContent });
        }
    });

    document.getElementById("developersJson").value = JSON.stringify(developerList);
    localStorage.setItem("developers", JSON.stringify(developerList));
    renderDeveloperPreview();
}

function renderDeveloperPreview() {
    const list = document.getElementById("developerPreviewList");
    list.innerHTML = "";
    developerList.forEach((developer, index) => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            ${developer.name}
            <button type="button" class="btn btn-sm btn-outline-danger" onclick="removeDeveloper(${index})">Remove</button>
        `;
        list.appendChild(li);
    });
    document.getElementById("developersJson").value = JSON.stringify(developerList);
}

function removeDeveloper(index) {
    developerList.splice(index, 1);
    renderDeveloperPreview();
    localStorage.setItem("developers", JSON.stringify(developerList));
}

function restoreDevelopersFromLocalStorage() {
    const stored = localStorage.getItem("developers");
    if (stored) {
        try {
            const parsed = JSON.parse(stored);
            if (Array.isArray(parsed)) {
                developerList = parsed;
            }
        } catch (e) {
            console.warn("Invalid localStorage data for developers:", e);
            localStorage.removeItem("developers");
        }
    }
}

window.addEventListener("DOMContentLoaded", () => {
    restoreDevelopersFromLocalStorage();
    loadDevelopersFromServer();
});
