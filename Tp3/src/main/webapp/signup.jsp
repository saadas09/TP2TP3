<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sign up</title>
</head>
<body>
<h2>Signup</h2>

<form action="Signup" method="post">
    Username: <input type="text" name="username"><br>
    Password: <input type="password" name="password"><br>

    <input type="submit" value="Sign Up">
</form>

<p style="color:red;">${message}</p>
</body>
</html>