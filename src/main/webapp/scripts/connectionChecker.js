export async function isUserActuallyOnline() {
    try {
        const response = await fetch("https://jsonplaceholder.typicode.com/todos/1", {
            method: "GET",
            cache: "no-store", // Prevents browser from caching the response
        });

        return response.ok; // Returns true if response status is 200-299
    } catch (error) {
        return false; // If fetch fails, user is offline
    }
}

// Function to continuously check status every few seconds
export function monitorConnectionStatus(callback, interval = 5000) {
    async function checkStatus() {
        const isOnline = await isUserActuallyOnline();
        callback(isOnline); // Pass the result to the callback function
    }

    // Check initially
    checkStatus();

    // Run periodically
    setInterval(checkStatus, interval);

    // Add event listeners for immediate updates
    window.addEventListener("online", checkStatus);
    window.addEventListener("offline", checkStatus);
}