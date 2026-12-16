
import { useState, useEffect } from "react";

function EmployeeForm({
    employee,
    onSave,
    onCancel,
    saving
}) {

    const [name, setName] = useState("");
    const [department, setDepartment] = useState("");


    // Populate form when editing
    useEffect(() => {

        if (employee) {
            setName(employee.name);
            setDepartment(employee.department);
        } else {
            setName("");
            setDepartment("");
        }

    }, [employee]);


    // Handle form submission
    function handleSubmit(event) {

        event.preventDefault();

        const employeeData = {
            name: name,
            department: department
        };

        onSave(employeeData);
    }


    const isEditMode = Boolean(employee);


    return (

        <form onSubmit={handleSubmit}>

            <h3>
                {isEditMode
                    ? "Update Employee"
                    : "Add New Employee"}
            </h3>

            <div>
                <label>Employee Name</label>

                <input
                    type="text"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    required
                />
            </div>

            <br />

            <div>
                <label>Department</label>

                <input
                    type="text"
                    value={department}
                    onChange={(e) => setDepartment(e.target.value)}
                    required
                />
            </div>

            <br />

            <button type="submit" disabled={saving}>
                {saving
                    ? "Saving..."
                    : isEditMode
                        ? "Update Employee"
                        : "Save Employee"}
            </button>

            <button
                type="button"
                onClick={onCancel}
                disabled={saving}
            >
                Cancel
            </button>

        </form>
    );
}

export default EmployeeForm;
