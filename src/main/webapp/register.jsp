<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Register | Leave & Grievance Management System</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial, sans-serif;
}

body {
	min-height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
	background: linear-gradient(135deg, #4facfe, #00c6ff);
	padding: 20px;
}

.container {
	width: 100%;
	max-width: 420px;
	background: white;
	border-radius: 18px;
	padding: 35px;
	box-shadow: 0 12px 30px rgba(0, 0, 0, .18);
}

.project-name {
	text-align: center;
	color: #2c3e50;
	font-size: 26px;
	font-weight: bold;
	margin-bottom: 8px;
}

.subtitle {
	text-align: center;
	color: #6c757d;
	font-size: 14px;
	margin-bottom: 30px;
}

h2 {
	text-align: center;
	color: #333;
	margin-bottom: 25px;
}

.input-group {
	margin-bottom: 18px;
}

input {
	width: 100%;
	padding: 13px 14px;
	border: 1px solid #dcdcdc;
	border-radius: 10px;
	font-size: 14px;
	outline: none;
	transition: all .3s ease;
}

input:focus {
	border-color: #4facfe;
	box-shadow: 0 0 0 4px rgba(79, 172, 254, .15);
}

button {
	width: 100%;
	padding: 13px;
	border: none;
	border-radius: 10px;
	background: #3498db;
	color: white;
	font-size: 16px;
	font-weight: bold;
	cursor: pointer;
	transition: .3s ease;
}

button:hover {
	background: #2980b9;
	transform: translateY(-2px);
}

.link {
	text-align: center;
	margin-top: 20px;
	color: #555;
}

.link a {
	color: #3498db;
	text-decoration: none;
	font-weight: bold;
}

.link a:hover {
	text-decoration: underline;
}

.footer {
	margin-top: 25px;
	text-align: center;
	font-size: 12px;
	color: #999;
}

@media ( max-width :500px) {
	.container {
		padding: 25px;
	}
	.project-name {
		font-size: 22px;
	}
	h2 {
		font-size: 22px;
	}
}
</style>

</head>

<body>

	<div class="container">


		<div class="project-name">Leave & Grievance Management System</div>

		<div class="subtitle">Employee Self-Service Portal</div>

		<h2>Create Account</h2>

		<form action="register" method="post">

			<div class="input-group">
				<input type="text" name="name" placeholder="Enter Name" required>
			</div>

			<div class="input-group">
				<input type="email" name="email" placeholder="Enter Email" required>
			</div>

			<div class="input-group">
				<input type="password" name="password" placeholder="Enter Password"
					required>
			</div>

			<button type="submit">Register</button>

		</form>

		<div class="link">
			Already have an account? <a href="login.jsp">Login</a>
		</div>

		<div class="footer">© 2026 Leave & Grievance Management System</div>


	</div>

</body>
</html>
