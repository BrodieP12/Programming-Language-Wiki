let implementedInList = [];

// Set this from the main page before modal opens:
const currentLanguageId = window.currentLanguageId || 0;

function loadImplementationLanguages() {
    fetch(`${contextPath}/api/lookup?type=programmingLanguage`)
        .then(res => res.json())
        .then(data => {
            const select = document.getElementById("implementedInSelect");
            const allowSelf = document.getElementById("allowSelfImpl").checked;
            select.innerHTML = "";

            data.forEach(lang => {
                // Filter out self unless allowed
                if (!allowSelf && lang.languageId === currentLanguageId) return;

                const option = document.createElement("option");
                option.value = lang.languageId;
                option.textContent = lang.language;

                if (implementedInList.some(e => e.programmingLanguage.id === lang.languageId)) {
                    option.selected = true;
                }

                select.appendChild(option);
            });

            renderImplementedInPreview();
        })
        .catch(err => console.error("Failed to load implementation languages:", err));
}

function addNewImplementedLanguage() {
    const input = document.getElementById("newImplLang");
    const name = input.value.trim();
    if (!name) return;

    if (implementedInList.some(e => e.programmingLanguage.name.toLowerCase() === name.toLowerCase())) {
        alert("Already added.");
        return;
    }

    implementedInList.push({
        id: 0,
        programmingLanguage: {
            id: 0,
            name: name
        }
    });

    input.value = "";
    renderImplementedInPreview();
    localStorage.setItem("implementedIn", JSON.stringify(implementedInList));
}

function saveImplementedIn() {
    const select = document.getElementById("implementedInSelect");

    [...select.selectedOptions].forEach(opt => {
        const id = parseInt(opt.value);
        const name = opt.textContent;

        if (!implementedInList.some(e => e.programmingLanguage.id === id)) {
            implementedInList.push({
                id: 0,
                programmingLanguage: {
                    id: id,
                    name: name
                }
            });
        }
    });

    document.getElementById("implementedInJson").value = JSON.stringify(implementedInList);
    localStorage.setItem("implementedIn", JSON.stringify(implementedInList));
    renderImplementedInPreview();
}

function renderImplementedInPreview() {
    const list = document.getElementById("implementedInPreviewList");
    list.innerHTML = "";

    implementedInList.forEach((impl, index) => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            ${impl.programmingLanguage.name}
            <button type="button" class="btn btn-sm btn-outline-danger" onclick="removeImplementedIn(${index})">Remove</button>
        `;
        list.appendChild(li);
    });

    document.getElementById("implementedInJson").value = JSON.stringify(implementedInList);
}

function removeImplementedIn(index) {
    implementedInList.splice(index, 1);
    renderImplementedInPreview();
    localStorage.setItem("implementedIn", JSON.stringify(implementedInList));
}

function restoreImplementedIn() {
    const stored = localStorage.getItem("implementedIn");
    if (stored) {
        try {
            const parsed = JSON.parse(stored);
            if (Array.isArray(parsed)) {
                implementedInList = parsed;
            }
        } catch (e) {
            console.warn("Invalid implementedIn storage:", e);
            localStorage.removeItem("implementedIn");
        }
    }
    renderImplementedInPreview();
}

window.addEventListener("DOMContentLoaded", () => {
    restoreImplementedIn();
    loadImplementationLanguages();
});