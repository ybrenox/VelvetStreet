<%-- 
    Document   : CadastroVenda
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
        <title>Cadastro de Vendas</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Abertura de Venda</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoVenda" value="${codigoVenda}"/>
            <p><label>Data:</label> <input type="date" name="dataVenda" value="${dataVenda}" size="40" required/></p>

            <p><label>Funcionário</label>
                <select name="funcionarioVenda" required>
                    <option value="" disabled selected>-- Selecionar Funcionário --</option>
                    <c:forEach var="Funcionario" items="${listaFuncionario}">
                        <option value="${Funcionario.codigoFuncionario}" ${Funcionario.codigoFuncionario eq funcionarioVenda ? 'selected' : ''}>
                            ${Funcionario.nomeFuncionario}
                        </option>
                    </c:forEach>
                </select>
            </p>
            <p><label>Forma de Pagamento</label>
                <select name="formaPagamentoVenda" required>
                    <option value="" disabled selected>-- Selecionar Forma de Pagamento --</option>
                    <c:forEach var="FormaPagamento" items="${listaFormaPagamento}">
                        <option value="${FormaPagamento.codigoFormaPagamento}" ${FormaPagamento.codigoFormaPagamento eq formaPagamentoVenda ? 'selected' : ''}>
                            ${FormaPagamento.tipo}
                        </option>
                    </c:forEach>
                </select>
            </p>
            <p><label>Cliente</label>
                <select name="clienteVenda" required>
                    <option value="" disabled selected>-- Selecionar Cliente --</option>
                    <c:forEach var="Cliente" items="${listaCliente}">
                        <option value="${Cliente.codigoCliente}" ${Cliente.codigoCliente eq clienteVenda ? 'selected' : ''}>
                            ${Cliente.nomeCliente}
                        </option>
                    </c:forEach>
                </select>
            </p>
            <p><label>Endereço do Cliente</label>
                <select name="enderecoClienteVenda" required>
                    <option value="" disabled selected>-- Selecionar Endereço --</option>
                    <c:forEach var="Endereco" items="${listaEndereco}">
                        <option value="${Endereco.codigoEndereco}" ${Endereco.codigoEndereco eq enderecoClienteVenda ? 'selected' : ''}>
                            ${Endereco.rua}, ${Endereco.numero} - ${Endereco.bairro}
                        </option>
                    </c:forEach>
                </select>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>
        <h2>${mensagem}</h2>
        <hr>
        
        <h2>Histórico de Vendas Registradas</h2>
        <table border="1">
            <c:if test="${not empty listaVenda}">
                <tr>
                    <th>Código</th>
                    <th>Data</th>
                    <th>Funcionário</th>
                    <th>Forma de pagamento</th>
                    <th>Cliente</th>
                    <th>Endereço</th>
                    <th>Ações Básicas</th>
                    <th>Ações de Itens</th>
                </tr>
            </c:if>

            <c:forEach var="venda" items="${listaVenda}">
                <tr>
                    <td>${venda.codigoVenda}</td>
                    <td>${venda.dataVendaFormatada}</td>
                    <td>${venda.funcionario.nomeFuncionario}</td>
                    <td>${venda.formaPagamento.tipo}</td>
                    <td>${venda.cliente.nomeCliente}</td>
                    <td>${venda.enderecoCliente.rua}, ${venda.enderecoCliente.numero} - ${venda.enderecoCliente.bairro}</td>
                    <td>
                        <form style="display:inline;" name="cadastroAlterar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoVenda" value="${venda.codigoVenda}"/>
                            <input type="hidden" name="dataVenda" value="${venda.dataVenda}"/>
                            <input type="hidden" name="funcionarioVenda" value="${venda.funcionario.codigoFuncionario}"/>
                            <input type="hidden" name="formaPagamentoVenda" value="${venda.formaPagamento.codigoFormaPagamento}"/>
                            <input type="hidden" name="clienteVenda" value="${venda.cliente.codigoCliente}"/>
                            <input type="hidden" name="enderecoClienteVenda" value="${venda.enderecoCliente.codigoEndereco}"/>
                            <button type="submit">Alterar</button>
                        </form>
                        <form style="display:inline;" name="cadastroExcluir" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoVenda" value="${venda.codigoVenda}"/>
                            <input type="hidden" name="dataVenda" value="${venda.dataVenda}"/>
                            <input type="hidden" name="funcionarioVenda" value="${venda.funcionario.codigoFuncionario}"/>
                            <input type="hidden" name="formaPagamentoVenda" value="${venda.formaPagamento.codigoFormaPagamento}"/>
                            <input type="hidden" name="clienteVenda" value="${venda.cliente.codigoCliente}"/>
                            <input type="hidden" name="enderecoClienteVenda" value="${venda.enderecoCliente.codigoEndereco}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                    <td style="background-color: #e8f5e9;">
                        <!-- BOTÃO QUE CHAMA O PDV DE ITENS -->
                        <form name="adicionarItens" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador">
                            <input type="hidden" name="opcao" value="abrirTela"/>
                            <input type="hidden" name="venda" value="${venda.codigoVenda}"/>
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