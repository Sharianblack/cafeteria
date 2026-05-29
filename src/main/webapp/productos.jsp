<%--
  Created by IntelliJ IDEA.
  User: Sharianblack
  Date: 28/5/2026
  Time: 20:00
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
    <title>Inventario - Cafetería ITQ</title>
    <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>
</head>
<body class="bg-slate-900 text-slate-100 font-sans min-h-screen">

<nav class="bg-slate-800 border-b border-slate-700 px-6 py-4 flex justify-between items-center">
    <div class="flex items-center space-x-3">
        <span class="text-2xl font-black text-amber-500 tracking-wider">CAFETERÍA ITQ</span>
        <span class="bg-slate-700 text-xs px-2.5 py-1 rounded-full text-slate-300 font-medium">Dashboard</span>
    </div>
    <div class="flex items-center space-x-4">
        <span class="text-sm text-slate-400">Bienvenido, <strong class="text-amber-400">${sessionScope.usuario.username}</strong></span>
        <a href="${pageContext.request.contextPath}/logout"
           class="bg-red-500/10 hover:bg-red-500 border border-red-500/30 hover:border-red-500 text-red-400 hover:text-white px-4 py-2 rounded-xl text-sm font-semibold transition-all">
            Cerrar Sesión
        </a>
    </div>
</nav>

<main class="max-w-7xl mx-auto p-6 lg:p-8">
    <div class="flex flex-col sm:flex-row justify-between items-start sm:items-center mb-8 gap-4">
        <div>
            <h1 class="text-3xl font-extrabold text-white">Gestión de Inventario</h1>
            <p class="text-slate-400 mt-1">Lista maestra de productos registrados en el sistema.</p>
        </div>
        <a href="${pageContext.request.contextPath}/productos?accion=nuevo"
           class="bg-amber-500 hover:bg-amber-600 text-slate-950 px-5 py-3 rounded-xl font-bold shadow-lg shadow-amber-500/10 transition-all flex items-center space-x-2">
            <span>+ Nuevo Producto</span>
        </a>
    </div>

    <div class="bg-slate-800 border border-slate-700 rounded-2xl overflow-hidden shadow-xl">
        <div class="overflow-x-auto">
            <table class="w-full text-left border-collapse">
                <thead>
                <tr class="bg-slate-900/50 border-b border-slate-700 text-slate-400 text-xs font-semibold uppercase tracking-wider">
                    <th class="p-4">ID</th>
                    <th class="p-4">Descripción</th>
                    <th class="p-4">Precio</th>
                    <th class="p-4">Categoría</th>
                    <th class="p-4">Elaboración</th>
                    <th class="p-4 text-center">Estado</th>
                    <th class="p-4 text-center">Acciones</th>
                </tr>
                </thead>
                <tbody class="divide-y divide-slate-700/50 text-sm">
                <c:forEach var="p" items="${productos}">
                    <tr class="hover:bg-slate-700/30 transition-colors">
                        <td class="p-4 font-mono text-slate-500">${p.id}</td>
                        <td class="p-4 font-semibold text-white">${p.nombre}</td>
                        <td class="p-4 text-amber-400 font-medium">
                            <fmt:formatNumber value="${p.precio}" type="currency" currencySymbol="$" />
                        </td>
                        <td class="p-4">
                            <c:forEach var="cat" items="${categorias}">
                                <c:if test="${cat.id == p.idCategoria}">${cat.nombre}</c:if>
                            </c:forEach>
                        </td>
                        <td class="p-4 text-slate-400">
                            <fmt:formatDate value="${p.fechaElaboracion}" pattern="dd/MM/yyyy" />
                        </td>
                        <td class="p-4 text-center">
                            <c:choose>
                                <c:when test="${p.estado}">
                                    <span class="inline-flex px-2.5 py-1 text-xs font-semibold bg-emerald-500/10 text-emerald-400 border border-emerald-500/20 rounded-full">Activo</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="inline-flex px-2.5 py-1 text-xs font-semibold bg-rose-500/10 text-rose-400 border border-rose-500/20 rounded-full">Inactivo</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td class="p-4 text-center space-x-2">
                            <a href="${pageContext.request.contextPath}/productos?accion=editar&id=${p.id}"
                               class="inline-block bg-slate-700 hover:bg-slate-600 border border-slate-600 text-slate-200 px-3 py-1.5 rounded-lg text-xs font-semibold transition-colors">
                                Editar
                            </a>
                            <a href="${pageContext.request.contextPath}/productos?accion=eliminar&id=${p.id}"
                               onclick="return confirm('¿Seguro que quieres borrar este producto, mijo?')"
                               class="inline-block bg-rose-500/10 hover:bg-rose-600 border border-rose-500/20 hover:border-rose-600 text-rose-400 hover:text-white px-3 py-1.5 rounded-lg text-xs font-semibold transition-all">
                                Eliminar
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty productos}">
                    <tr>
                        <td colspan="7" class="p-8 text-center text-slate-500 font-medium">
                            No hay productos registrados en la cafetería.
                        </td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</main>

</body>
</html>