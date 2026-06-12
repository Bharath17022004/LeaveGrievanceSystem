<div class="container">

	<style>
body {
	margin: 0;
	padding: 0;
	font-family: Arial, sans-serif;
	background: linear-gradient(135deg, #4facfe, #00f2fe);
	display: flex;
	justify-content: center;
	align-items: center;
	min-height: 100vh;
}

.container {
	width: 90%;
	max-width: 400px;
	background: white;
	padding: 30px;
	border-radius: 12px;
	box-shadow: 0px 4px 15px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	margin-bottom: 20px;
	color: #333;
}

label {
	display: block;
	margin-top: 10px;
	margin-bottom: 5px;
	font-weight: bold;
}

input {
	width: 100%;
	padding: 12px;
	margin-bottom: 15px;
	border: 1px solid #ccc;
	border-radius: 6px;
	box-sizing: border-box;
	font-size: 14px;
}

input:focus {
	outline: none;
	border-color: #007bff;
}

button {
	width: 100%;
	padding: 12px;
	border: none;
	border-radius: 6px;
	background: #007bff;
	color: white;
	font-size: 16px;
	cursor: pointer;
}

button:hover {
	background: #0056b3;
}

.error {
	color: red;
	text-align: center;
	margin-bottom: 15px;
	font-size: 14px;
}

a {
	text-decoration: none;
	color: #007bff;
}

a:hover {
	text-decoration: underline;
}

/* Mobile responsiveness */
@media ( max-width :480px) {
	.container {
		padding: 20px;
		width: 95%;
	}
	h2 {
		font-size: 22px;
	}
	input, button {
		font-size: 14px;
		padding: 10px;
	}
}
</style>
	<h2>Login</h2>

	<% 
        String error = (String) request.getAttribute("ERROR");
        if(error != null){
    %>

	<div class="error">
		<%= error %>
	</div>

	<% } %>

	<form action="login" method="post">


		<label>Email</label> <input type="email" name="email"
			placeholder="Enter email" required> <label>Password</label> <input
			type="password" name="password" placeholder="Enter password" required>

		<button type="submit">Login</button>


	</form>

</div>