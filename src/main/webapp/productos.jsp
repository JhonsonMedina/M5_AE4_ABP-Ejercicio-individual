<%@ page import="java.util.List" %>
<%@ page import="model.Productos" %>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"/>
    <title>Productos</title>
</head>
<body>
<h2>Lista de productos</h2>

 <p><a href="index.jsp">Volver</a></p>

 <%
     List<Productos> productos = (List<Productos>) request.getAttribute("productos");
     if (productos == null || productos.isEmpty()) {
 %>
 <p>No hay productos.</p>
 <%
     } else {
 %>
 <table border="1" cellpadding="6">
     <tr>
         <th>ID</th>
         <th>Nombre</th>
         <th>Precio</th>
         <th>Descripción</th>
         <th>Acciones</th>
     </tr>
     <%
         for (Productos p : productos) {
     %>
     <tr>
         <td><%= p.getId() %></td>
         <td><%= p.getNombre() %></td>
         <td><%= p.getPrecio() %></td>
         <td><%= p.getDescripcion() %></td>
         <td>
            <form action="productos" method="post">
                <input type="hidden" name="id" value="<%= p.getId() %>"/>
                <input type="hidden" name="action" value="eliminar"/>
                <input type="submit" value="Eliminar" onclick="return confirm('¿Está seguro de que desea eliminar este producto?');"/>
            </form>
         </td>
     </tr>
     <%
         }
     %>
 </table>
 <%
     }
 %>
 </body>
 </html>
