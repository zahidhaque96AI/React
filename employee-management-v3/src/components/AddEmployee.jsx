
function AddEmployee() {

    return (
        <div>
            <h2>Add Employee</h2>

            <form>
                <div>
                    <label>Employee Name: </label>
                    <input type="text" />
                </div>

                <br />

                <div>
                    <label>Department: </label>
                    <input type="text" />
                </div>

                <br />

                <button type="submit">
                    Save Employee
                </button>
            </form>
        </div>
    );
}

export default AddEmployee;
