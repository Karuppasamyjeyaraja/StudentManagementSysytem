<%@ page language="java" 
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.sms.model.Student" %>


<!DOCTYPE html>
<html>

<head>

<title>Student List</title>

<style>

body{
    font-family: Arial;
}

.container{
    width:100%;
    padding:20px;
    box-sizing:border-box;
}


table{
    width:100%;
    border-collapse:collapse;
}


th,td{
    border:1px solid black;
    padding:12px;
    text-align:center;
}


th{
    background-color:#333;
    color:white;
}


.edit{
    color:green;
}


.delete{
    color:red;
}

</style>

</head>


<body>


<div class="container">


<h2>Student List</h2>


<table>


<tr>

<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Phone</th>
<th>Course</th>
<th>Marks</th>
<th>Edit</th>
<th>Delete</th>

</tr>


<%

List<Student> students =
(List<Student>) request.getAttribute("students");


if(students != null)
{

    for(Student student : students)
    {

%>


<tr>


<td>
<%= student.getStudentId() %>
</td>


<td>
<%= student.getName() %>
</td>


<td>
<%= student.getEmail() %>
</td>


<td>
<%= student.getPhone() %>
</td>


<td>
<%= student.getCourse() %>
</td>


<td>
<%= student.getMarks() %>
</td>



<td>

<a class="edit" 
href="editStudent?id=<%=student.getStudentId()%>">

Edit

</a>

</td>



<td>

<a class="delete"
href="deleteStudent?id=<%=student.getStudentId()%>">

Delete

</a>

</td>


</tr>


<%

    }

}

%>


</table>


</div>


</body>

</html>