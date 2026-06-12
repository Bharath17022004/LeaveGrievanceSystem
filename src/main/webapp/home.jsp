<%@ page import="java.util.*"%>
<%@ page import="com.LeaveGrievanceSystem.Model.Leave"%>
<%@ page import="com.LeaveGrievanceSystem.Model.Grievance"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Employee Dashboard</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial, sans-serif;
}

body {
	background: #f5f7fa;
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

/* Main Container */
.container {
	width: 90%;
	margin: 30px auto;
}

/* Welcome Section */
.welcome {
	background: white;
	padding: 25px;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, .1);
	margin-bottom: 30px;
}

.welcome h2 {
	margin-bottom: 10px;
	color: #2c3e50;
}

.welcome p {
	color: gray;
}

/* Summary Cards */
.cards {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
	gap: 20px;
	margin-bottom: 30px;
}

.card {
	background: white;
	padding: 30px;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, .1);
	text-align: center;
}

.card h3 {
	margin-bottom: 15px;
	color: #2c3e50;
}

.card p {
	font-size: 30px;
	font-weight: bold;
	color: #3498db;
}

/* Quick Actions */
.actions {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
	gap: 20px;
}

.action-card {
	background: white;
	padding: 25px;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, .1);
	text-align: center;
}

.action-card h3 {
	margin-bottom: 15px;
}

.action-card p {
	margin-bottom: 20px;
	color: gray;
}

.btn {
	padding: 10px 20px;
	border: none;
	border-radius: 6px;
	background: #3498db;
	color: white;
	text-decoration: none;
	display: inline-block;
}

.btn:hover {
	background: #2980b9;
}

/* Activity */
.activity {
	margin-top: 30px;
	background: white;
	padding: 20px;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, .1);
}

.activity table {
	width: 100%;
	border-collapse: collapse;
}

.activity th, .activity td {
	padding: 15px;
	text-align: left;
	border-bottom: 1px solid #ddd;
}

.activity th {
	color: #2c3e50;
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

			<a href="dashboard">Home</a> <a href="applyLeave.jsp"> Apply
				Leave </a> <a href="leavehistory"> History </a> <a href="grievance.jsp">
				Grievance </a> <a href="logout"> Logout </a>

		</div>


	</nav>

	<div class="container">


		<!-- Welcome -->

		<div class="welcome">

			<h2>Welcome, ${sessionScope.userName != null
            ? sessionScope.userName
            : 'Employee'}
			</h2>

			<p>Manage your leave requests and grievances here.</p>

		</div>


		<!-- Summary Cards -->

		<div class="cards">

			<div class="card">

				<h3>Leave Balance</h3>

				<p>${leaveBalance}</p>

			</div>


			<div class="card">

				<h3>Pending Leaves</h3>

				<p>${pendingLeaves}</p>

			</div>


			<div class="card">

				<h3>Grievances Raised</h3>

				<p>${grievanceCount}</p>

			</div>

		</div>


		<!-- Quick Actions -->

		<div class="actions">

			<div class="action-card">

				<h3>Apply Leave</h3>

				<p>Request leave from the organization.</p>

				<a class="btn" href="applyLeave.jsp"> Apply </a>

			</div>


			<div class="action-card">

				<h3>Raise Grievance</h3>

				<p>Report workplace issues.</p>

				<a class="btn" href="grievance.jsp"> Create </a>

			</div>


			<div class="action-card">

				<h3>Leave History</h3>

				<p>View your leave requests.</p>

				<a class="btn" href="leavehistory"> View </a>

			</div>

		</div>


		<!-- Recent Activity -->

		<div class="activity">

			<h3 style="margin-bottom: 20px;">Recent Activity</h3>

			<table>

				<tr>
					<th>ID</th>
					<th>Type</th>
					<th>Status</th>
				</tr>

				<%
				boolean hasActivity = false;

				List<Leave> leaves = (List<Leave>) request.getAttribute("recentLeaves");

				if (leaves != null && !leaves.isEmpty()) {

					hasActivity = true;

					for (Leave leave : leaves) {
				%>

				<tr>

					<td><%=leave.getLeaveId()%></td>

					<td>Leave - <%=leave.getLeaveType()%>
					</td>

					<td><%=leave.getStatus()%></td>

				</tr>

				<%
				}
				}

				List<Grievance> grievances = (List<Grievance>) request.getAttribute("recentGrievances");

				if (grievances != null && !grievances.isEmpty()) {

				hasActivity = true;

				for (Grievance grievance : grievances) {
				%>

				<tr>

					<td><%=grievance.getGrievanceId()%></td>

					<td>Grievance</td>

					<td><%=grievance.getStatus()%></td>

				</tr>

				<%
				}
				}

				if (!hasActivity) {
				%>

				<tr>

					<td colspan="3" style="text-align: center; color: gray;">No
						recent activity found.</td>

				</tr>

				<%
				}
				%>

			</table>

		</div>


	</div>

</body>
</html>
