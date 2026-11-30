<%-- 
    Document   : CadastroEndereco
    Created on : 12 de mar de 2026, 14:35:06
    Author     : 13062047631
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Enderecos</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Endereco</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EnderecoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoEndereco" value="${codigoEndereco}"/>
            <p><label>Endereco:</label> <input type="text" name="rua" value="${rua}" size="40" required/></p>
            <p><label>Numero:</label> <input type="number" name="numero" value="${numero}" size="40" required/></p>
            <p><label>Bairro:</label> <input type="text" name="bairro" value="${bairro}" size="40" required/></p>

            <p><label>Cidade:</label>
                <select name="cidadeEndereco">
                    <option value="" disabled selected>-- Selecionar Cidade --</option>
                    <c:forEach var="Cidade" items="${listaCidade}">
                        <c:choose>
                            <c:when test="${Cidade.codigoCidade eq cidadeEndereco}">
                                <option selected value="${Cidade.codigoCidade}">
                                    ${Cidade.nomeCidade}
                                </option>
                                </c:when>
                                <c:otherwise>
                            <option value="${Cidade.codigoCidade}">${Cidade.nomeCidade}</option>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </select>
        </p>
        <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
    </form>
    <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EnderecoControlador">
        <input type="submit" value="Cancelar" name="btnCancelar">
        <input type="hidden" name="opcao" value="cancelar">
    </form>
    <h2>${mensagem}</h2>

    <table border="1">
        <c:if test="${not empty listaEndereco}">
            <tr>
            <tr><th>Código</th><th>Rua</th><th>Número</th><th>Bairro</th><th>Cidade</th><th>Alterar</th><th>Excluir</th></tr>
        </tr>
    </c:if>

    <c:forEach var="Endereco" items="${listaEndereco}">
        <tr>
            <td>${Endereco.codigoEndereco}</td>
            <td>${Endereco.rua}</td>
            <td>${Endereco.numero}</td>
            <td>${Endereco.bairro}</td>
            <td>${Endereco.cidade.nomeCidade}</td>
            <td>
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EnderecoControlador">
                    <input type="hidden" name="opcao" value="enviarAlterar"/>
                    <input type="hidden" name="codigoEndereco" value="${Endereco.codigoEndereco}"/>
                    <input type="hidden" name="rua" value="${Endereco.rua}"/>
                    <input type="hidden" name="numero" value="${Endereco.numero}"/>
                    <input type="hidden" name="bairro" value="${Endereco.bairro}"/>
                    <input type="hidden" name="cidadeEndereco" value="${Endereco.cidade.codigoCidade}"/>
                    <button type="submit">Alterar</button>
                </form>
            </td>
            <td>
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/EnderecoControlador">
                    <input type="hidden" name="opcao" value="enviarExcluir"/>
                    <input type="hidden" name="codigoEndereco" value="${Endereco.codigoEndereco}"/>
                    <input type="hidden" name="rua" value="${Endereco.rua}"/>
                    <input type="hidden" name="numero" value="${Endereco.numero}"/>
                    <input type="hidden" name="bairro" value="${Endereco.bairro}"/>
                    <input type="hidden" name="cidadeEndereco" value="${Endereco.cidade.codigoCidade}"/>
                    <button type="submit">Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
