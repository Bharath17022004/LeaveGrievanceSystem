<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.LeaveGrievanceSystem.Model.Leave"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Leave History</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: #f5f7fa;
}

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
}

.nav-links a:hover {
	color: #3498db;
}

.container-box {
	margin-top: 40px;
	background: white;
	padding: 30px;
	border-radius: 15px;
	box-shadow: 0 4px 12px rgba(0, 0, 0, .1);
}
</style>

</head>
<body>

	<nav class="navbar">

		<div class="logo">LeaveGrievanceSystem</div>

		<div class="nav-links">
			<a href="dashboard">Home</a> <a href="applyLeave.jsp">Apply Leave</a>
			<a href="leavehistory">History</a> <a href="grievance.jsp">Grievance</a>
			<a href="logout">Logout</a>
		</div>

	</nav>

	<div class="container">

		<div class="container-box">

			<h2 class="mb-4">Leave History</h2>

			<table class="table table-bordered table-hover">

				<thead class="table-dark">
					<tr>
						<th>ID</th>
						<th>Leave Type</th>
						<th>From Date</th>
						<th>To Date</th>
						<th>Status</th>
					</tr>
				</thead>

				<tbody>

					<%
                List<Leave> leaves =
                    (List<Leave>) request.getAttribute("leaves");

                if (leaves != null && !leaves.isEmpty()) {
                	
                		
                	
                	
						
                    for (Leave leave : leaves) {
                %>

					<tr>
						<td><%= leave.getLeaveId() %></td>
						<td><%= leave.getLeaveType() %></td>
						<td><%= leave.getFromDate() %></td>
						<td><%= leave.getToDate() %></td>

						<td>
							<%
                            String status = leave.getStatus();

                            if ("Approved".equalsIgnoreCase(status)) {
                            %> <span class="badge bg-success"> <%= status %>
						</span> <%
                            } else if ("Pending".equalsIgnoreCase(status)) {
                            %> <span class="badge bg-warning text-dark">
								<%= status %>
						</span> <%
                            } else if ("Rejected".equalsIgnoreCase(status)) {
                            %> <span class="badge bg-danger"> <%= status %>
						</span> <%
                            } else {
                            %> <span class="badge bg-secondary">
								<%= status %>
						</span> <%
                            }
                            %>

						</td>
					</tr>

					<%
                    }
                } else {
                %>

					<tr>
						<td colspan="5" class="text-center">No leave records found</td>
					</tr>

					<%
                }
                %>

				</tbody>

			</table>

		</div>

	</div>

</body>
</html>