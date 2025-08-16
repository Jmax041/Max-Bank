// Authentication
function getRoleFromToken() {
    const token = localStorage.getItem("jwtToken");
    if (!token) {
        alert("Token expired. Redirecting to login...");
        window.location.href = "login.html"; // Redirect if no token
        return;
    }

    // Decode JWT payload
    const payloadBase64 = token.split(".")[1]; // Get middle part (payload)
    const payloadJson = JSON.parse(atob(payloadBase64)); // Decode Base64

    // console.log("Decoded JWT Payload:", payloadJson); // Debugging

    // Extract roles properly (Spring Security often uses `authorities`)
    return payloadJson.role || payloadJson.authorities || [];
}

// Redirect to home page if role is not USER
function ifNotUser(role){
    if (!role.includes("USER")){
        window.location.href = "home.html";
    }
}

// Redirect to home page if role is not ADMIN
function ifNotAdmin(role){
    if (!role.includes("ADMIN")){
        window.location.href = "home.html";
    }
}

function hideNavButtons(role){
    // Hide USER buttons if role is missing
    if (!role.includes("USER")) {
        //document.getElementById("depositButton").style.display = "none";
        //document.getElementById("withdrawButton").style.display = "none";
        document.getElementById("balanceButton").style.display = "none";
        document.getElementById("transactionsButton").style.display = "none";
        document.getElementById("sendMoneyButton").style.display = "none";
    }

    // Hide ADMIN buttons if role is missing
    if (!role.includes("ADMIN")) {
        document.getElementById("allUsersButton").style.display = "none";
        document.getElementById("allTransactionsButton").style.display = "none";
    }
}



// Navigation Buttons
function goHome() {
    window.location.href = "home.html"; // Load the homepage
}

function balance() {
    window.location.href = "balance.html"; // Load the balance page
}

function transactions() {
    window.location.href = "transactions.html"; // Load the transactions page
}

function searchRecipient() {
    window.location.href = "recipient.html"; // Load the search recipient page
}

function users() {
    window.location.href = "users.html"; // Load the users page
}

function password() {
    window.location.href = "password.html"; // Load the password page
}

function logout() {
    localStorage.removeItem("jwtToken"); // Clear stored token
    window.location.href = "login.html"; // Redirect back to login page
}