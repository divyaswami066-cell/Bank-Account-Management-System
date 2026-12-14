
const API = "http://localhost:8081/api/accounts";

// GET ALL ACCOUNTS
async function getAccounts() {

    try {
        const response = await fetch(API);

        if (!response.ok) throw new Error("Failed to fetch accounts");

        const accounts = await response.json();

        const table = document.getElementById("accountTable");

        table.innerHTML = "";

        accounts.forEach(account => {

            table.innerHTML += `
                <tr>
                    <td>${account.accountId}</td>
                    <td>${account.accountHolderName}</td>
                    <td>${account.accountNumber}</td>
                    <td>${account.accountType}</td>
                    <td>${account.balance}</td>
                    <td>${account.branchName}</td>
                    <td>${account.openingDate}</td>

                    <td>
                        <button class="edit"
                            onclick="editAccount(${account.accountId})">
                            Edit
                        </button>

                        <button class="delete"
                            onclick="deleteAccount(${account.accountId})">
                            Delete
                        </button>
                    </td>
                </tr>
            `;
        });

    } catch (error) {
        alert(error.message);
    }
}


// POST - CREATE ACCOUNT
// PUT - UPDATE ACCOUNT
document.getElementById("accountForm")
.addEventListener("submit", async function(event) {

    event.preventDefault();

    const id = document.getElementById("accountId").value;

    const account = {

        accountHolderName:
            document.getElementById("accountHolderName").value,

        accountNumber:
            document.getElementById("accountNumber").value,

        accountType:
            document.getElementById("accountType").value,

        balance:
            Number(document.getElementById("balance").value),

        branchName:
            document.getElementById("branchName").value,

        openingDate:
            document.getElementById("openingDate").value

    };

    try {

        const response = await fetch(
            id ? `${API}/${id}` : API,
            {
                method: id ? "PUT" : "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(account)
            }
        );

        if (!response.ok) throw new Error("Operation failed");

        alert(id ? "Account Updated!" : "Account Created!");

        clearForm();

        getAccounts();

    } catch (error) {
        alert(error.message);
    }

});


// EDIT ACCOUNT
async function editAccount(id) {

    try {

        const response = await fetch(`${API}/${id}`);

        if (!response.ok) throw new Error("Account not found");

        const account = await response.json();

        document.getElementById("accountId").value =
            account.accountId;

        document.getElementById("accountHolderName").value =
            account.accountHolderName;

        document.getElementById("accountNumber").value =
            account.accountNumber;

        document.getElementById("accountType").value =
            account.accountType;

        document.getElementById("balance").value =
            account.balance;

        document.getElementById("branchName").value =
            account.branchName;

        document.getElementById("openingDate").value =
            account.openingDate;

    } catch (error) {
        alert(error.message);
    }
}


// DELETE ACCOUNT
async function deleteAccount(id) {

    if (!confirm("Are you sure you want to delete this account?")) {
        return;
    }

    try {

        const response = await fetch(`${API}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) throw new Error("Delete failed");

        alert("Account Deleted Successfully!");

        getAccounts();

    } catch (error) {
        alert(error.message);
    }
}


// CLEAR FORM
function clearForm() {

    document.getElementById("accountForm").reset();

    document.getElementById("accountId").value = "";

}


// LOAD ACCOUNTS WHEN PAGE OPENS
getAccounts();
