<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div style="background-color: #333; color: white; padding: 15px; display: flex; justify-content: space-between; align-items: center;">
    <div>
        <h2 style="margin: 0;">CRUD Manager</h2>
    </div>
    <div>
        <a href="${pageContext.request.contextPath}/" style="color: white; text-decoration: none; margin-right: 15px;">Início</a>
        <a href="${pageContext.request.contextPath}/vehicles" style="color: white; text-decoration: none; margin-right: 15px;">Controle de Veículos</a>
        
        <% if (session.getAttribute("user") != null) { %>
            <span style="margin-right: 15px;">Olá, ${user.username}</span>
            <a href="${pageContext.request.contextPath}/logout" style="color: #ff4c4c; text-decoration: none;">Sair</a>
        <% } else { %>
            <a href="${pageContext.request.contextPath}/login" style="color: white; text-decoration: none;">Login</a>
        <% } %>
    </div>
</div>
