document.getElementById("signupForm").addEventListener("submit", function(event) {
    event.preventDefault(); // Prevent form from refreshing the page

    const formData = {
        email: document.getElementById("email").value,
        password: document.getElementById("password").value,
        userName: document.getElementById("userName").value,
        fullName: document.getElementById("fullName").value,
        address: document.getElementById("address").value,
        contactNumber: document.getElementById("contactNumber").value
    };

    fetch("http://10.28.3.74:8080/api/signup", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(formData)
    })
    .then(response => response.json())
    .then(data => {
        //console.log("Backend Response:", data);

        // Reset all error messages
        document.querySelectorAll(".error-message").forEach(msg => msg.style.display = "none");

        if(data.success === true){
            alert(data.msg);
            window.location.href = "login.html"; // Redirect to login page
        } else {
            // Display errors per input field
            Object.keys(formData).forEach(field => {
                if (data[field]) { // If error exists for this field
                    const errorElement = document.getElementById(field + "Error");
                    errorElement.textContent = data[field]; // Set error message
                    errorElement.style.display = "block"; // Show error
                }
            });

            // Handle general message errors (like email already used)
            if (data.msg) {
                const generalErrorElement = document.getElementById("generalError");
                    generalErrorElement.textContent = data.msg;
                    generalErrorElement.style.display = "block"; // Show general error
            }
        }
    })
});
