document.addEventListener('DOMContentLoaded', ()=> {
    const themeToggle = document.getElementById('darkmode-toggle');
    const savedTheme = localStorage.getItem('themeToggle');

    if (savedTheme === 'light') {
        setTheme('light');
        themeToggle.checked = false;
    } else {
        setTheme('dark');
        themeToggle.checked = true;
    }
    let newTheme = savedTheme;

    themeToggle.addEventListener('change', function () {
        if (this.checked) {
            newTheme = 'dark';
        } else {
            newTheme = 'light';
        }
        setTheme(newTheme);
        localStorage.setItem('themeToggle', newTheme);
    });

    function setTheme(theme) {
        const elements = document.querySelectorAll('[data-bs-theme]');
        elements.forEach(element => element.setAttribute('data-bs-theme', theme));
    }
});