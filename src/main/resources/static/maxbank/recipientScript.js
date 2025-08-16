window.onload = function(){
    const roles = getRoleFromToken(); // Extract roles from JWT
    //console.log("User Roles from Token:", roles); // Debugging
    ifNotUser(roles); // Return to home if not role is not USER
    hideNavButtons(roles); // Hide navigation buttons depending on role
}

document.getElementById("searchForm").addEventListener("submit", function (event) {
    event.preventDefault();

    const contactNumber = document.getElementById("contactNumber").value.trim();
    const contactError = document.getElementById("contactError");
    const recipientInfo = document.getElementById("recipientInfo");
    const searchBtn = document.getElementById("searchBtn");

    contactError.style.display = "none";
    recipientInfo.style.display = "none";

    fetch("http://10.28.3.74:8080/api/recipient", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + localStorage.getItem("jwtToken")
        },
        body: JSON.stringify({ contactNumber: contactNumber })
    })
    .then(res => res.json())
    .then(data => {
        if (data.success) {
            document.getElementById("recipientFullName").textContent = data.data.recipientFullName;
            document.getElementById("recipientContactNumber").textContent = data.data.contactNumber;
            recipientInfo.style.display = "flex";
            searchBtn.textContent = "Search Again";
        } else {
            if(data.contactNumber){
                contactError.textContent = data.contactNumber;
                contactError.style.display = "block";
                searchBtn.textContent = "Search Again";
            }

            else {
                contactError.textContent = data.msg;
                contactError.style.display = "block";
                searchBtn.textContent = "Search Again";
            }
        }
    })
    .catch(error => {
        contactError.textContent = "Something went wrong. Please try again.";
        contactError.style.display = "block";
        searchBtn.textContent = "Search Again";
        console.error("Error:", error);
    });
});

function sendMoney() {
    const contact = document.getElementById("recipientContactNumber").textContent;
    window.location.href = `sendMoney.html?contactNumber=${encodeURIComponent(contact)}`;
}
