<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Apply Leave</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: #f5f7fa;
}

.leave-card {
	max-width: 700px;
	margin: 50px auto;
	padding: 30px;
	background: white;
	border-radius: 15px;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.page-title {
	text-align: center;
	margin-bottom: 25px;
	color: #2c3e50;
}

/* Navbar */
.navbar {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 15px 40px;
	background: #2c3e50;
	color: white;
}

.logo {
	font-size: 24px;
	font-weight: bold;
}

.nav-links a {
	color: white;
	text-decoration: none;
	margin-left: 20px;
	font-size: 15px;
}

.nav-links a:hover {
	color: #3498db;
}

/* Mobile */
@media ( max-width :768px) {
	.navbar {
		flex-direction: column;
		gap: 15px;
	}
	.nav-links {
		display: flex;
		flex-wrap: wrap;
		justify-content: center;
	}
}


</style>

</head>
<body>
	<nav class="navbar">

		<div class="logo">LeaveGrievanceSystem</div>

		<div class="nav-links">

			<a href="dashboard"> Home </a> <a href="applyLeave.jsp"> Apply
				Leave </a> <a href="leavehistory.jsp"> History </a> <a
				href="grievance.jsp"> Grievance </a> <a href="logout"> Logout </a>

		</div>

	</nav>
	<div class="container">

		<div class="leave-card">

			<h2 class="page-title">Apply Leave</h2>

			<form action="applyleave" method="post">

				<div class="mb-3">
					<label class="form-label">Leave Type</label> <select
						name="leaveType" class="form-select">
						<option>Sick Leave</option>
						<option>Casual Leave</option>
						<option>Emergency Leave</option>
					</select>
				</div>

				<div class="row">

					<div class="col-md-6 mb-3">
						<label class="form-label">From Date</label> <input type="date"
							name="fromDate" class="form-control" required>
					</div>

					<div class="col-md-6 mb-3">
						<label class="form-label">To Date</label> <input type="date"
							name="toDate" class="form-control" required>
					</div>

				</div>

				<div class="mb-3">
					<label class="form-label">Reason</label>
					<textarea name="reason" rows="5" class="form-control"
						placeholder="Enter reason for leave" required></textarea>
				</div>

				<div class="text-center">
					<button type="submit" class="btn btn-primary px-5">Apply
						Leave</button>
				</div>

			</form>

		</div>

	</div>

</body>
</html>