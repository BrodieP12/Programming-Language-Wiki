class DynamicEditor {
    constructor(editorId, filePaths, period) {
        this.editor = ace.edit(editorId);
        this.editor.setTheme("ace/theme/monokai");
        this.filePaths = filePaths;
        this.period = parseInt(period, 10) || 2000;
        this.currentIndex = 0;
        this.content = '';
        this.isDeleting = false;
        this.processedFiles = [];
        this.init();
    }

    async init() {
        await this.loadAndProcessFiles();
        this.tick();
    }

    async loadAndProcessFiles() {
        this.processedFiles = await Promise.all(
            this.filePaths.map(async path => {
                try {
                    const response = await fetch(path);
                    if (!response.ok) throw new Error(`HTTP ${response.status}`);
                    let content = await response.text();

                    // Enhanced variable replacement
                    content = this.replaceVariables(content);

                    // Extract editor mode
                    const [modeLine, ...codeLines] = content.split('\n');
                    const modeMatch = modeLine.match(/\/\/\s*mode:\s*(\w+)/i);

                    return {
                        content: codeLines.join('\n').trim(),
                        mode: modeMatch ? `ace/mode/${modeMatch[1].toLowerCase()}` : 'ace/mode/text',
                        raw: content
                    };
                } catch (error) {
                    console.error(`Failed to load ${path}:`, error);
                    return {
                        content: `// Error loading: ${path}\n// ${error.message}`,
                        mode: 'ace/mode/text'
                    };
                }
            })
        );
    }

    replaceVariables(content) {
        return content.replace(/\{\{(\w+)(?:=([^}]+))?\}\}/g, (match, key, fallback) => {
            // Deep variable lookup (supports nested objects)
            const value = key.split('.').reduce((acc, part) =>
                acc && acc[part], window.userConfig) || fallback || '';

            return value.toString().replace(/\n/g, '\\n').replace(/"/g, '\\"');
        });
    }

    tick() {
        if (this.processedFiles.length === 0) return;

        const currentFile = this.processedFiles[this.currentIndex % this.processedFiles.length];
        let delta = 200;

        // Update editor mode if needed
        if (this.editor.session.getMode() !== currentFile.mode) {
            this.editor.session.setMode(currentFile.mode);
        }

        // Typewriter effect
        if (this.isDeleting) {
            this.content = currentFile.content.substring(0, this.content.length - 1);
            delta /= 2;
        } else {
            this.content = currentFile.content.substring(0, this.content.length + 1);
        }

        this.editor.setValue(this.content);

        // State management
        if (!this.isDeleting && this.content === currentFile.content) {
            delta = this.period;
            this.isDeleting = true;
        } else if (this.isDeleting && this.content === '') {
            this.currentIndex++;
            this.isDeleting = false;
            delta = 500;
        }

        setTimeout(() => this.tick(), delta);
    }
}

// Initialize all editors
document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.typewrite').forEach(el => {
        new DynamicEditor(
            el.id,
            JSON.parse(el.dataset.files),
            el.dataset.period
        );
    });
});