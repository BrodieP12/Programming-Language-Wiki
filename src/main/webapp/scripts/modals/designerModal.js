let designerList = []; // final selected list

function loadDesignersFromServer() {
    console.log("Fetching designers from API...");
    fetch(
        `${contextPath}/api/lookup?type=designer`)
        .then(res => {
            return res.json();
        })
        .then(data => {

            const select = document.getElementById("designerSelect");
            select.innerHTML = "";

            data.forEach(d => {
                const option = document.createElement("option");
                option.value = d.id;
                option.textContent = d.name;

                // Check if this designer was already selected in localStorage
                if (designerList.some(stored => stored.id === d.id)) {
                    option.selected = true;
                }

                select.appendChild(option);
            })
                .catch(error => {
                    console.error("Fetch error:", error)
                })
            console.log("Fetched designers from DB:", data);
            renderDesignerPreview(); // always render preview after fetch
        });
}

function addNewDesigner() {
    const input = document.getElementById("newDesigner");
    const name = input.value.trim();
    if (name && !designerList.some(d => d.name === name)) {
        designerList.push({ id: 0, name });
        input.value = "";
        renderDesignerPreview();
    }
}

function saveDesigners() {
    // Add selected designers from the multi-select dropdown
    const select = document.getElementById("designerSelect");
    [...select.selectedOptions].forEach(opt => {
        const exists = designerList.some(d => d.id === parseInt(opt.value));
        if (!exists) {
            designerList.push({ id: parseInt(opt.value), name: opt.textContent });
        }
    });

    document.getElementById("designersJson").value = JSON.stringify(designerList);
    localStorage.setItem("designers", JSON.stringify(designerList));
    renderDesignerPreview();
}

function renderDesignerPreview() {
    const list = document.getElementById("designerPreviewList");
    list.innerHTML = "";
    designerList.forEach((designer, index) => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            ${designer.name}
            <button type="button" class="btn btn-sm btn-outline-danger" onclick="removeDesigner(${index})">Remove</button>
        `;
        list.appendChild(li);
    });
    document.getElementById("designersJson").value = JSON.stringify(designerList);
}

function removeDesigner(index) {
    designerList.splice(index, 1);
    renderDesignerPreview();
    localStorage.setItem("designers", JSON.stringify(designerList));
}

function restoreDesignersFromLocalStorage() {
    const stored = localStorage.getItem("designers");
    if (stored) {
        try {
            const parsed = JSON.parse(stored);
            if (Array.isArray(parsed)) {
                designerList = parsed;
            }
        } catch (e) {
            console.warn("Failed to parse designer storage:", e);
        }
    }
}

window.addEventListener("DOMContentLoaded", () => {
    restoreDesignersFromLocalStorage();
    loadDesignersFromServer();
    console.log("Restored designers:", designerList);
});
