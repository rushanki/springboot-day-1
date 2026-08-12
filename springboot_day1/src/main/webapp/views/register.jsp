<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2 style="color:red">Student Registration Form</h2>
<form action="reg">
<label for="rn">Enter rollno</label>
<input type="number"id="rn" name="rollno"><br>
<label for="nm">Enter name</label>
<input type="text"id="nm" name="name"><br>
<label for="age">Enter age</label>
<input typr="number"id="age" name="age"><br>
<label for="un">Enter Username</label>
<input typr="text"id="un" name="username"><br>
<label for="p">Enter password</label>
<input typr="text"id="p" name="password"><br>
<button action="submit">Register</button>
</form>
</body>
</html>