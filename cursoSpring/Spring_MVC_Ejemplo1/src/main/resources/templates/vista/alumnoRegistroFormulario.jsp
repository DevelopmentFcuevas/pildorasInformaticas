<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<form:form action="procesarFormulario" modelAttribute="elAlumno">
		Nombre:<form:input path="nombre"/>
		<form:errors path="nombre" style="color:red"></form:errors>
		<br>
		<br>
		<br>
		Apellido:<form:input path="apellido"/>
		<br>
		<br>
		<br>
		Edad:<form:input path="edad"/>
		<form:errors path="edad" style="color:red"></form:errors>
		<br>
		<br>
		<br>
		Email:<form:input path="email"/>
		<form:errors path="email" style="color:red"></form:errors>
		<br>
		<br>
		<br>
		Codigo Postal:<form:input path="codigoPostal"/>
		<form:errors path="codigoPostal" style="color:red"></form:errors>
		<br>
		<br>
		<br>
		Asignaturas optativas:
		<form:select path="optativa" multiple="true">
			<form:option value="Diseño">Diseño</form:option>
			<form:option value="Karate">Karate</form:option>
			<form:option value="Comercio">Comercio</form:option>
			<form:option value="Danza">Danza</form:option>
		</form:select>
		<br>
		<br>
		<br>
		Barcelona<form:radiobutton path="ciudadEstudios" value="barcelona"/>
		Marid<form:radiobutton path="ciudadEstudios" value="madrid"/>
		Bilbalo<form:radiobutton path="ciudadEstudios" value="bilbao"/>
		Valencia<form:radiobutton path="ciudadEstudios" value="valencia"/>
		<br>
		<br>
		<br>
		Ingles<form:checkbox path="idiomasAlumno" value="ingles"/>
		Frances<form:checkbox path="idiomasAlumno" value="frances"/>
		Aleman<form:checkbox path="idiomasAlumno" value="aleman"/>
		Chino<form:checkbox path="idiomasAlumno" value="chino"/>
		
		<input type="submit" value="Enviar">
	</form:form>
</body>
</html>