function EmployeeList() {
    return (
    <div>
        <h2>Employee List Page</h2>)

        <table border="1" cellPadding="10">

            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Department</th>
                </tr>
            </thead>

            <tbody>
                <tr>
                    <td>101</td>
                    <td>Zahid</td>
                    <td>Engineering</td>
                </tr>

                <tr>
                    <td>102</td>
                    <td>Safia</td>
                    <td>Education</td>
                </tr>
            </tbody>
        </table>

        <br />
    </div>
    );
}

export default EmployeeList;