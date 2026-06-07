<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Controle de Veículos</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; margin: 0; padding: 0; }
        .container { padding: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 12px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #333; color: white; }
        .btn { padding: 8px 12px; text-decoration: none; border-radius: 4px; color: white; }
        .btn-add { background-color: #007bff; }
        .btn-edit { background-color: #ffc107; color: black; }
        .btn-delete { background-color: #dc3545; }
        .color-box { width: 20px; height: 20px; display: inline-block; border: 1px solid #000; vertical-align: middle; }
    </style>
</head>
<body>
    <%@ include file="header.jsp" %>
    <div class="container">
        <h2>Lista de Veículos</h2>
        <a href="${pageContext.request.contextPath}/vehicles/new" class="btn btn-add">Adicionar Novo Veículo</a>
        
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Modelo</th>
                    <th>Ano</th>
                    <th>Data Compra</th>
                    <th>Cor</th>
                    <th>Empresa</th>
                    <th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="vehicle" items="${listVehicle}">
                    <tr>
                        <td><c:out value="${vehicle.id}" /></td>
                        <td><c:out value="${vehicle.model}" /></td>
                        <td><c:out value="${vehicle.year}" /></td>
                        <td><c:out value="${vehicle.purchaseDate}" /></td>
                        <td>
                            <div class="color-box" style="background-color: <c:out value='${vehicle.color}' />;"></div>
                            <c:out value="${vehicle.color}" />
                        </td>
                        <td><c:out value="${vehicle.company.name}" /></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/vehicles/edit?id=<c:out value='${vehicle.id}' />" class="btn btn-edit">Editar</a>
                            <a href="${pageContext.request.contextPath}/vehicles/delete?id=<c:out value='${vehicle.id}' />" class="btn btn-delete" onclick="return confirm('Tem certeza que deseja excluir?');">Excluir</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>
