<%--
  Created by IntelliJ IDEA.
  User: Sharianblack
  Date: 28/5/2026
  Time: 19:51
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Cafetería ITQ - Login</title>
    <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>
</head>
<body class="bg-slate-900 flex items-center justify-center h-screen">

<div class="bg-slate-800 p-8 rounded-2xl shadow-2xl w-full max-w-md border border-slate-700">
    <div class="text-center mb-8">
        <h1 class="text-3xl font-extrabold text-amber-500 tracking-wide">Cafetería ITQ</h1>
        <p class="text-slate-400 mt-2 text-sm">Control de Inventario y Sesión</p>
    </div>

    <c:if test="${not empty error}">
        <div class="bg-red-500/20 border border-red-500 text-red-300 px-4 py-3 rounded-xl mb-6 text-sm text-center">
                ${error}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post" class="space-y-6">
        <div>
            <label class="block text-slate-300 text-sm font-medium mb-2">Usuario</label>
            <input type="text" name="username" required placeholder="admin"
                   class="w-full px-4 py-3 bg-slate-900 border border-slate-700 rounded-xl text-white focus:outline-none focus:border-amber-500 transition-colors">
        </div>

        <div>
            <label class="block text-slate-300 text-sm font-medium mb-2">Contraseña</label>
            <input type="password" name="password" required placeholder="••••••••"
                   class="w-full px-4 py-3 bg-slate-900 border border-slate-700 rounded-xl text-white focus:outline-none focus:border-amber-500 transition-colors">
        </div>

        <button type="submit"
                class="w-full bg-amber-500 hover:bg-amber-600 text-slate-950 font-bold py-3 px-4 rounded-xl shadow-lg shadow-amber-500/20 transition-all active:scale-[0.98]">
            Ingresar al Sistema
        </button>
    </form>
</div>

</body>
</html>