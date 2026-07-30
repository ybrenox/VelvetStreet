<%-- 
    Document   : CadastroFornecedor
    Created on : 30 de abr. de 2026, 14:45:07
    Author     : breno
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Fornecedor</title>
    </head>
    <body>
        <jsp:include page="/menu.jsp"/>
        <h1>Fornecedor</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoFornecedor" value="${codigoFornecedor}"/>

            <p>
                <label>Fornecedor:</label>
                <input type="text" name="nomeFornecedor" value="${nomeFornecedor}" size="40" required/>
            </p>

            <p>
                <label>Telefone Fornecedor:</label>
                <input type="text" name="telefoneFornecedor" value="${telefoneFornecedor}" size="40" required/>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Cancelar" name="btnCancelar"/>
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaFornecedor}">
                <tr>
                    <th>Código</th>
                    <th>Fornecedor</th>
                    <th>Telefone</th>
                    <th colspan="2">Ações</th>
                </tr> 
            </c:if>

            <c:forEach var="Fornecedor" items="${listaFornecedor}">
                <tr>
                    <td>${Fornecedor.codigoFornecedor}</td>
                    <td>${Fornecedor.nomeFornecedor}</td>
                    <td>${Fornecedor.telefoneFornecedor}</td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoFornecedor" value="${Fornecedor.codigoFornecedor}"/>
                            <input type="hidden" name="nomeFornecedor" value="${Fornecedor.nomeFornecedor}"/>
                            <input type="hidden" name="telefoneFornecedor" value="${Fornecedor.telefoneFornecedor}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoFornecedor" value="${Fornecedor.codigoFornecedor}"/>
                            <input type="hidden" name="nomeFornecedor" value="${Fornecedor.nomeFornecedor}"/>
                            <input type="hidden" name="telefoneFornecedor" value="${Fornecedor.telefoneFornecedor}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
