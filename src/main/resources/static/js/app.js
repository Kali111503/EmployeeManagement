
const API_URL = "/api/employees";


// Common API response handler
async function handleResponse(response) {

    const text = await response.text();

    if (!response.ok) {
        throw new Error(
            text || "Request failed with status " + response.status
        );
    }

    if (!text) {
        return null;
    }

    try {
        return JSON.parse(text);
    } catch {
        return text;
    }
}


// Get form data
function getEmployeeData() {

    return {
        empName: document.getElementById("empName").value.trim(),
        empEmail: document.getElementById("empEmail").value.trim(),
        empSalary: Number(document.getElementById("empSalary").value),
        empDepartment: document.getElementById("empDepartment").value.trim(),
        empAddress: document.getElementById("empAddress").value.trim()
    };
}


// 1. ADD EMPLOYEE - POST
const addForm = document.getElementById("addEmployeeForm");

if (addForm) {

    addForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        const message = document.getElementById("message");
        const button = addForm.querySelector("button[type='submit']");

        const employee = getEmployeeData();

        try {

            button.disabled = true;
            message.textContent = "Saving employee...";

            const response = await fetch(API_URL, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(employee)
            });

            const result = await handleResponse(response);

            message.textContent =
                "Employee added successfully! ID: " + result.empId;

            addForm.reset();

        } catch (error) {

            message.textContent = "Error: " + error.message;

        } finally {

            button.disabled = false;

        }
    });
}


// 2. GET ALL EMPLOYEES
const employeeTable = document.getElementById("employeeTable");

if (employeeTable) {

    loadEmployees();

    async function loadEmployees() {

        const message = document.getElementById("message");

        try {

            message.textContent = "Loading employees...";

            const response = await fetch(API_URL);

            const employees = await handleResponse(response);

            employeeTable.innerHTML = "";

            if (!Array.isArray(employees) || employees.length === 0) {

                message.textContent = "No employees found.";
                return;
            }

            message.textContent = "";

            employees.forEach(employee => {

                const row = document.createElement("tr");

                const values = [
                    employee.empId,
                    employee.empName,
                    employee.empEmail,
                    employee.empSalary,
                    employee.empDepartment,
                    employee.empAddress
                ];

                values.forEach(value => {

                    const cell = document.createElement("td");

                    cell.textContent = value ?? "";

                    row.appendChild(cell);
                });

                // Edit button
                const actionCell = document.createElement("td");

                const editButton = document.createElement("button");

                editButton.textContent = "Edit";

                editButton.onclick = function() {

                    window.location.href =
                        "update-employee.html?id=" + employee.empId;
                };

                // Delete button
                const deleteButton = document.createElement("button");

                deleteButton.textContent = "Delete";

                deleteButton.style.background = "#dc2626";

                deleteButton.onclick = function() {

                    deleteEmployee(employee.empId);
                };

                actionCell.appendChild(editButton);
                actionCell.appendChild(deleteButton);

                row.appendChild(actionCell);

                employeeTable.appendChild(row);

            });

        } catch (error) {

            message.textContent = "Error: " + error.message;

        }
    }


    // 3. DELETE EMPLOYEE
    async function deleteEmployee(id) {

        const confirmed = confirm(
            "Are you sure you want to delete employee ID " + id + "?"
        );

        if (!confirmed) {
            return;
        }

        try {

            const response = await fetch(API_URL + "/" + id, {
                method: "DELETE"
            });

            await handleResponse(response);

            alert("Employee deleted successfully!");

            loadEmployees();

        } catch (error) {

            alert("Error: " + error.message);

        }
    }
}


// 4. GET EMPLOYEE BY ID AND 5. UPDATE EMPLOYEE
const updateForm = document.getElementById("updateEmployeeForm");

if (updateForm) {

    const params = new URLSearchParams(window.location.search);

    const id = params.get("id");

    const message = document.getElementById("message");

    const button = updateForm.querySelector("button[type='submit']");


    // GET EMPLOYEE BY ID
    async function getEmployeeById() {

        if (!id) {

            message.textContent = "Employee ID is missing.";

            button.disabled = true;

            return;
        }

        try {

            message.textContent = "Loading employee details...";

            const response = await fetch(API_URL + "/" + id);

            const employee = await handleResponse(response);

            document.getElementById("empName").value = employee.empName;
            document.getElementById("empEmail").value = employee.empEmail;
            document.getElementById("empSalary").value = employee.empSalary;
            document.getElementById("empDepartment").value = employee.empDepartment;
            document.getElementById("empAddress").value = employee.empAddress;

            message.textContent = "";

        } catch (error) {

            message.textContent = "Error: " + error.message;

            button.disabled = true;

        }
    }

    getEmployeeById();


    // UPDATE EMPLOYEE - PUT
    updateForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        if (!id) {
            return;
        }

        const employee = getEmployeeData();

        try {

            button.disabled = true;

            message.textContent = "Updating employee...";

            const response = await fetch(API_URL + "/" + id, {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(employee)
            });

            await handleResponse(response);

            message.textContent =
                "Employee updated successfully!";

        } catch (error) {

            message.textContent = "Error: " + error.message;

        } finally {

            button.disabled = false;

        }
    });
}
