const checkOnlineStatus = async () => {
    try {
        const online = await fetch("www.google.com");
        return online.status >= 200 && online.status < 300; // either true or false
    } catch (err) {
        return false; // definitely offline
    }
};

setInterval(async () => {
    const result = await checkOnlineStatus();
    const statusDisplay = document.getElementById("status");
    statusDisplay.textContent = result ? "Online" : "Offline";
}, 3000); // probably too often, try 30000 for every 30 seconds

window.addEventListener("load", async (event) => {
    const statusDisplay = document.getElementById("status");
    statusDisplay.textContent = (await checkOnlineStatus())
        ? "Online"
        : "Offline";
});