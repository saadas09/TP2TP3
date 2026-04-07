<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<h2>Reservation</h2>

<form action="Creereservation" method="post">

    Nom: <input type="text" name="nom"><br>
    Prenom: <input type="text" name="prenom"><br>
    Telephone: <input type="text" name="tel"><br>
    Email: <input type="text" name="email"><br>

    Type:
    <select name="type">
        <option value="Single">Single</option>
        <option value="vip">vip</option>
    </select><br>

    Prix: <input type="text" name="prix"><br>

    Vue:
    <select name="vue">
        <option value="mer">mer</option>
        <option value="jardin">jardin</option>
    </select><br>

    <input type="submit" value="Reserver">

</form>

</body>
</html>