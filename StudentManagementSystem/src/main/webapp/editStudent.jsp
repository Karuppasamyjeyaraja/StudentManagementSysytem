<%@ page import="com.sms.model.Student" %>

<%
Student student = (Student) request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
</head>
<body>

<h2>Edit Student</h2>

<form action="updateStudent" method="post">

    <!-- Hidden field -->
    <input type="hidden" name="studentId"
           value="<%= student.getStudentId() %>">

    Name :
    <input type="text" name="name"
           value="<%= student.getName() %>">
    <br><br>

    Email :
    <input type="email" name="email"
           value="<%= student.getEmail() %>">
    <br><br>

    Phone :
    <input type="text" name="phone"
           value="<%= student.getPhone() %>">
    <br><br>

    Course :
    <input type="text" name="course"
           value="<%= student.getCourse() %>">
    <br><br>

    Marks :
    <input type="number" step="0.01" name="marks"
           value="<%= student.getMarks() %>">
    <br><br>

    <input type="submit" value="Update Student">

</form>

</body>
</html>