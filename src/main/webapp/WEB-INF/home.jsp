<style>
  #editor {
    position: relative;
    height: 300px;
    left: 0;
    right: 0;
  }
</style>
<main data-bs-theme="dark">
  <div class="container" >
    <div class="row justify-content-md-center" >
        <pre id="editor" class="typewrite"
             data-type='[
             "${appURL}/files/bash.txt",
             "${appURL}/files/basic.txt",
             "${appURL}/files/c.txt",
             "${appURL}/files/clojure.txt",
             "${appURL}/files/cobol.txt",
             "${appURL}/files/coffeescript.txt",
             "${appURL}/files/cpp.txt",
             "${appURL}/files/crystal.txt",
             "${appURL}/files/csharp.txt",
             "${appURL}/files/d.txt",
             "${appURL}/files/dart.txt",
             "${appURL}/files/elixir.txt",
             "${appURL}/files/erlang.txt",
             "${appURL}/files/forth.txt",
             "${appURL}/files/fortran.txt",
             "${appURL}/files/fsharp.txt",
             "${appURL}/files/go.txt",
             "${appURL}/files/groovy.txt",
             "${appURL}/files/haskell.txt",
             "${appURL}/files/java.txt",
             "${appURL}/files/clojure.txt",
             "${appURL}/files/javascript.txt",
             "${appURL}/files/julia.txt",
             "${appURL}/files/kotlin.txt",
             "${appURL}/files/lisp.txt",
             "${appURL}/files/lua.txt",
             "${appURL}/files/matl.txt",
             "${appURL}/files/nim.txt",
             "${appURL}/files/occaml.txt",
             "${appURL}/files/pascal.txt",
             "${appURL}/files/perl.txt",
             "${appURL}/files/php.txt",
             "${appURL}/files/powershell.txt",
             "${appURL}/files/prolog.txt",
             "${appURL}/files/python.txt",
             "${appURL}/files/raku.txt",
             "${appURL}/files/ruby.txt",
             "${appURL}/files/rust.txt",
             "${appURL}/files/scala.txt",
             "${appURL}/files/swift.txt",
             "${appURL}/files/typescript.txt"
             ]'
             data-period="2000"></pre>
    </div>
    <label class="hidden">${}</label>
    <script src="${appURL}/ace-src/ace-builds-master/src/ace.js"></script>
    <script>
      class FileData {
        constructor(content, mode) {
          this.content = content;
          this.mode = mode;
        }
      }
      class TypeWriter {
        constructor(editorElement, filePaths, period) {
          this.editor = ace.edit(editorElement);
          this.editor.setTheme("ace/theme/monokai");
          this.fileQueue = filePaths;
          this.period = parseInt(period, 10) || 2000;
          this.currentContent = '';
          this.currentIndex = 0;
          this.isDeleting = false;
          this.fileContentData = [];

          // Initialize the typewriter
          this.init();
        }

        async init() {
          try {
            // Load all files first
            this.fileContentData = await this.loadAllFiles();
            // Start the typing effect
            this.tick();
          } catch (e) {
            console.error("Error initializing TypeWriter:", e);
          }
        }

        async loadAllFiles() {
          const files = [];
          for (const path of this.fileQueue) {
            try {
              const fileData = await this.loadFileContent(path);
              files.push(new FileData(fileData.content, fileData.mode));
            } catch (e) {
              console.error(`Error loading file ${path}:`, e);
              files.push(new FileData('', 'ace/mode/text')); // Default empty file
            }
          }
          return files;
        }

        async loadFileContent(path) {
          try {
            const response = await fetch(path);
            const text = await response.text();
            const [firstLine, ...contentLines] = text.split('\n');
            const modeMatch = firstLine.match(/mode:\s*(\w+)/i);

            return {
              content: contentLines.join('\n').trim(),
              mode: modeMatch ? `ace/mode/` + modeMatch[1].toLowerCase() : 'ace/mode/text'
            };
          } catch (e) {
            console.error(`Error processing file ${path}:`, e);
            return { content: '', mode: 'ace/mode/text' };
          }
        }

        tick() {
          // Get current file data
          const currentFile = this.fileContentData[this.currentIndex % this.fileContentData.length];

          // Set editor mode if changed
          if (this.editor.session.getMode() !== currentFile.mode) {
            this.editor.session.setMode(currentFile.mode);
          }

          // Update content
          let delta = Math.floor(Math.random() * 150) + 25 ;
          if (this.isDeleting) {
            this.currentContent = currentFile.content.substring(0, this.currentContent.length - 1);
            delta = 25; // Faster deletion
          } else {
            this.currentContent = currentFile.content.substring(0, this.currentContent.length + 1);
          }

          this.editor.setValue(this.currentContent);

          // State management
          if (!this.isDeleting && this.currentContent === currentFile.content) {
            delta = this.period; // Pause at full content
            this.isDeleting = true;
          } else if (this.isDeleting && this.currentContent === '') {
            this.currentIndex++; // Move to next file
            this.isDeleting = false;
            delta = 500; // Pause before typing next file
          }

          setTimeout(() => this.tick(), delta);
        }
      }

      // Initialize all typewriters on page load
      window.addEventListener('DOMContentLoaded', () => {
        document.querySelectorAll('.typewrite').forEach(el => {
          new TypeWriter(
                  el,
                  JSON.parse(el.dataset.type),
                  el.dataset.period
          );
        });
      });
    </script>
  </div>



  <!-- Marketing messaging and featurettes
  ================================================== -->
  <!-- Wrap the rest of the page in another container to center all the content. -->

  <div class="container marketing">

    <!-- Three columns of text below the carousel -->
    <div class="row">
      <div class="col-lg-4">
        <svg class="bd-placeholder-img rounded-circle" width="140" height="140" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Placeholder" preserveAspectRatio="xMidYMid slice" focusable="false"><title>Placeholder</title><rect width="100%" height="100%" fill="var(--bs-secondary-color)"/></svg>
        <h2 class="fw-normal">Heading</h2>
        <p>Some representative placeholder content for the three columns of text below the carousel. This is the first column.</p>
        <p><a class="btn btn-secondary" href="#">View details &raquo;</a></p>
      </div><!-- /.col-lg-4 -->
      <div class="col-lg-4">
        <svg class="bd-placeholder-img rounded-circle" width="140" height="140" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Placeholder" preserveAspectRatio="xMidYMid slice" focusable="false"><title>Placeholder</title><rect width="100%" height="100%" fill="var(--bs-secondary-color)"/></svg>
        <h2 class="fw-normal">Heading</h2>
        <p>Another exciting bit of representative placeholder content. This time, we've moved on to the second column.</p>
        <p><a class="btn btn-secondary" href="#">View details &raquo;</a></p>
      </div><!-- /.col-lg-4 -->
      <div class="col-lg-4">
        <svg class="bd-placeholder-img rounded-circle" width="140" height="140" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Placeholder" preserveAspectRatio="xMidYMid slice" focusable="false"><title>Placeholder</title><rect width="100%" height="100%" fill="var(--bs-secondary-color)"/></svg>
        <h2 class="fw-normal">Heading</h2>
        <p>And lastly this, the third column of representative placeholder content.</p>
        <p><a class="btn btn-secondary" href="#">View details &raquo;</a></p>
      </div><!-- /.col-lg-4 -->
    </div><!-- /.row -->


    <!-- START THE FEATURETTES -->

    <hr class="featurette-divider">

    <div class="row featurette">
      <div class="col-md-7">
        <h2 class="featurette-heading fw-normal lh-1">First featurette heading. <span class="text-body-secondary">It’ll blow your mind.</span></h2>
        <p class="lead">Some great placeholder content for the first featurette here. Imagine some exciting prose here.</p>
      </div>
      <div class="col-md-5">
        <svg class="bd-placeholder-img bd-placeholder-img-lg featurette-image img-fluid mx-auto" width="500" height="500" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Placeholder: 500x500" preserveAspectRatio="xMidYMid slice" focusable="false"><title>Placeholder</title><rect width="100%" height="100%" fill="var(--bs-secondary-bg)"/><text x="50%" y="50%" fill="var(--bs-secondary-color)" dy=".3em">500x500</text></svg>
      </div>
    </div>

    <hr class="featurette-divider">

    <div class="row featurette">
      <div class="col-md-7 order-md-2">
        <h2 class="featurette-heading fw-normal lh-1">Oh yeah, it’s that good. <span class="text-body-secondary">See for yourself.</span></h2>
        <p class="lead">Another featurette? Of course. More placeholder content here to give you an idea of how this layout would work with some actual real-world content in place.</p>
      </div>
      <div class="col-md-5 order-md-1">
        <svg class="bd-placeholder-img bd-placeholder-img-lg featurette-image img-fluid mx-auto" width="500" height="500" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Placeholder: 500x500" preserveAspectRatio="xMidYMid slice" focusable="false"><title>Placeholder</title><rect width="100%" height="100%" fill="var(--bs-secondary-bg)"/><text x="50%" y="50%" fill="var(--bs-secondary-color)" dy=".3em">500x500</text></svg>
      </div>
    </div>

    <hr class="featurette-divider">

    <div class="row featurette">
      <div class="col-md-7">
        <h2 class="featurette-heading fw-normal lh-1">And lastly, this one. <span class="text-body-secondary">Checkmate.</span></h2>
        <p class="lead">And yes, this is the last block of representative placeholder content. Again, not really intended to be actually read, simply here to give you a better view of what this would look like with some actual content. Your content.</p>
      </div>
      <div class="col-md-5">
        <svg class="bd-placeholder-img bd-placeholder-img-lg featurette-image img-fluid mx-auto" width="500" height="500" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Placeholder: 500x500" preserveAspectRatio="xMidYMid slice" focusable="false"><title>Placeholder</title><rect width="100%" height="100%" fill="var(--bs-secondary-bg)"/><text x="50%" y="50%" fill="var(--bs-secondary-color)" dy=".3em">500x500</text></svg>
      </div>
    </div>

    <hr class="featurette-divider">

    <!-- /END THE FEATURETTES -->

  </div><!-- /.container -->

</main>