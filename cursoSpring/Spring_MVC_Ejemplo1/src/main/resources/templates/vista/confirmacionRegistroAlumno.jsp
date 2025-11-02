<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
    
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="/functions" prefix="f" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Confirmacion de Registro</title>
</head>
<body>
	El alumno con nombre ${elAlumno.nombre}, 
	apellido ${elAlumno.apellido},
	edad ${elAlumno.edad},
	email ${elAlumno.email}
	y Codigo Postal ${elAlumno.codigoPostal}
	se ha registrado correctamente.
	<br>
	La asignatura escogida es: ${elAlumno.optativa}
	<br>
	La ciudad donde iniciara los estudios el alumno es: ${elAlumno.ciudadEstudios }
	<br>
	Los idiomas escogidos por el alumno son: ${elAlumno.idiomasAlumno }
</body>
</html>