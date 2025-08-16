function login() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    const loginData = { email, password };

    fetch("http://10.28.3.74:8080/api/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(loginData)
    })
    .then(response => response.json()) // Convert response to JSON
    .then(data => {
        // console.log("Backend Response:", data);

        // Ensure the response structure matches your backend
        if (data.success === true && data.data && data.data.token) {
            const jwtToken = data.data.token; // Get the JWT token

            // Store token in localStorage
            localStorage.setItem("jwtToken", jwtToken);
            console.log("Token stored:", jwtToken);
            console.log("Redirecting to home page...");

            window.location.href = "home.html"; // Navigate to home page
        } else {
            alert(data.email || data.password || data.msg); // Show backend error message
        }
    })
    .catch(error => {
        console.error("Login failed:", error);
        alert("Login failed. Please try again.");
    });
}

function signup() {
    window.location.href = "signUp.html";
}
