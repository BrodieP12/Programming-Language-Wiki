document.addEventListener('DOMContentLoaded', () => {
    const themeToggle = document.getElementById('darkmode-toggle');
    // Use the key 'theme' for consistency, or keep 'themeToggle' if you prefer.
    // Let's assume 'theme' as it's more conventional for the value being stored.
    const savedTheme = localStorage.getItem('theme'); // 'light' or 'dark'

    // Function to apply the theme to the document
    function applyTheme(theme) {
        document.documentElement.setAttribute('data-bs-theme', theme);
        // If you have other specific elements that need data-bs-theme set individually,
        // you could do that here, but for global Bootstrap theming, the above line is key.
    }

    // Initial theme setup
    if (themeToggle) { // Ensure the toggle exists
        if (savedTheme) {
            applyTheme(savedTheme);
            themeToggle.checked = (savedTheme === 'dark');
        } else {
            // Default to 'light' theme if no preference is saved
            applyTheme('light');
            themeToggle.checked = false;
            localStorage.setItem('theme', 'light'); // Save the default
        }

        // Theme toggle event listener
        themeToggle.addEventListener('change', function () {
            const newTheme = this.checked ? 'dark' : 'light';
            applyTheme(newTheme);
            localStorage.setItem('theme', newTheme);
        });
    } else {
        // Fallback or default theme if toggle isn't present
        // (e.g., if 'darkmode-toggle' element is not on all pages)
        if (savedTheme) {
            applyTheme(savedTheme);
        } else {
            applyTheme('light'); // Default to light theme
            // Optionally save this default if you want localStorage to always be set
            // localStorage.setItem('theme', 'light');
        }
    }
});