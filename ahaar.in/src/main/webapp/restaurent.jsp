<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, ahaar.in.Models.RestaurentPojo"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AHAAR</title>

<!-- Google Font -->
<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@600&display=swap"
	rel="stylesheet">

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

body {
	background-color: #f8f9fa;
}

header {
	background-color: #1d3557;
	color: white;
	padding: 15px 30px;
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.header-title {
	font-size: 28px;
	font-family: 'Poppins', sans-serif;
	letter-spacing: 1px;
}

.btn button {
	background-color: white;
	color: #1d3557;
	border: none;
	padding: 8px 16px;
	margin-left: 10px;
	border-radius: 4px;
	cursor: pointer;
	font-weight: bold;
	transition: background-color 0.3s, color 0.3s;
}

.btn button:hover {
	background-color: #457b9d;
	color: white;
}

main {
	padding: 40px;
}

h2 {
	text-align: center;
	margin-bottom: 30px;
	color: #1d3557;
}

.cards-container {
	display: flex;
	flex-wrap: wrap;
	gap: 30px;
	justify-content: center;
}

.card {
	width: 250px;
	background-color: white;
	border-radius: 10px;
	overflow: hidden;
	box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
	transition: transform 0.3s ease, background-color 0.3s ease;
}

.card:hover {
	background-color: #f1faff;
	transform: translateY(-8px);
	box-shadow: 0 8px 16px rgba(0, 0, 0, 0.15);
}

.card img {
	width: 100%;
	height: 160px;
	object-fit: cover;
}

.card-details {
	padding: 15px;
	text-align: center;
}

.card-details h3 {
	margin-bottom: 10px;
	font-size: 18px;
	color: #1d3557;
}

.card-details p {
	margin: 5px 0;
	color: #555;
	font-size: 14px;
}

footer {
	margin-top: 40px;
	background-color: #eaeaea;
	padding: 15px;
	text-align: center;
	font-size: 14px;
	color: #333;
}
</style>
</head>
<body>

	<header>
		<div class="header-title">Ahaar</div>
		<div class="btn">
			<button onclick="location.href='signup.html'">Signup</button>
			<button onclick="location.href='login.html'">Login</button>
		</div>
	</header>

	<main>
		<h2>WELCOME TO AHAAR</h2>

		<div class="cards-container">
			<%
			List<RestaurentPojo> list = (List<RestaurentPojo>) request.getAttribute("list");
			if (list != null && !list.isEmpty()) {
				for (RestaurentPojo res : list) {
			%>
			<a href="menu.jsp?id=<%=res.getRestaurentId()%>" style="text-decoration: none;">
				<div class="card">
					<img src="<%=res.getImagePath()%>" alt="Restaurant Image">

					<div class="card-details">
						<h3><%=res.getRestaurentName()%></h3>
						<p>
							Rating:
							<%=res.getRating()%>
							★
						</p>
						<p>
							Cuisine:
							<%=res.getCusineType()%></p>
						<p>
							ETA:
							<%=res.getEta()%>
							mins
						</p>
					</div>
				</div>
			</a>
			<%
			}
			} else {
			%>
			<p style="text-align: center; font-size: 16px;">No restaurants
				available at the moment.</p>
			<%
			}
			%>
		</div>
	</main>

	<footer>
		<span>Email: theahaar@gmail.com</span> | <span>Phone:
			+91-8978386563</span>
	</footer>

</body>
</html>
