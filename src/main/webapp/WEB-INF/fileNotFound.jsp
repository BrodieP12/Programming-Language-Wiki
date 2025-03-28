<!-- Folder structure code from: https://iamkate.com/code/tree-views/ -->
<style type="text/css" media="screen">
    #editor {
        position: relative;
        height: 300px;
        left: 0;
        right: 0;
    }

    :root {
        --leaf-icon: url('${appURL}/icons/code-solid.svg');
    }

    .project-root {
        --spacing: 1.5rem;
        --radius: 10px;
    }

    .project-root li {
        display: block;
        position: relative;
        padding-left: calc(2 * var(--spacing) - var(--radius) - 2px);
    }

    .project-root ul {
        margin-left: calc(var(--radius) - var(--spacing));
        padding-left: 0;
    }

    .project-root ul li {
        border-left: 2px solid #ddd;
    }

    .project-root ul li:last-child {
        border-color: transparent;
    }

    .project-root ul li::before {
        content: '';
        display: block;
        position: absolute;
        top: calc(var(--spacing) / -2);
        left: -2px;
        width: calc(var(--spacing) + 2px);
        height: calc(var(--spacing) + 1px);
        border: solid #ddd;
        border-width: 0 0 2px 2px;
    }

    /* Make sure the summary element is positioned relatively */
    .project-root summary {
        display: block;
        cursor: pointer;
    }

    /* Remove default disclosure marker */
    .project-root summary::marker,
    .project-root summary::-webkit-details-marker {
        display: none;
    }

    .project-root summary:focus {
        outline: none;
    }

    .project-root summary:focus-visible {
        outline: 1px dotted #000;
    }

    /* Pseudo-elements for branch icons */
    .project-root li::after,
    .project-root summary::before {
        content: '';
        display: block;
        position: absolute;
        top: calc(var(--spacing) / 2 - var(--radius));
        left: calc(var(--spacing) - var(--radius) - 1px);
        width: calc(2 * var(--radius));
        height: calc(2 * var(--radius));
    }

    /* Default closed folder icon */
    .project-root summary::before {
        z-index: 1;
        background-image: url('${appURL}/icons/folder-solid.svg');
        background-size: contain;
        background-repeat: no-repeat;
        background-position: center;
    }

    /* Open folder icon when the details element is open */
    .project-root details[open] > summary::before {
        background-image: url('${appURL}/icons/folder-open-solid.svg');
        background-size: contain;
        background-repeat: no-repeat;
        background-position: center;
    }

    .file-icon {
        display: inline-block;
        width: 20px;
        height: 16px;
        background-image: var(--leaf-icon);
        background-size: 16px 16px; /* Icon dimensions */
        background-repeat: no-repeat;
    }



</style>
<main>
    <div class="container pt-5">
        <div class="row">
            <!-- TODO Add dynamic generation from a client side json file -->
            <ul class="project-root">
                <li class="folder-root">
                    <details open>
                        <summary>Documents</summary>
                        <ul>
                            <li class="folder-sub">
                                <details>
                                    <summary>Project A</summary>
                                    <ul>
                                        <li class="folder-leaf"><span class="file-icon"></span>file1.doc</li>
                                        <li class="folder-lead"><span class="file-icon"></span>file2.doc</li>
                                    </ul>
                                </details>
                            </li>
                            <li class="folder-sub">
                                <details>
                                    <summary>Project B</summary>
                                    <ul>
                                        <li class="folder-leaf"><span class="file-icon"></span>report.xlsx</li>
                                    </ul>
                                </details>
                            </li>
                        </ul>
                    </details>
                </li>
                <li class="folder-root">
                    <details open>
                        <summary>Images</summary>
                        <ul>
                            <li class="folder-leaf">logo.png</li>
                        </ul>
                    </details>
                </li>
            </ul>
            <div class="col-12 text-center">
                <h1>404</h1>
                <h2>Page Not Found</h2>
                <h3>Program while you wait</h3>
                <nav class="navbar navbar-light bg-light">
                    <form class="form-inline">
                        <button class="btn btn-outline-success add-file" type="button">Add</button>
                        <button class="btn btn-outline-secondary" type="button">Rename</button>
                    </form>
                </nav>


                <pre id="editor">
                    function foo(items){
                        var x = "All this is syntax highlighted";
                        return x;
                    }
                </pre>
                <button class="executeBtn" id="executeBtn" type="button">Run</button>
                <p class="offlineWarning">Unfortunately, due to restrictions, you cannot run code when you're offline</p>
                <script src="${appURL}/ace-src/ace-builds-master/src/ace.js" type="text/javascript" charset="utf-8"></script>
                <script type="module">
                    import { monitorConnectionStatus } from "${appURL}/scripts/connectionChecker.js";

                    var runBtn = document.querySelector('.executeBtn');
                    var offlineWarning = document.querySelector('.offlineWarning')

                    function updateStatus(isOnline) {
                        if (isOnline === true) {
                            runBtn.style.visibility = 'visible';
                            offlineWarning.style.visibility = 'hidden';
                        } else {
                            runBtn.style.visibility = 'hidden';
                            offlineWarning.style.visibility = 'visible';
                        }
                        console.log(isOnline);
                    }
                    monitorConnectionStatus(updateStatus);
                </script>
                <script>
                    document.getElementById("executeBtn").addEventListener("click", changeIcon);

                    function changeIcon(){
                        document.documentElement.style.setProperty('--leaf-icon', "${appURL}/icons/file-code-solid.svg");
                    }


                    const editor = ace.edit("editor");
                    editor.session.setMode("ace/mode/html");
                    editor.setTheme("ace/theme/monokai");
                    editor.session.setMode("ace/mode/javascript");
                </script>
            </div>
        </div>
    </div>
</main>