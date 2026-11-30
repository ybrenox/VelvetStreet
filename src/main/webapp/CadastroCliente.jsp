<%-- 
    Document   : CadastroCliente
    Created on : 30 de jun. de 2026, 11:27:54
    Author     : breno
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Clientes</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Cliente</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoCliente" value="${codigoCliente}"/>
            <p><label>Nome:</label> <input type="text" name="nomeCliente" value="${nomeCliente}" size="40" required/></p>
            <p><label>Cpf:</label> <input type="number" name="cpfCliente" value="${cpfCliente}" size="40" required/></p>
            <p><label>Email:</label> <input type="text" name="emailCliente" value="${emailCliente}" size="40" required/></p>
            <p><label>Telefone:</label> <input type="number" name="telefoneCliente" value="${telefoneCliente}" size="40" required/></p>
            <p><label>Data de nascimento:</label> <input type="date" name="nascimentoCliente" value="${nascimentoCliente}" size="40" required/></p>

            <p><label>endereco:</label>
                <select name="enderecoCliente">
                    <option value="" disabled selected>-- Selecionar endereco --</option>
                    <c:forEach var="endereco" items="${listaEndereco}">
                        <c:choose>
                            <c:when test="${endereco.codigoEndereco eq enderecoCliente}">
                                <option selected value="${endereco.codigoEndereco}">
                                    ${endereco.rua}, ${endereco.bairro}, ${endereco.numero}, ${endereco.cidade.nomeCidade} - ${endereco.cidade.uf}
                                </option>
                                </c:when>
                                <c:otherwise>
                            <option value="${endereco.codigoEndereco}">
                                ${endereco.rua}, ${endereco.bairro}, ${endereco.numero},  ${endereco.cidade.nomeCidade} - ${endereco.cidade.uf}
                            </option>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </select>
        </p>
        <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
    </form>
    <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
        <input type="submit" value="Cancelar" name="btnCancelar">
        <input type="hidden" name="opcao" value="cancelar">
    </form>
    <h2>${mensagem}</h2>

    <table border="1">
        <c:if test="${not empty listaCliente}">
            <tr>
            <tr><th>Código</th><th>Nome</th><th>Cpf</th><th>Email</th><th>Telefone</th><th>Nascimento</th><th>Endereço</th><th>Alterar</th><th>Excluir</th></tr>
        </tr>
    </c:if>

    <c:forEach var="Cliente" items="${listaCliente}">
        <tr>
            <td>${Cliente.codigoCliente}</td>
            <td>${Cliente.nomeCliente}</td>
            <td>${Cliente.cpfCliente}</td>
            <td>${Cliente.emailCliente}</td>
            <td>${Cliente.telefoneCliente}</td>
            <td>${Cliente.nascimentoFormatado}</td>
            <td>${Cliente.endereco.rua}, ${Cliente.endereco.bairro}, ${Cliente.endereco.numero}, ${Cliente.endereco.cidade.nomeCidade} - ${Cliente.endereco.cidade.uf}</td>
            <td>
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                    <input type="hidden" name="opcao" value="enviarAlterar"/>
                    <input type="hidden" name="codigoCliente" value="${Cliente.codigoCliente}"/>
                    <input type="hidden" name="nomeCliente" value="${Cliente.nomeCliente}"/>
                    <input type="hidden" name="cpfCliente" value="${Cliente.cpfCliente}"/>
                    <input type="hidden" name="emailCliente" value="${Cliente.emailCliente}"/>
                    <input type="hidden" name="telefoneCliente" value="${Cliente.telefoneCliente}"/>
                    <input type="hidden" name="nascimentoCliente" value="${Cliente.nascimentoCliente}"/>
                    <input type="hidden" name="enderecoCliente" value="${Cliente.endereco.codigoEndereco}"/>
                    <button type="submit">Alterar</button>
                </form>
            </td>
            <td>
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                    <input type="hidden" name="opcao" value="enviarExcluir"/>
                    <input type="hidden" name="codigoCliente" value="${Cliente.codigoCliente}"/>
                    <input type="hidden" name="nomeCliente" value="${Cliente.nomeCliente}"/>
                    <input type="hidden" name="cpfCliente" value="${Cliente.cpfCliente}"/>
                    <input type="hidden" name="emailCliente" value="${Cliente.emailCliente}"/>
                    <input type="hidden" name="telefoneCliente" value="${Cliente.telefoneCliente}"/>
                    <input type="hidden" name="nascimentoCliente" value="${Cliente.nascimentoCliente}"/>
                    <input type="hidden" name="enderecoCliente" value="${Cliente.endereco.codigoEndereco}"/>
                    <button type="submit">Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
