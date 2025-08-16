window.onload = function () {
    fetch("http://10.28.3.74:8080/api/home", {
        method: "POST",
        headers: {
            "Authorization": "Bearer " + localStorage.getItem("jwtToken"),
            "Content-Type": "application/json"
        }
    })
            .then(response => response.json()) // Convert response to JSON
            .then(data => {
                // console.log("API Response:", data); // Debugging
                const rawDateTime = data.data.currentDateTime;
                const dateObj = new Date(rawDateTime);

                // Extract formatted date
                const formattedDate = dateObj.toISOString().split("T")[0];

                // Update time dynamically
                setInterval(() => {
                   const now = new Date();
                   const hours = now.getHours();
                   const minutes = now.getMinutes().toString().padStart(2, "0");
                   const seconds = now.getSeconds().toString().padStart(2, "0");
                   const meridiem = hours >= 12 ? "PM" : "AM";
                   const formattedTime = `${(hours % 12) || 12}:${minutes}:${seconds} ${meridiem}`;

                   document.getElementById("homeData").innerHTML = `${formattedDate} <br> ${formattedTime}`;
                }, 1000);
            })
            .catch(error => {
                console.error("Error fetching data:", error);
                document.getElementById("homeData").innerText = "Failed to load data.";
            });
    const roles = getRoleFromToken(); // Extract roles from JWT
    //console.log("User Roles from Token:", roles); // Debugging

    hideNavButtons(roles); // Hide navigation buttons depending on role
};

