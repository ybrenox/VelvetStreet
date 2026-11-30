<%-- 
    Document   : CadastroMarca
    Created on : 30 de abr. de 2026, 15:08:21
    Author     : breno
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Marca</title>
    </head>
    <body>
        <jsp:include page="/menu.jsp"/>
        <h1>Marca</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoMarca" value="${codigoMarca}"/>

            <p>
                <label>Marca:</label>
                <input type="text" name="nomeMarca" value="${nomeMarca}" size="40" required/>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Cancelar" name="btnCancelar"/>
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaMarca}">
                <tr>
                    <th>Código</th>
                    <th>Nome Marca</th>
                    <th colspan="2">Ações</th>
                </tr> 
            </c:if>

            <c:forEach var="Marca" items="${listaMarca}">
                <tr>
                    <td>${Marca.codigoMarca}</td>
                    <td>${Marca.nomeMarca}</td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoMarca" value="${Marca.codigoMarca}"/>
                            <input type="hidden" name="nomeMarca" value="${Marca.nomeMarca}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoMarca" value="${Marca.codigoMarca}"/>
                            <input type="hidden" name="nomeMarca" value="${Marca.nomeMarca}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
