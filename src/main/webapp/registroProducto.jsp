<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es" data-bs-theme="dark">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registro de Productos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-5" style="max-width: 550px;">
    <div class="card shadow">
        <div class="card-header bg-primary text-white text-center">
            <h4 class="mb-0">Registro de Producto</h4>
            <small>Oracle Autonomous Database + Wallet</small>
        </div>
        <div class="card-body p-4">

            <form action="ProductoServlet" method="post">

                <div class="mb-3">
                    <label class="form-label">Nombre:</label>
                    <input class="form-control" type="text" name="txtNombre" placeholder="Ej: Teclado" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Precio:</label>
                    <input class="form-control" type="number" step="0.01" min="0" name="txtPrecio" placeholder="200.99" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Stock:</label>
                    <input class="form-control" type="number" min="0" name="txtStock" placeholder="20" required>
                </div>

                <div class="d-grid gap-2">
                    <button type="submit" class="btn btn-success">Guardar Producto</button>
                    <a href="ProductoServlet" class="btn btn-outline-secondary">Ver Listado</a>
                </div>
            </form>

        </div>
    </div>
</div>

</body>
</html>
