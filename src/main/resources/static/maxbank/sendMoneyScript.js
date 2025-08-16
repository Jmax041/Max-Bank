function getContactFromURL() {
    const params = new URLSearchParams(window.location.search);
    return params.get("contactNumber");
}

window.onload = function () {

    const roles = getRoleFromToken(); // Extract roles from JWT
    //console.log("User Roles from Token:", roles); // Debugging
    ifNotUser(roles); // Return to home if not role is not USER
    hideNavButtons(roles); // Hide navigation buttons depending on role

    const contact = getContactFromURL();

    if (!contact) {
        alert("Error: No contact number provided.");
        window.location.href = "recipient.html";
        return;
    }

    fetch("http://10.28.3.74:8080/api/balance", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + localStorage.getItem("jwtToken"),
            "Content-Type": "application/json"
        }
    })
    .then(response => response.json())
    .then(data => {
        //console.log("Balance API Response:", data);
        document.getElementById("senderBalance").innerText = " ₱" + data.data.balance.toFixed(2);
    })

    document.getElementById("recipientContact").textContent = contact;

    document.getElementById("sendForm").addEventListener("submit", function (event) {
        event.preventDefault();
        const recipientContactNumber = document.getElementById("recipientContact").textContent.trim();
        const amount = document.getElementById("amount").value.trim();

        // Validate fields before sending
        if (!recipientContactNumber) {
            alert("Error: No recipient contact number.");
            window.location.href = "recipient.html";
            return;
        }

        errorMessage.style.display = "none";

        // Prepare request
        fetch("http://10.28.3.74:8080/api/send", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + localStorage.getItem("jwtToken")
            },
            body: JSON.stringify({
                recipientContactNumber: recipientContactNumber,
                amount: parseFloat(amount)
            })
        })
        .then(response => response.json())
        .then(data => {
            if (data.success) {
                sendForm.style.display = "none";

                document.getElementById("successMessage").textContent = (data.msg) + " Redirecting to homepage in 10 seconds...";
                document.getElementById("successMessage").style.display = "block";

                document.getElementById("recipientFullName").textContent = data.data.recipientFullName;
                document.getElementById("recipientContactNumber").textContent = data.data.recipientContactNumber;
                document.getElementById("sentAmount").textContent = "₱" + data.data.amount;

                // Format time before displaying
                const rawTransactionTime = data.data.transactionTime;
                const formattedTime = new Date(rawTransactionTime).toLocaleString("en-US", {
                    year: "numeric",
                    month: "long",
                    day: "numeric",
                    hour: "2-digit",
                    minute: "2-digit",
                    second: "2-digit"
                });

                document.getElementById("transactionTime").textContent = formattedTime;
                transactionInfo.style.display = "flex";

                // Delay redirect by 10 seconds
                setTimeout(() => {
                    window.location.href = "home.html";
                }, 10000);
            } else {
                if(data.amount){
                    errorMessage.textContent = data.amount;
                    errorMessage.style.display = "block";
                }else{
                    errorMessage.textContent = data.msg;
                    errorMessage.style.display = "block";
                }
            }
        })
        .catch(error => {
            console.error("Send Money Error:", error);
            alert("Something went wrong. Please try again.");
        });
    });

};
