let currentPage = 1;
const size = 10;
const roles = getRoleFromToken(); // Extract roles from JWT

function formatTime(raw) {
    return new Date(raw).toLocaleString("en-US", {
        year: "numeric",
        month: "short",
        day: "numeric",
        hour: "2-digit",
        minute: "2-digit"
    });
}

function fetchTransactions(role, pageNum) {
    let endpoint;

    if (role.includes("USER")) {
        endpoint = `http://10.28.3.74:8080/api/transactions?page=${pageNum}&size=${size}`;
    } else if (role.includes("ADMIN")) {
        endpoint = `http://10.28.3.74:8080/api/admin/transactions?page=${pageNum}&size=${size}`;
    } else {
        console.error("Invalid role provided");
        return;
    }

    fetch(endpoint, {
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

function renderTable(transactions) {
    const tbody = document.getElementById("transactionsTableBody");
    tbody.innerHTML = "";

    if (transactions.length === 0) {
        tbody.innerHTML = "<tr><td colspan='7'>No transactions found.</td></tr>";
        return;
    }

    transactions.forEach(tx => {
        const row = `
            <tr>
                <td>${tx.id}</td>
                <td>₱${tx.currentBalance.toFixed(2)}</td>
                <td>₱${tx.amount.toFixed(2)}</td>
                <td>₱${tx.newBalance.toFixed(2)}</td>
                <td>${formatTime(tx.transactionTime)}</td>
                <td>${tx.transactionType}</td>
                <td>${tx.remarks}</td>
            </tr>
        `;
        tbody.insertAdjacentHTML("beforeend", row);
    });
}

function renderPagination(current, total, navigateNums) {
    const pageNumbersContainer = document.getElementById("pageNumbers");
    pageNumbersContainer.innerHTML = "";

    const createPageButton = (page, isActive = false, isEllipsis = false) => {
        const btn = document.createElement("button");

        if (isEllipsis) {
            btn.textContent = "...";
            btn.disabled = true;
            btn.className = "page-btn ellipsis";
        } else {
            btn.textContent = page;
            btn.className = "page-btn";
            if (isActive) btn.classList.add("active");

            btn.addEventListener("click", () => {
                currentPage = page;
                fetchTransactions(roles, currentPage);
            });
        }

        pageNumbersContainer.appendChild(btn);
    };

    const maxVisible = 5;
    const half = Math.floor(maxVisible / 2);
    let start = Math.max(1, current - half);
    let end = Math.min(total, current + half);

    if (current <= half) {
        end = Math.min(total, maxVisible);
    } else if (current + half >= total) {
        start = Math.max(1, total - maxVisible + 1);
    }

    // Always show first page
    if (start > 1) {
        createPageButton(1, current === 1);
        if (start > 2) createPageButton("...", false, true); // leading ellipsis
    }

    for (let i = start; i <= end; i++) {
        createPageButton(i, i === current);
    }

    // Always show last page
    if (end < total) {
        if (end < total - 1) createPageButton("...", false, true); // trailing ellipsis
        createPageButton(total, current === total);
    }

    // Prev/Next button enable/disable
    document.getElementById("prevPage").disabled = current <= 1;
    document.getElementById("nextPage").disabled = current >= total;
}

document.getElementById("prevPage").addEventListener("click", () => {
    if (currentPage > 1) {
        currentPage--;
        fetchTransactions(roles, currentPage);
    }
});

document.getElementById("nextPage").addEventListener("click", () => {
    currentPage++;
    fetchTransactions(roles, currentPage);
});

window.onload = () => {
    //console.log("User Roles from Token:", roles); // Debugging

    hideNavButtons(roles); // Hide navigation buttons depending on role
    fetchTransactions(roles, currentPage);
};
