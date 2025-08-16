window.onload = function(){
    const roles = getRoleFromToken(); // Extract roles from JWT
    //console.log("User Roles from Token:", roles); // Debugging

    hideNavButtons(roles); // Hide navigation buttons depending on role
}

document.getElementById("passwordForm").addEventListener("submit", function (event) {
    event.preventDefault();

    // Reset messages
    document.getElementById("oldPasswordError").style.display = "none";
    document.getElementById("newPasswordError").style.display = "none";
    document.getElementById("successMessage").style.display = "none";

    const oldPassword = document.getElementById("oldPassword").value.trim();
    const newPassword = document.getElementById("newPassword").value.trim();

    fetch("http://10.28.3.74:8080/api/password", {
        method: "PATCH",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + localStorage.getItem("jwtToken")
        },
        body: JSON.stringify({ oldPassword, newPassword })
    })
    .then(response => response.json())
    .then(data => {
        if (data.success) {
            document.getElementById("successMessage").textContent = (data.msg || "Password updated successfully!") + " Redirecting to homepage...";
            document.getElementById("successMessage").style.display = "block";

            // Delay redirect by 2.5 seconds
            setTimeout(() => {
                window.location.href = "home.html";
            }, 2500);
        } else {
            // Display individual field errors
            if (data.oldPassword) {
                const el = document.getElementById("oldPasswordError");
                el.textContent = data.oldPassword;
                el.style.display = "block";
            }

            if (data.newPassword) {
                const el = document.getElementById("newPasswordError");
                el.textContent = data.newPassword;
                el.style.display = "block";
            }

            // Optional: generic message fallback
            if (data.msg) {
                alert(data.msg);
            }
        }
    })
    .catch(error => {
        console.error("Error updating password:", error);
        alert("Something went wrong. Please try again.");
    });
});
