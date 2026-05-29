<%--
  Created by IntelliJ IDEA.
  User: Sharianblack
  Date: 28/5/2026
  Time: 20:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- Cabeceras oficiales y modernas de Jakarta JSTL 3.0 --%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>${producto.id > 0 ? "Editar" : "Nuevo"} Producto - ITQ</title>
  <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>
</head>
<body class="bg-slate-900 text-slate-100 min-h-screen flex items-center justify-center p-4">

<div class="bg-slate-800 p-8 rounded-2xl shadow-2xl w-full max-w-lg border border-slate-700">
  <h2 class="text-2xl font-black text-white mb-2">
    ${producto.id > 0 ? "Modificar" : "Registrar"} Producto
  </h2>
  <p class="text-sm text-slate-400 mb-6">Completa la ficha técnica para el inventario de la cafetería.</p>

  <form action="${pageContext.request.contextPath}/productos" method="post" class="space-y-5">
    <input type="hidden" name="id" value="${producto.id}">

    <div>
      <label class="block text-slate-300 text-sm font-medium mb-2">Nombre del Producto / Descripción</label>
      <input type="text" name="nombre" value="${producto.nombre}" required placeholder="Ej. Capuccino Grande"
             class="w-full px-4 py-2.5 bg-slate-900 border border-slate-700 rounded-xl text-white focus:outline-none focus:border-amber-500 transition-colors">
    </div>

    <div class="grid grid-cols-2 gap-4">
      <div>
        <label class="block text-slate-300 text-sm font-medium mb-2">Precio ($)</label>
        <input type="number" step="0.01" name="precio" value="${producto.precio}" required placeholder="0.00"
               class="w-full px-4 py-2.5 bg-slate-900 border border-slate-700 rounded-xl text-white focus:outline-none focus:border-amber-500 transition-colors">
      </div>
      <div>
        <label class="block text-slate-300 text-sm font-medium mb-2">Categoría</label>
        <select name="id_categoria" required
                class="w-full px-4 py-2.5 bg-slate-900 border border-slate-700 rounded-xl text-white focus:outline-none focus:border-amber-500 transition-colors">
          <c:forEach var="cat" items="${categorias}">
            <option value="${cat.id}" ${cat.id == producto.idCategoria ? 'selected' : ''}>
                ${cat.nombre}
            </option>
          </c:forEach>
        </select>
      </div>
    </div>

    <div>
      <label class="block text-slate-300 text-sm font-medium mb-2">Fecha de Elaboración</label>
      <fmt:formatDate var="fechaFormateada" value="${producto.fechaElaboracion}" pattern="yyyy-MM-dd" />
      <input type="date" name="fecha_elaboracion" value="${fechaFormateada}" required
             class="w-full px-4 py-2.5 bg-slate-900 border border-slate-700 rounded-xl text-white focus:outline-none focus:border-amber-500 transition-colors">
    </div>

    <div class="flex items-center p-3 bg-slate-900/50 border border-slate-700 rounded-xl">
      <input type="checkbox" id="estado" name="estado" value="true"
             class="w-4 h-4 text-amber-500 bg-slate-900 border-slate-700 rounded-sm focus:ring-amber-500 focus:ring-2"
      ${producto.id == 0 || producto.estado ? 'checked' : ''}>
      <label for="estado" class="ml-3 text-sm font-medium text-slate-300 select-none">
        Producto Disponible para la venta (Estado Activo)
      </label>
    </div>

    <div class="flex justify-end space-x-3 pt-4 border-t border-slate-700">
      <a href="${pageContext.request.contextPath}/productos"
         class="bg-slate-700 hover:bg-slate-600 text-slate-200 px-5 py-2.5 rounded-xl font-bold text-sm transition-colors">
        Cancelar
      </a>
      <button type="submit"
              class="bg-amber-500 hover:bg-amber-600 text-slate-950 px-5 py-2.5 rounded-xl font-bold text-sm shadow-lg shadow-amber-500/10 transition-all">
        Guardar Cambios
      </button>
    </div>
  </form>
</div>

</body>
</html>