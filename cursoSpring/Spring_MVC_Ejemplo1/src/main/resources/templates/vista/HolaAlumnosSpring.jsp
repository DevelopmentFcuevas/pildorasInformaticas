<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="ISO-8859-1">
		<title>Insert title here</title>
		<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/recursos/estilos/miEstilo.css">
	</head>
<body>
<br>
Hola ${param.nombreAlumno} Bienvenido al curso de spring

<p>
<br>
<h2>Atencion a todos</h2>
${mensajeClaro}
</p>

<img alt="" src="${pageContext.request.contextPath}/recursos/imgs/casa.jpg">
</body>
</html>