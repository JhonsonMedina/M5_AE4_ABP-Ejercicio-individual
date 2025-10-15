<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"/>
    <title>Inicio</title>
</head>
<body>
<h2>Gestión de Productos (JDBC)</h2>

<p><a href="productos">Ver productos</a></p>

<h3>Agregar productos</h3>


<form action="productos" method="post">
    <input type="hidden" name="action" value="agregar"/>
    <label>Nombre: <input type="text" name="nombre" required></label><br/>
    <label>Precio: <input type="text" name="precio" required></label><br/>
    <label>Descripcion: <input type="text" name="descripcion" required></label><br/>
    <button type="submit">Guardar</button>
</form>
</body>
</html>