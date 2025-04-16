<style>
  #editor {
    position: relative;
    height: 400px;
    left: 0;
    right: 0;
  }
  .dropdown-menu {
    max-height: 250px;
    overflow-y: scroll;
  }
</style>
<main data-bs-theme="dark">
  <div class="container">
    <div class="row align-items-center">
      <div class="col-md-auto">
        <button class="btn btn-secondary dropdown-toggle" type="button" id="themeDropdown" data-bs-toggle="dropdown" data-bs-auto-close="true" aria-expanded="false">
          Select Theme
        </button>
        <ul class="dropdown-menu scrollable" aria-labelledby="dropdownThemeSelector" id="theme-selector">
        </ul>
      </div>
      <div class="col-md-auto">
        <button class="btn btn-secondary dropdown-toggle" type="button" id="codeDropdown" data-bs-toggle="dropdown" data-bs-auto-close="true" aria-expanded="false">
          Select Programming Language
        </button>
        <ul class="dropdown-menu scrollable" aria-labelledby="dropdownLanguageSelector" id="language-selector">
        </ul>
      </div>
    </div>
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
    <div class="container">
      <div class="row align-items-center">
        <div class="col-md-auto">
        <button type="button" class="btn btn-primary" id="restart-animation"><i class="bi bi-arrow-clockwise"></i></button>
        <button type="button" class="btn btn-primary" id="play-pause-animation"><i class="bi bi-pause"></i></button>
        </div>
        <div class="col">
          <label for="animationSpeedSlider" class="form-label d-none"></label>
          <input type="range" class="form-range" min="0" max="200" id="animationSpeedSlider" data-bs-theme="dark">
        </div>
      </div>
    </div>
    <script src="${appURL}/ace-src/ace-builds-master/src/ace.js"></script>
    <script>


      let themes = {
        "Light": [
          "chrome", "clouds", "crimson_editor", "dawn", "dreamweaver", "eclipse", "github", "iplastic",
          "katzenmilch", "kuroir", "solarized_light", "sqlserver", "textmate", "tomorrow", "xcode"],
        "Dark": [
          "ambiance", "chaos", "clouds_midnight", "cobalt", "dracula", "gob", "gruvbox", "idle_fingers",
          "kr_theme", "merbivore", "merbivore_soft", "monokai", "nord_dark", "one_dark", "pastel_on_dark",
          "solarized_dark", "terminal", "tomorrow_night", "tomorrow_night_blue", "tomorrow_night_bright",
          "tomorrow_night_eighties", "twilight", "vibrant_ink"
        ]
      };

      const dropdownMenu = document.getElementById("theme-selector");

      function formatThemeName(theme) {
        return theme.split('_').map(word => word.charAt(0).toUpperCase() + word.slice(1)).join(' ');
      }

      for (const groupName in themes) {
        const headerItem = document.createElement("li");
        headerItem.innerHTML = '<h6 class="dropdown-header">' + groupName + '</h6>';
        dropdownMenu.appendChild(headerItem);

        themes[groupName].forEach(theme => {
          const themeItem = document.createElement("li");
          const formattedName = formatThemeName(theme);
          let isActive = "";

          if(theme === "monokai") {
            isActive = " active";
          }

          themeItem.innerHTML = '<a class="dropdown-item' + isActive + '" href="#" data-theme="ace/theme/' + theme + '">' +
                             formattedName +
                           '</a>';

          dropdownMenu.appendChild(themeItem);
        });
      }


      dropdownMenu.addEventListener("click", (e) => {
        e.preventDefault();
        const target = e.target;

        if (target.classList.contains("dropdown-item")) {
          document.querySelectorAll(".dropdown-item.active").forEach(item => {
            item.classList.remove("active");
          });

          target.classList.add("active");

          const selectedTheme = target.getAttribute("data-theme");
          console.log(selectedTheme);
          TypeWrite.setTheme(selectedTheme);
        }
      });

      let isShiftPressed = false;

      const slider = document.getElementById('animationSpeedSlider');

      document.addEventListener('keydown', (event) => {
        if(event.key === 'Shift'){
          isShiftPressed = true;
        }
      });

      document.addEventListener('keyup', (event) => {
        if(event.key === 'Shift'){
          isShiftPressed = false;
        }
      });

      const playPauseButton = document.getElementById('play-pause-animation');
      const playPauseIcon = playPauseButton.querySelector('i');
      playPauseButton.addEventListener('click', function() {
        if(TypeWrite.paused == false) {
          TypeWrite.pause();
          playPauseIcon.classList.replace('bi-pause', 'bi-play');
        } else {
          TypeWrite.pause();
          playPauseIcon.classList.replace('bi-play', 'bi-pause');
        }
      })

      const restartButton = document.getElementById('restart-animation');
      restartButton.addEventListener('click', function() {
        if(isShiftPressed){
          slider.value = 100;
          TypeWrite.fullResetAnimation();
        } else {
          slider.value = 100;
          TypeWrite.resetAnimation();
        }

      });


      slider.addEventListener('input', function() {
        const reversedValue = slider.max - slider.value;
        TypeWrite.setCustomSpeed(reversedValue);
      })

      class FileData {
        // Represents a file with its content and mode (syntax highlighting)
        constructor(content, mode) {
          this.content = content; // Stores the content of the file
          this.mode = mode; // Stores the mode for syntax highlighting
        }
      }
      class TypeWriter {
        constructor(editorElement, filePaths, period) {
          // Initialize Ace Editor with the given element
          this.editor = ace.edit(editorElement);
          this.editor.setTheme("ace/theme/monokai"); // Set editor theme to monokai
          this.editor.setShowPrintMargin(false);
          this.editor.setReadOnly(true);
          this.editor.setHighlightActiveLine(false);
          this.fileQueue = filePaths; // List of file paths to load
          this.period = parseInt(period, 10) || 2000; // Typing delay period, default 2000ms
          this.currentContent = ''; // Holds the currently displayed content
          this.currentIndex = 0; // Tracks which file is being processed
          this.isDeleting = false; // Flag to indicate whether text is being deleted
          this.fileContentData = []; // Stores file data after loading
          this.customSpeedEnabled = false;
          this.paused = false;
          this.customSpeed = -1;


          // Start initialization process
          this.init();
        }

        setTheme(theme){
          this.editor.setTheme(theme);
        }

        getAllLanguages(){
          var langs = getDisplayableLangs();
          for(var i; i >= langs.length; i++){
            console.log(langs[i])
          }
        }

        async init() {
          try {
            // Load content from all files before starting the typing effect
            this.fileContentData = await this.loadAllFiles();
            // Start the typing animation
            this.tick();
          } catch (e) {
            console.error("Error initializing TypeWriter:", e);
          }
        }

        async loadAllFiles() {
          // Load content from all file paths in fileQueue array
          const files = [];
          for (const path of this.fileQueue) {
            try {
              // Fetch the file content and mode
              const fileData = await this.loadFileContent(path);
              files.push(new FileData(fileData.content, fileData.mode));
            } catch (e) {
              console.error(`Error loading file ${path}:`, e);
              // If there is an error, default to an empty text file
              files.push(new FileData('', 'ace/mode/text'));
            }
          }
          return files;
        }

        async loadFileContent(path) {
          // Fetch file content from the given path
          try {
            const response = await fetch(path);
            let text = await response.text();
            let year = 1900;
            let month = 1;
            let day = 1;
            let hour = 0;
            let min = 0;
            let sec = 0;
            if("${user.createdAt}" != ""){
              year = "${user.createdAt}".split("-")[0];
              month = "${user.createdAt}".split("-")[1];
              day = "${user.createdAt}".split("-")[2].split("T")[0];
              hour = "${user.createdAt}".split("-")[2].split("T")[1].split(":")[0];
              min = "${user.createdAt}".split("-")[2].split("T")[1].split(":")[1];
              sec = "${user.createdAt}".split("-")[2].split("T")[1].split(":")[2].split("Z")[0];
            }
            let favLangs = getFavLangs();
            if(favLangs.length == 0){
              favLangs.push('python');
              favLangs.push('java');
              favLangs.push('javascript');
            }

            const data = {
              firstName: "${user.firstName}",
              lastName: "${user.lastName}",
              createdYear: year,
              createdMonth: month,
              createdDay: day,
              createdHour: hour,
              createdMin: min,
              createdSec: sec
              };

            // Split content into lines and extract the first line
            text = replaceTemplate(text, data);
            let text2 = text.split('\n');
            let textReformatted = '';

            text2.forEach((line) => {
              if(line.includes('space-without-quote-sep')){
                let listOf = modifySpaceWithoutQuoteSeparated('', favLangs);
                line = line.replace('space-without-quote-sep', listOf);
              }
              if(line.includes('space-sep')){
                let listOf = modifySpaceSeparated('', favLangs);
                line = line.replace('space-sep', listOf);
              }
              if(line.includes('double-quote-comma')){
                let listOf = modifyDoubleQuoted('', favLangs);
                line = line.replace('double-quote-comma', listOf);
              }
              if(line.includes('single-quote-comma')){
                let listOf = modifySingleQuoted('', favLangs);
                line = line.replace('single-quote-comma', listOf);
              }
              if(line.includes('double-quote-slashed-comma')){
                let listOf = modifySlashEnclosed('', favLangs);
                line = line.replace('double-quote-slashed-comma', listOf);
              }
              if(line.includes('semicolon-sep')){
                let listOf = modifySemicolonSeparated('', favLangs);
                line = line.replace('semicolon-sep', listOf);
              }
              if(line.includes('assignment-based-statement')){
                let listOf = modifyAssignments('', favLangs);
                line = line.replace('assignment-based-statement', listOf);
              }
              if(line.includes('double-quote-into')){
                let listOf = modifyIntoMethod('', favLangs);
                line = line.replace('double-quote-into', listOf);
              }

              textReformatted += line + '\n';
            })

            const [firstLine, ...contentLines] = textReformatted.split('\n');

            // Check if the first line contains a mode declaration in the format "mode: <modeName>"
            const modeMatch = firstLine.match(/mode:\s*(\w+)/i);
            return {
              content: contentLines.join('\n').trim(), // Remove first line and join the rest
              mode: modeMatch ? `ace/mode/` + modeMatch[1].toLowerCase() : 'ace/mode/text' // Assign mode or default to text
            };
          } catch (e) {
            console.error(`Error processing file ${path}:`, e);
            return { content: '', mode: 'ace/mode/text' }; // Default fallback if error occurs
          }
        }

        pause() {
          this.paused = !this.paused;
          if (!this.paused) {
            this.tick(); // resume typing if unpaused
          }
        }

        setCustomSpeed(speed){
          this.customSpeedEnabled = true;
          this.customSpeed = speed;
        }

        resetAnimation(){
          this.customSpeedEnabled = false;
          this.currentContent = "";
          this.isDeleting = false;
        }

        fullResetAnimation(){
          this.customSpeedEnabled = false;
          this.currentIndex = 0;
          this.currentContent = "";
          this.isDeleting = false;
        }


        tick() {
          if (this.paused) {
            return; // Do nothing if paused
          }

          // Get current file's content and mode
          const currentFile = this.fileContentData[this.currentIndex % this.fileContentData.length];

          // Change editor mode if the mode has changed
          if (this.editor.session.getMode() !== currentFile.mode) {
            this.editor.session.setMode(currentFile.mode);
          }

          let delta = 0;
          // Set a random speed for typing effect within a given range
          if(this.customSpeedEnabled == true){
            delta = this.customSpeed;
          } else {
            delta = Math.floor(Math.random() * 150) + 25 ;
          }


          if (this.isDeleting) {
            // If deleting, remove characters one at a time from the displayed content
            this.currentContent = currentFile.content.substring(0, this.currentContent.length - 1);
            delta = 25; // Speed up the deletion process
          } else {
            // If typing, add characters one at a time to the displayed content
            this.currentContent = currentFile.content.substring(0, this.currentContent.length + 1);
          }

          // Update the editor with the modified content
          this.editor.setValue(this.currentContent);

          // Manage different states of typing and deleting
          if (!this.isDeleting && this.currentContent === currentFile.content) {
            // Pause when the full content is displayed before starting deletion
            delta = this.period;
            this.isDeleting = true; // Switch to deletion mode
          } else if (this.isDeleting && this.currentContent === '') {
            // Move to the next file when deletion is complete
            this.currentIndex++; // Move to next file
            this.isDeleting = false; // Switch back to typing mode
            delta = 500; // Short pause before typing the next file
          }

          // Schedule the next execution of tick on the calculated delay
          setTimeout(() => this.tick(), delta);
        }
      }

      function setIndex(ind){
        TypeWrite.currentContent = "";
        TypeWrite.currentIndex = ind;
      }

      // function resetAnimation(){
      //   TypeWrite.customSpeedEnabled = false;
      //   TypeWrite.currentIndex = 0;
      //   TypeWrite.currentContent = "";
      //   TypeWrite.isDeleting = false;
      // }

      function getFavLangs(){
        var favLangs = [];
        <c:forEach var="item" items="${user.favoriteLanguages}">
        favLangs.push(JSON.parse("${item}"));
        </c:forEach>
        return favLangs;
      }

      function getDisplayableLangs(){
        var displayableLangs = [];
        <c:forEach var="item" items="${displayable}">
        displayableLangs.push("${item.iconData}");
        </c:forEach>
        return displayableLangs;
      }

      // Wait for the page to fully load before initializing TypeWriter instances
      window.addEventListener('DOMContentLoaded', () => {
        document.querySelectorAll('.typewrite').forEach(el => {
          TypeWrite = new TypeWriter(
                  el,
                  JSON.parse(el.dataset.type), // File paths from the dataset attribute
                  el.dataset.period // Retrieve typing speed delay from dataset attribute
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