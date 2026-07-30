<%-- 
    Document   : CadastroCompra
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
        <title>Cadastro de Compras</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Compra</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoCompra" value="${codigoCompra}"/>
            <p><label>Data:</label> <input type="date" name="dataCompra" value="${dataCompra}" size="40" required/></p>

            <p><label>Funcionario</label>
                <select name="funcionarioCompra">
                    <option value="" disabled selected>-- Selecionar Funcionário --</option>
                    <c:forEach var="Funcionario" items="${listaFuncionario}">
                        <c:choose>
                            <c:when test="${Funcionario.codigoFuncionario eq funcionarioCompra}">
                                <option selected value="${Funcionario.codigoFuncionario}">
                                    ${Funcionario.nomeFuncionario}
                                </option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Funcionario.codigoFuncionario}">
                                    ${Funcionario.nomeFuncionario}
                                </option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>
            <p><label>Forma de Pagamento</label>
                <select name="formaPagamentoCompra">
                    <option value="" disabled selected>-- Selecionar Forma de Pagamento --</option>
                    <c:forEach var="FormaPagamento" items="${listaFormaPagamento}">
                        <c:choose>
                            <c:when test="${FormaPagamento.codigoFormaPagamento eq formaPagamentoCompra}">
                                <option selected value="${FormaPagamento.codigoFormaPagamento}">
                                    ${FormaPagamento.codigoFormaPagamento}
                                </option>
                            </c:when>
                            <c:otherwise>
                                <option value="${FormaPagamento.codigoFormaPagamento}">
                                    ${FormaPagamento.tipo}
                                </option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>
            <p><label>Fornecedor</label>
                <select name="fornecedorCompra">
                    <option value="" disabled selected>-- Selecionar Fornecedor --</option>
                    <c:forEach var="Fornecedor" items="${listaFornecedor}">
                        <c:choose>
                            <c:when test="${Fornecedor.codigoFornecedor eq fornecedorCompra}">
                                <option selected value="${Fornecedor.codigoFornecedor}">
                                    ${Fornecedor.nomeFornecedor}
                                </option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Fornecedor.codigoFornecedor}">
                                    ${Fornecedor.nomeFornecedor}
                                </option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>
        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaCompra}">
                <tr>
                <tr><th>Código</th><th>Data</th><th>Funcionario</th><th>Forma de pagamento</th><th>Fornecedor</th><th>Alterar</th><th>Excluir</th></tr>
            </tr>
        </c:if>

        <c:forEach var="compra" items="${listaCompra}">
            <tr>
                <td>${compra.codigoCompra}</td>
                <td>${compra.dataCompraFormatada}</td>
                <td>${compra.funcionario.nomeFuncionario}</td>
                <td>${compra.formaPagamento.tipo}</td>
                <td>${compra.fornecedor.nomeFornecedor}</td>
                <td>
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraControlador">
                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                        <input type="hidden" name="codigoCompra" value="${compra.codigoCompra}"/>
                        <input type="hidden" name="dataCompra" value="${compra.dataCompra}"/>
                        <input type="hidden" name="funcionarioCompra" value="${compra.funcionario.codigoFuncionario}"/>
                        <input type="hidden" name="formaPagamentoCompra" value="${compra.formaPagamento.codigoFormaPagamento}"/>
                        <input type="hidden" name="fornecedorCompra" value="${compra.fornecedor.codigoFornecedor}"/>
                        <button type="submit">Alterar</button>
                    </form>
                </td>
                <td>
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraControlador">
                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                        <input type="hidden" name="codigoCompra" value="${compra.codigoCompra}"/>
                        <input type="hidden" name="dataCompra" value="${compra.dataCompra}"/>
                        <input type="hidden" name="funcionarioCompra" value="${compra.funcionario.codigoFuncionario}"/>
                        <input type="hidden" name="formaPagamentoCompra" value="${compra.formaPagamento.codigoFormaPagamento}"/>
                        <input type="hidden" name="fornecedorCompra" value="${compra.fornecedor.codigoFornecedor}"/>
                        <button type="submit">Excluir</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>
