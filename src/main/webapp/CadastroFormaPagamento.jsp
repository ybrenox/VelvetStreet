<%-- 
    Document   : CadastroFormaPagamento
    Created on : 30 de abr de 2026, 13:33:09
    Author     : 17701408673
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Formas de Pagamento</title>
    </head>
    <body>
        <jsp:include page="/menu.jsp"/>
        <h1>Forma de Pagamento</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoFormaPagamento" value="${codigoFormaPagamento}"/>

            <p>
                <label>Forma de Pagamento:</label>
                <input type="text" name="tipo" value="${tipo}" size="40" required/>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Cancelar" name="btnCancelar"/>
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaFormaPagamento}">
                <tr>
                    <th>Código</th>
                    <th>Tipo</th>
                    <th colspan="2">Ações</th>
                </tr>
            </c:if>

            <c:forEach var="formaPagamento" items="${listaFormaPagamento}">
                <tr>
                    <td>${formaPagamento.codigoFormaPagamento}</td>
                    <td>${formaPagamento.tipo}</td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoFormaPagamento" value="${formaPagamento.codigoFormaPagamento}"/>
                            <input type="hidden" name="tipo" value="${formaPagamento.tipo}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoFormaPagamento" value="${formaPagamento.codigoFormaPagamento}"/>
                            <input type="hidden" name="tipo" value="${formaPagamento.tipo}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
