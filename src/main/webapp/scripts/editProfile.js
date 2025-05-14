$(document).ready(function getTimeOfDay() {
    const now = new Date();
    const hour = now.getHours(); // 0 - 23

    if (hour >= 5 && hour < 12) {
        document.getElementById("greeting").innerText = "Good morning" + document.getElementById("greeting").innerText;
    } else if (hour >= 12 && hour < 17) {
        document.getElementById("greeting").innerText = "Good afternoon" + document.getElementById("greeting").innerText;
    } else {
        document.getElementById("greeting").innerText = "Good evening" + document.getElementById("greeting").innerText;
    }
})