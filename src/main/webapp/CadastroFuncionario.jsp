<%-- 
    Document   : CadastroCliente
    Created on : 14 de abr. de 2026, 16:43:09
    Author     : breno
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Funcionário</title>
    </head>
    <body>
        <jsp:include page="/menu.jsp"/>
        <h1>Funcionário</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoFuncionario" value="${codigoFuncionario}"/>

            <p>
                <label>Funcionário:</label>
                <input type="text" name="nomeFuncionario" value="${nomeFuncionario}" size="40" required/>
            </p>

            <p>
                <label>Cargo:</label>
                <input type="text" name="cargoFuncionario" value="${cargoFuncionario}" size="40" required/>
            </p>

            <p>
                <label>Salário:</label>
                <input type="number" name="salarioFuncionario" value="${salarioFuncionario}" size="40" required/>
            </p>

            <p>
                <label>CPF:</label>
                <input type="text" name="cpfFuncionario" value="${cpfFuncionario}" size="40" required/>
            </p>

            <p>
                <label>Data de Nascimento:</label> 
                <input type="date" name="nascimentoFuncionario" value="${nascimentoFuncionario}" size="40" required/>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Cancelar" name="btnCancelar"/>
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaFuncionario}">
                <tr>
                    <th>Código</th>
                    <th>Funcionário</th>
                    <th>Cargo</th>
                    <th>Salário</th>
                    <th>CPF</th>
                    <th>Data de Nascimento</th>
                    <th colspan="2">Ações</th>
                </tr> 
            </c:if>

            <c:forEach var="Funcionario" items="${listaFuncionario}">
                <tr>
                    <td>${Funcionario.codigoFuncionario}</td>
                    <td>${Funcionario.nomeFuncionario}</td>
                    <td>${Funcionario.cargoFuncionario}</td>
                    <td>R$${Funcionario.salarioFuncionario}</td>
                    <td>${Funcionario.cpfFuncionario}</td>
                    <td>${Funcionario.nascimentoFuncionarioFormatado}</td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoFuncionario" value="${Funcionario.codigoFuncionario}"/>
                            <input type="hidden" name="nomeFuncionario" value="${Funcionario.nomeFuncionario}"/>
                            <input type="hidden" name="cargoFuncionario" value="${Funcionario.cargoFuncionario}"/>
                            <input type="hidden" name="salarioFuncionario" value="${Funcionario.salarioFuncionario}"/>
                            <input type="hidden" name="cpfFuncionario" value="${Funcionario.cpfFuncionario}"/>
                            <input type="hidden" name="nascimentoFuncionario" value="${Funcionario.nascimentoFuncionario}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoFuncionario" value="${Funcionario.codigoFuncionario}"/>
                            <input type="hidden" name="nomeFuncionario" value="${Funcionario.nomeFuncionario}"/>
                            <input type="hidden" name="cargoFuncionario" value="${Funcionario.cargoFuncionario}"/>
                            <input type="hidden" name="salarioFuncionario" value="${Funcionario.salarioFuncionario}"/>
                            <input type="hidden" name="cpfFuncionario" value="${Funcionario.cpfFuncionario}"/>
                            <input type="hidden" name="nascimentoFuncionario" value="${Funcionario.nascimentoFuncionario}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>