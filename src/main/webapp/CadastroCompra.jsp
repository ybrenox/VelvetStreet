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
        <title>Cadastro de Compras (Reposição)</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Abertura de Compra</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoCompra" value="${codigoCompra}"/>
            <p><label>Data:</label> <input type="date" name="dataCompra" value="${dataCompra}" size="40" required/></p>

            <p><label>Funcionário</label>
                <select name="funcionarioCompra" required>
                    <option value="" disabled selected>-- Selecionar Funcionário --</option>
                    <c:forEach var="Funcionario" items="${listaFuncionario}">
                        <option value="${Funcionario.codigoFuncionario}" ${Funcionario.codigoFuncionario eq funcionarioCompra ? 'selected' : ''}>
                            ${Funcionario.nomeFuncionario}
                        </option>
                    </c:forEach>
                </select>
            </p>
            <p><label>Forma de Pagamento</label>
                <select name="formaPagamentoCompra" required>
                    <option value="" disabled selected>-- Selecionar Forma de Pagamento --</option>
                    <c:forEach var="FormaPagamento" items="${listaFormaPagamento}">
                        <option value="${FormaPagamento.codigoFormaPagamento}" ${FormaPagamento.codigoFormaPagamento eq formaPagamentoCompra ? 'selected' : ''}>
                            ${FormaPagamento.tipo}
                        </option>
                    </c:forEach>
                </select>
            </p>
            <p><label>Fornecedor</label>
                <select name="fornecedorCompra" required>
                    <option value="" disabled selected>-- Selecionar Fornecedor --</option>
                    <c:forEach var="Fornecedor" items="${listaFornecedor}">
                        <option value="${Fornecedor.codigoFornecedor}" ${Fornecedor.codigoFornecedor eq fornecedorCompra ? 'selected' : ''}>
                            ${Fornecedor.nomeFornecedor}
                        </option>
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
        <hr>
        
        <h2>Histórico de Compras Registradas</h2>
        <table border="1">
            <c:if test="${not empty listaCompra}">
                <tr>
                    <th>Código</th>
                    <th>Data</th>
                    <th>Funcionário</th>
                    <th>Forma de pagamento</th>
                    <th>Fornecedor</th>
                    <th>Ações Básicas</th>
                    <th>Ações de Estoque</th>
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
                        <form style="display:inline;" name="cadastroAlterar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoCompra" value="${compra.codigoCompra}"/>
                            <input type="hidden" name="dataCompra" value="${compra.dataCompra}"/>
                            <input type="hidden" name="funcionarioCompra" value="${compra.funcionario.codigoFuncionario}"/>
                            <input type="hidden" name="formaPagamentoCompra" value="${compra.formaPagamento.codigoFormaPagamento}"/>
                            <input type="hidden" name="fornecedorCompra" value="${compra.fornecedor.codigoFornecedor}"/>
                            <button type="submit">Alterar</button>
                        </form>
                        <form style="display:inline;" name="cadastroExcluir" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoCompra" value="${compra.codigoCompra}"/>
                            <input type="hidden" name="dataCompra" value="${compra.dataCompra}"/>
                            <input type="hidden" name="funcionarioCompra" value="${compra.funcionario.codigoFuncionario}"/>
                            <input type="hidden" name="formaPagamentoCompra" value="${compra.formaPagamento.codigoFormaPagamento}"/>
                            <input type="hidden" name="fornecedorCompra" value="${compra.fornecedor.codigoFornecedor}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                    <td style="background-color: #e8f5e9;">
                        <!-- BOTÃO QUE CHAMA O PDV DE ITENS -->
                        <form name="adicionarItens" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador">
                            <input type="hidden" name="opcao" value="abrirTela"/>
                            <input type="hidden" name="compra" value="${compra.codigoCompra}"/>
                            <button type="submit" style="font-weight: bold; color: darkgreen; cursor: pointer;">
                                + Adicionar Produtos
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>