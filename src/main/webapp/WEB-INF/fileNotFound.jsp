<style type="text/css" media="screen">
    #editor {
        position: relative;
        height: 300px;
        left: 0;
        right: 0;
    }
</style>
<main>
    <div class="container pt-5">
        <div class="row">
            <div class="col-12 text-center">
                <h1>404</h1>
                <h2>Page Not Found</h2>
                <h3>Program while you wait</h3>
                <sub>Unfortunately, due to restrictions, you cannot run code when</sub>

                <pre id="editor">function foo(items){
                var x = "All this is syntax highlighted";
                return x;
                }</pre>
                <script src="${appURL}/ace-src/ace-builds-master/src/ace.js" type="text/javascript" charset="utf-8"></script>
                <script>
                    console.log('Initially ' + (window.navigator.onLine ? 'on' : 'off') + 'line');

                    window.addEventListener('online', () => console.log('Became online'));
                    window.addEventListener('offline', () => console.log('Became offline'));

                    document.getElementById('statusCheck').addEventListener('click', () => console.log('window.navigator.onLine is' + window.navigator.onLine));

                    var editor = ace.edit("editor");
                    editor.setTheme("ace/theme/monokai");
                    editor.session.setMode("ace/mode/javascript")
                </script>
            </div>
        </div>
    </div>
</main>