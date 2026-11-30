<%-- 
    Document   : CadastroCidade
    Created on : 30 de abr. de 2026, 14:58:52
    Author     : breno
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Cidade</title>
    </head>
    <%@include file="menu.jsp"%>
    <body>
        <h1>Cidade</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoCidade" value="${codigoCidade}"/>

            <p>
                <label>Cidade:</label>
                <input type="text" name="nomeCidade" value="${nomeCidade}" size="40" required/>
            </p>

            <p>
                <label>Estado:</label>
                <select name="uf" required>
                    <option value="" disabled ${empty uf ? 'selected' : ''}>-- Selecione um Estado --</option>

                    <c:forEach var="estado" items="${UF}">
                        <option value="${estado}"${estado.toString() eq uf ? 'selected' : ''}>${estado.descricao}</option>
                    </c:forEach>
                </select>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Cancelar" name="btnCancelar"/>
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaCidade}">
                <tr>
                    <th>Código</th>
                    <th>Cidade</th>
                    <th>Estado</th>
                    <th colspan="2">Ações</th>
                </tr> 
            </c:if>

            <c:forEach var="Cidade" items="${listaCidade}">
                <tr>
                    <td>${Cidade.codigoCidade}</td>
                    <td>${Cidade.nomeCidade}</td>
                    <td>${Cidade.uf}</td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoCidade" value="${Cidade.codigoCidade}"/>
                            <input type="hidden" name="nomeCidade" value="${Cidade.nomeCidade}"/>
                            <input type="hidden" name="uf" value="${Cidade.uf}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoCidade" value="${Cidade.codigoCidade}"/>
                            <input type="hidden" name="nomeCidade" value="${Cidade.nomeCidade}"/>
                            <input type="hidden" name="uf" value="${Cidade.uf}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
