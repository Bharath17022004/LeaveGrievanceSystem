<%@ page import="java.util.*"%>
<%@ page import="com.LeaveGrievanceSystem.Model.Leave"%>
<%@ page import="com.LeaveGrievanceSystem.Model.Grievance"%>
<%@ page import="com.LeaveGrievanceSystem.DAO.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Admin Dashboard | Leave & Grievance Management System</title>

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

.navbar {
	background: #2c3e50;
	color: white;
	padding: 18px 40px;
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.logo {
	font-size: 24px;
	font-weight: bold;
}

.nav-links a {
	color: white;
	text-decoration: none;
	margin-left: 20px;
}

.nav-links a:hover {
	color: #3498db;
}

.container {
	width: 90%;
	margin: 40px auto;
}

.card {
	background: white;
	border-radius: 15px;
	padding: 30px;
	box-shadow: 0 4px 12px rgba(0, 0, 0, .1);
}

.card h2 {
	margin-bottom: 10px;
	color: #2c3e50;
}

.card p {
	color: gray;
	margin-bottom: 25px;
}

table {
	width: 100%;
	border-collapse: collapse;
}

th {
	background: #2c3e50;
	color: white;
	padding: 15px;
	text-align: left;
}

td {
	padding: 15px;
	border-bottom: 1px solid #ddd;
}

tr:hover {
	background: #f8f9fa;
}

.btn {
	border: none;
	padding: 8px 14px;
	border-radius: 6px;
	cursor: pointer;
	font-weight: bold;
}

.approve-btn {
	background: #28a745;
	color: white;
	margin-right: 8px;
}

.approve-btn:hover {
	background: #218838;
}

.reject-btn {
	background: #dc3545;
	color: white;
}

.reject-btn:hover {
	background: #c82333;
}

.empty {
	text-align: center;
	padding: 25px;
	color: gray;
}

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
	table {
		font-size: 14px;
	}
}
</style>

</head>

<body>

	<nav class="navbar">

		<div class="logo">Leave & Grievance Management System</div>

		<div class="nav-links">
			<a href="logout">Logout</a>
		</div>

	</nav>

	<div class="container">

		<div class="card">

			<h2>Pending Leave Requests</h2>

			<p>Review and approve employee leave applications.</p>

			<table>

				<tr>
					<th>ID</th>
					<th>User</th>
					<th>Leave Type</th>
					<th>Status</th>
					<th>Action</th>
				</tr>

				<%
				List<Leave> pendingLeaves = (List<Leave>) request.getAttribute("getPendingLeaves");

				if (pendingLeaves != null && !pendingLeaves.isEmpty()) {

					for (Leave leave : pendingLeaves) {
				%>

				<tr>

					<td><%=leave.getLeaveId()%></td>

					<td><%=leave.getUserId()%></td>

					<td><%=leave.getLeaveType()%></td>

					<td><%=leave.getStatus()%></td>

					<td>

						<form method="post" action="approveLeave" style="margin: 0;">

							<input type="hidden" name="leaveId"
								value="<%=leave.getLeaveId()%>">

							<button type="submit" class="btn approve-btn" name="action"
								value="approve">Approve</button>

							<button type="submit" class="btn reject-btn" name="action"
								value="reject">Reject</button>

						</form>

					</td>

				</tr>

				<%
				}

				} else {
				%>

				<tr>

					<td colspan="5" class="empty">No pending leave requests found.

					</td>

				</tr>

				<%
				}
				%>

			</table>

		</div>

	</div>

</body>
</html>
