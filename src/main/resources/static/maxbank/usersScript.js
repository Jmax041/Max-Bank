let currentPage = 1;
const size = 10;
const roles = getRoleFromToken(); // Extract roles from JWT

function fetchUsers(pageNum) {
    fetch(`http://10.28.3.74:8080/api/admin/users?page=${pageNum}&size=${size}`, {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + localStorage.getItem("jwtToken")
        }
    })
    .then(res => res.json())
    .then(data => {
        //console.log("Backend Response:", data);
        renderTable(data.data.list || []);
        renderPagination(data.data.pageNum, data.data.pages, data.data.navigatepageNums || []);
        document.getElementById("totalRecords").innerText = data.data.total;
    })
    .catch(error => {
        console.error("Error fetching transactions:", error);
    });
}

function renderTable(users) {
    const tbody = document.getElementById("usersTableBody");
    tbody.innerHTML = "";

    if (users.length === 0) {
        tbody.innerHTML = "<tr><td colspan='7'>No users found.</td></tr>";
        return;
    }

    users.forEach(tx => {
        const row = `
            <tr>
                <td>${tx.userName}</td>
                <td>${tx.fullName}</td>
            </tr>
        `;
        tbody.insertAdjacentHTML("beforeend", row);
    });
}

function renderPagination(current, total, navigateNums) {
    const pageInfo = document.getElementById("pageInfo"); // Optional now
    const pageNumbersContainer = document.getElementById("pageNumbers");
    pageNumbersContainer.innerHTML = "";

    // Create number buttons from navigatepageNums
    navigateNums.forEach(page => {
        const btn = document.createElement("button");
        btn.textContent = page;
        btn.className = "page-btn";
        if (page === current) btn.classList.add("active");

        btn.addEventListener("click", () => {
            currentPage = page;
            fetchUsers(currentPage);
        });

        pageNumbersContainer.appendChild(btn);
    });

    // Enable/disable Prev/Next
    document.getElementById("prevPage").disabled = current <= 1;
    document.getElementById("nextPage").disabled = current >= total;
}

document.getElementById("prevPage").addEventListener("click", () => {
    if (currentPage > 1) {
        currentPage--;
        fetchUsers(currentPage);
    }
});

document.getElementById("nextPage").addEventListener("click", () => {
    currentPage++;
    fetchUsers(currentPage);
});

window.onload = () => {
    //console.log("User Roles from Token:", roles); // Debugging
    ifNotAdmin(roles); // Return to home if not role is not ADMIN
    hideNavButtons(roles); // Hide navigation buttons depending on role
    fetchUsers(currentPage);
};
