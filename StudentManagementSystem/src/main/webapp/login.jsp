<%@ page language="java" 
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>

<head>

<title>Login</title>


<style>

body{

    height:100vh;
    margin:0;
    display:flex;
    justify-content:center;
    align-items:center;
    font-family:Arial, sans-serif;
    background-color:#f2f2f2;

}


.login-box{

    width:350px;
    padding:30px;
    background:white;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;

}


h2{

    text-align:center;
    margin-bottom:25px;

}


label{

    display:block;
    margin-bottom:5px;

}


input{

    width:100%;
    padding:10px;
    margin-bottom:15px;
    box-sizing:border-box;

}


button{

    width:100%;
    padding:10px;
    background:#333;
    color:white;
    border:none;
    cursor:pointer;

}


button:hover{

    background:black;

}


</style>


</head>


<body>


<div class="login-box">


<h2>
Student Management System
</h2>


<form action="login" method="post">


<label>
Username :
</label>

<input type="text" name="username" required>



<label>
Password :
</label>

<input type="password" name="password" required>



<button type="submit">
Login
</button>


</form>


</div>


</body>


</html>