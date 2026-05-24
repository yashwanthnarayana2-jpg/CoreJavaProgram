<!DOCTYPE html>
<html>
<head>
<title>Student Registration</title>
<link rel="stylesheet" href="StyleSheet.css">
</head>
<body>
	<h1>Register Student</h1>
	<form action="students" method="post"  >
		Name: <input type="text" name="name" id="n1" onblur="Validate()">
		<span id="nerror"></span><br>
		<br> Email: <input type="email" name="email" id="e1"><br>
		<br> Course: <input type="text" name="course" id="c1"><br>
		<br> <input type="submit" value="Register" id="submit">
	</form>
	<script>
function Validate(){
let name=document.getElementById("n1").value;
let error=document.getElementById("nerror");
if(name==""){
error.innerHtml="please fill the name";
return false;
}
else{
error.innerhtml="";
}
return true;
}
</script>
</body>
</html>