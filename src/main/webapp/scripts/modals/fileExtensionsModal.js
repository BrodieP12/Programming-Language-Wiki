let fileExtensionList = [];

function addFileExtension() {
    const input = document.getElementById("fileExtensionInput");
    const ext = input.value.trim();

    if (!ext) return;
    if (!ext.startsWith(".")) {
        alert("File extension must start with a dot (e.g. .java)");
        return;
    }
    if (fileExtensionList.some(e => e.fileExtension.toLowerCase() === ext.toLowerCase())) {
        alert("Duplicate extension.");
        return;
    }

    fileExtensionList.push({ id: 0, fileExtension: ext });
    input.value = "";
    renderFileExtensionPreview();
    localStorage.setItem("fileExtensions", JSON.stringify(fileExtensionList));
}

function renderFileExtensionPreview() {
    const list = document.getElementById("fileExtensionPreviewList");
    list.innerHTML = "";

    fileExtensionList.forEach((ext, index) => {
        const li = document.createElement("li");
        li.className = "list-group-item d-flex justify-content-between align-items-center";
        li.innerHTML = `
            ${ext.fileExtension}
            <button type="button" class="btn btn-sm btn-outline-danger" onclick="removeFileExtension(${index})">Remove</button>
        `;
        list.appendChild(li);
    });

    document.getElementById("fileExtensionsJson").value = JSON.stringify(fileExtensionList);
}

function removeFileExtension(index) {
    fileExtensionList.splice(index, 1);
    renderFileExtensionPreview();
    localStorage.setItem("fileExtensions", JSON.stringify(fileExtensionList));
}

function saveFileExtensions() {
    document.getElementById("fileExtensionsJson").value = JSON.stringify(fileExtensionList);
    localStorage.setItem("fileExtensions", JSON.stringify(fileExtensionList));
}

function restoreFileExtensions() {
    const stored = localStorage.getItem("fileExtensions");
    if (stored) {
        try {
            const parsed = JSON.parse(stored);
            if (Array.isArray(parsed)) {
                fileExtensionList = parsed;
            }
        } catch (e) {
            console.warn("Invalid localStorage for fileExtensions:", e);
            localStorage.removeItem("fileExtensions");
        }
    }
    renderFileExtensionPreview();
}

window.addEventListener("DOMContentLoaded", restoreFileExtensions);
