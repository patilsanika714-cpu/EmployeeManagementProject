<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Interactive Admin Dashboard | EMS</title>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Bootstrap Icons -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">

<style>
/* ===== Body & Container ===== */
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background: linear-gradient(to right, #74ebd5, #acb6e5);
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    margin: 0;
}

.dashboard-container{
    max-width: 1200px;
    width: 100%;
    padding: 20px;
}

/* ===== Navbar ===== */
.navbar{
    border-radius: 12px;
    margin-bottom: 30px;
}

/* ===== Dashboard Grid ===== */
.dashboard-grid{
    display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 30px;
}

@media (max-width: 992px){
    .dashboard-grid{
        grid-template-columns: repeat(2, 1fr);
    }
}

@media (max-width: 576px){
    .dashboard-grid{
        grid-template-columns: 1fr;
    }
}

/* ===== Cards ===== */
.card-box{
    position: relative;
    background: #fff;
    border-radius: 15px;
    padding: 40px 20px 30px 20px;
    text-align: center;
    transition: transform 0.3s ease, box-shadow 0.3s ease;
    cursor: pointer;
    overflow: hidden;
    box-shadow: 0 6px 15px rgba(0,0,0,0.1);
}

.card-box i{
    font-size: 60px;
    margin-bottom: 15px;
    transition: transform 0.3s ease, color 0.3s ease;
}

.card-box h5{
    font-weight: 600;
    margin-bottom: 10px;
}

.card-box a{
    text-decoration: none;
    color: white;
    padding: 8px 20px;
    border-radius: 20px;
    transition: background 0.3s ease;
}

/* Hover effects */
.card-box:hover{
    transform: translateY(-10px);
    box-shadow: 0 12px 30px rgba(0,0,0,0.2);
}

.card-box:hover i{
    transform: rotate(20deg) scale(1.2);
}

/* Card colors */
.add-card { background: #007bff; }
.add-card a:hover { background: #0056b3; }

.view-card { background: #28a745; }
.view-card a:hover { background: #1e7e34; }

.update-card { background: #ffc107; }
.update-card a:hover { background: #e0a800; }

.delete-card { background: #dc3545; }
.delete-card a:hover { background: #b02a37; }

.profile-card { background: #6c757d; }
.profile-card a:hover { background: #5a6268; }

.card-box a{
    display: inline-block;
    margin-top: 15px;
    font-weight: 500;
}

/* Card text color */
.card-box h5, .card-box p{
    color: white;
}

.card-box p{
    font-size: 14px;
    color: #f1f1f1;
}
</style>
</head>

<body>

<div class="dashboard-container">

    <!-- ===== Navbar ===== -->
    <nav class="navbar navbar-dark bg-dark p-3">
        <div class="container-fluid">
            <span class="navbar-brand fw-bold">Employee Management System</span>
            <a href="logout" class="btn btn-danger btn-sm">
                <i class="bi bi-box-arrow-right"></i> Logout
            </a>
        </div>
    </nav>

    <h2 class="text-center mb-4">Admin Dashboard</h2>

    <div class="dashboard-grid">

        <!-- ADD EMPLOYEE -->
        <div class="card-box add-card text-center">
            <i class="bi bi-person-plus-fill"></i>
            <h5>Add Employee</h5>
            <p>Create new employee profile</p>
            <a href="AddEmp.html">Open</a>
        </div>

        <!-- VIEW EMPLOYEES -->
        <div class="card-box view-card text-center">
            <i class="bi bi-eye-fill"></i>
            <h5>View Employees</h5>
            <p>See all employees</p>
            <a href="ViewDahboard.html">Open</a>
        </div>

        <!-- UPDATE EMPLOYEE -->
        <div class="card-box update-card text-center">
            <i class="bi bi-pencil-square"></i>
            <h5>Update Employee</h5>
            <p>Edit employee information</p>
            <a href="UpdateEmp.html">Open</a>
        </div>

        <!-- DELETE EMPLOYEE -->
        <div class="card-box delete-card text-center">
            <i class="bi bi-trash-fill"></i>
            <h5>Delete Employee</h5>
            <p>Remove employee</p>
            <a href="DeleteEmployee.html">Open</a>
        </div>

        <!-- EMPLOYEE PROFILE -->
        <div class="card-box profile-card text-center">
            <i class="bi bi-person-circle"></i>
            <h5>Employee Profile</h5>
            <p>View profile details</p>
            <a href="EmployeeProfile.html">Open</a>
        </div>

    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
