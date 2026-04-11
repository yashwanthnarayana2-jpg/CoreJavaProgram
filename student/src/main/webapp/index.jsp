 <!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
     <link rel="Stylesheet" href="StyleSheet.css">
</head>
<body>
    <h1>Register Student</h1>
    <form action="StudentServlets" method="post">
        Name: <input type="text" name="name"><br><br>
        Email: <input type="email" name="email"><br><br>
        Course: <input type="text" name="course"><br><br>
        <input type="submit" value="Register" id="submit">
    </form>
</body>
</html>