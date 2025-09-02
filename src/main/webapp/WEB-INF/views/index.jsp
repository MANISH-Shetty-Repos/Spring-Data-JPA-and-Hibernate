<%@ page language="java" contentType="text/html; charset-UTF-8"  pageEncoding="utf-8" %>
<!Doctype html>
<html>
<head>
    <title>
        view page
    </title>
</head>
<body>
welcome to my project

<form action="addAlien" method="post">
    Enter your id <input type="text" name="aid"><br>
    Enter your name <input type="text" name="aname"><br>
    <input type="submit">
</form>

<hr>
<br>

<form action="getAlien" method="get">
    Enter your id <input type="text" name="aid"><br>
    <input type="submit">
</form>
<hr>

<br>
<form action="remveAlien" method="post">
    Enter your id to remove <input type="text" name="aid"><br>
    <input type="submit">
</form>

<hr>

<br>
<form action="updateAlien" method="get">
    Enter your id to update the name <input type="text" name="aid"><br>
    Enter the updating name <input type="text" name="aname"><br>
    <input type="submit">
</form>

</body>
</html>