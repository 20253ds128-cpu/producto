<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="es" data-bs-theme="dark">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Consulta de Productos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>

<div class="container mt-5">

    <!-- Bloque de Alertas -->
    <c:if test="${not empty mensajeExito}">
        <div class="alert alert-success alert-dismissible fade show" role="alert" >
            <strong>¡Éxito!</strong> ${mensajeExito}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <c:if test="${not empty mensajeError}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            <strong>¡Error!</strong> ${mensajeError}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <!-- Encabezado -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h2>Panel de productos</h2>
            <p class="text-muted mb-0">Datos recuperados en tiempo real desde la nube de Oracle.</p>
        </div>
        <a href="registroProducto.jsp" class="btn btn-primary">+  Nuevo producto</a>
    </div>

    <!-- Tabla con JSTL -->
    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-striped table-hover mb-0">
                <thead class="table-dark">
                <tr>
                    <th class="text-center">ID</th>
                    <th>Nombre</th>
                    <th>Precio</th>
                    <th class="text-center">Stock</th>
                    <th class="text-center">Acciones</th> <!-- Nueva Columna -->
                </tr>
                </thead>
                <tbody>
                <c:forEach var="prod" items="${listaProductos}">
                    <tr>
                        <td class="text-center fw-bold">${prod.id}</td>
                        <td>${prod.nombre}</td>
                        <td>${prod.precio}</td>
                        <td class="text-center">
                            <span class="badge ${prod.stock > 10 ? 'bg-success' : 'bg-warning text-dark'}">
                                ${prod.stock}
                            </span>
                        </td>
                        <!-- Botón de Eliminar pasando id y action en la URL -->
                        <td class="text-center">
                            <a class="btn btn-danger btn-sm" href="ProductoServlet?action=eliminar&id=${prod.id}" onclick="return confirm('¿Estás seguro de eliminar este registro?');">
                                Eliminar
                            </a>
                        </td>
                    </tr>
                </c:forEach>

                <c:if test="${empty listaProductos}">
                    <tr>
                        <td colspan="4" class="text-center text-muted py-4">
                            No hay productos registrados en la base de datos.
                        </td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>