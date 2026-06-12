<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Raise Grievance</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: #f5f7fa;
}

.grievance-card {
	max-width: 700px;
	margin: 50px auto;
	background: white;
	padding: 30px;
	border-radius: 15px;
	box-shadow: 0 4px 12px rgba(0, 0, 0, .1);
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

		<div class="grievance-card">

			<h2 class="text-center mb-4">Raise Grievance</h2>

			<form action="grievance" method="post">

				<div class="mb-3">

					<label class="form-label">Subject</label> <input type="text"
						name="subject" class="form-control" placeholder="Enter Subject"
						required>

				</div>

				<div class="mb-3">

					<label class="form-label">Description</label>

					<textarea class="form-control" rows="6" name="description"
						placeholder="Describe your grievance" required></textarea>

				</div>

				<div class="text-center">

					<button class="btn btn-danger" type="submit">Submit
						Grievance</button>

				</div>

			</form>

		</div>

	</div>

</body>
</html>