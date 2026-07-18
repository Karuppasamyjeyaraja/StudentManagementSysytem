<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
String username = (String) session.getAttribute("username");

if (username == null) {
	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f4f4f4;
}

.container {
	width: 450px;
	margin: 50px auto;
	background: white;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0px 0px 10px gray;
}

h2 {
	text-align: center;
	color: blue;
}

table {
	width: 100%;
}

input[type=text], input[type=email], input[type=number] {
	width: 100%;
	padding: 8px;
}

input[type=submit] {
	width: 100%;
	padding: 10px;
	background: green;
	color: white;
	border: none;
	font-size: 16px;
	cursor: pointer;
}

input[type=submit]:hover {
	background: darkgreen;
}

a {
	text-decoration: none;
}
</style>

</head>
<body>

<div class="container">

<h2>Add Student</h2>

<form action="addStudent" method="post">

<table>

<tr>
<td>Name</td>
<td><input type="text" name="name" required></td>
</tr>

<tr>
<td>Email</td>
<td><input type="email" name="email" required></td>
</tr>

<tr>
<td>Phone</td>
<td><input type="text" name="phone" required></td>
</tr>

<tr>
<td>Course</td>
<td><input type="text" name="course" required></td>
</tr>

<tr>
<td>Marks</td>
<td><input type="number" step="0.01" name="marks" required></td>
</tr>

<tr>
<td colspan="2">
<input type="submit" value="Add Student">
</td>
</tr>

</table>

</form>

<br>

<center>
<a href="dashboard.jsp">⬅ Back to Dashboard</a>
</center>

</div>

</body>
</html>