<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Formulário de Veículo</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; margin: 0; padding: 0; }
        .container { padding: 20px; max-width: 500px; margin: 0 auto; background: white; margin-top: 30px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="number"], input[type="date"], select { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        input[type="color"] { width: 100%; height: 40px; border: none; padding: 0; }
        button { background-color: #28a745; color: white; border: none; padding: 10px 15px; border-radius: 4px; cursor: pointer; }
        button:hover { background-color: #218838; }
    </style>
</head>
<body>
    <%@ include file="header.jsp" %>
    <div class="container">
        <h2>
            <c:if test="${vehicle != null}">Editar Veículo</c:if>
            <c:if test="${vehicle == null}">Novo Veículo</c:if>
        </h2>
        
        <form action="<c:if test='${vehicle != null}'>${pageContext.request.contextPath}/vehicles/update</c:if><c:if test='${vehicle == null}'>${pageContext.request.contextPath}/vehicles/insert</c:if>" method="post">
            
            <c:if test="${vehicle != null}">
                <input type="hidden" name="id" value="<c:out value='${vehicle.id}' />" />
            </c:if>

            <div class="form-group">
                <label for="model">Modelo (Input Text):</label>
                <input type="text" id="model" name="model" value="<c:out value='${vehicle.model}' />" required />
            </div>

            <div class="form-group">
                <label for="year">Ano de Fabricação (Input Number):</label>
                <input type="number" id="year" name="year" value="<c:out value='${vehicle.year}' />" required min="1900" max="2100" />
            </div>

            <div class="form-group">
                <label for="purchaseDate">Data de Compra (Input Date):</label>
                <input type="date" id="purchaseDate" name="purchaseDate" value="<c:out value='${vehicle.purchaseDate}' />" required />
            </div>

            <div class="form-group">
                <label for="color">Cor (Input Color):</label>
                <input type="color" id="color" name="color" value="<c:out value='${vehicle.color}' default='#000000' />" required />
            </div>

            <div class="form-group">
                <label for="companyId">Empresa (Select - Relacionamento):</label>
                <select id="companyId" name="companyId" required>
                    <option value="">Selecione a Empresa</option>
                    <c:forEach var="company" items="${listCompany}">
                        <option value="<c:out value='${company.id}' />" <c:if test="${company.id == vehicle.companyId}">selected</c:if>>
                            <c:out value="${company.name}" />
                        </option>
                    </c:forEach>
                </select>
            </div>

            <button type="submit">Salvar Veículo</button>
            <a href="${pageContext.request.contextPath}/vehicles" style="margin-left: 10px; text-decoration: none; color: #007bff;">Cancelar</a>
        </form>
    </div>
</body>
</html>
