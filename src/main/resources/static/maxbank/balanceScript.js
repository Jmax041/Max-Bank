window.onload = function () {
    fetch("http://10.28.3.74:8080/api/balance", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + localStorage.getItem("jwtToken"),
            "Content-Type": "application/json"
        }
    })
    .then(response => response.json())
    .then(data => {
        // console.log("Balance API Response:", data);

        document.getElementById("userName").innerText = data.data.userName;
        document.getElementById("fullName").innerText = data.data.fullName;
        document.getElementById("balance").innerText = "₱" + data.data.balance.toFixed(2);
    })
    .catch(error => {
        console.error("Error fetching balance:", error);
        document.getElementById("balance").innerText = "Failed to load balance.";
    });
    const roles = getRoleFromToken(); // Extract roles from JWT
    //console.log("User Roles from Token:", roles); // Debugging

    ifNotUser(roles); // Return to home if not role is not USER
    hideNavButtons(roles); // Hide navigation buttons depending on role
};
