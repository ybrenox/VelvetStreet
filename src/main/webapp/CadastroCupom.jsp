<%-- 
    Document   : CadastroCupom
    Created on : 04 de mai de 2026
    Author     : 17701408673
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Cupom</title>
    </head>
    <body>
        <jsp:include page="/menu.jsp"/>
        <h1>Cadastro de Cupom</h1>

        <form name="cadastro" method="get" 
              action="${pageContext.request.contextPath}${URL_BASE}/CupomControlador">

            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoCupom" value="${codigoCupom}"/>

            <p>
                <label>Nome do Cupom:</label>
                <input type="text" name="nomeCupom" value="${nomeCupom}" size="40" required/>
            </p>

            <p>
                <label>Valor Máximo:</label>
                <input type="number" name="valorMaximo" value="${valorMaximo}" size="20" required/>
            </p>

            <p>
                <label>Valor Mínimo:</label>
                <input type="number" name="valorMinimo" value="${valorMinimo}" size="20" required/>
            </p>

            <p>
                <label>Valor Desconto:</label>
                <input type="number" name="valorDesconto" value="${valorDesconto}" size="20" required/>
            </p>

            <p>
                <label>Data de Validade:</label>
                <input type="date" name="dataValidade" value="${dataValidade}" required/>
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CupomControlador">
            <input type="hidden" name="opcao" value="cancelar"/>
            <input type="submit" value="Cancelar" name="btnCancelar"/>
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaCupom}">
                <tr>
                    <th>Código</th>
                    <th>Nome</th>
                    <th>Valor Maximo</th>
                    <th>Valor Mínimo</th>
                    <th>Valor Desconto</th>
                    <th>Data Validade</th>
                    <th colspan="2">Ações</th>
                </tr>
            </c:if>

            <c:forEach var="cupom" items="${listaCupom}">
                <tr>
                    <td>${cupom.codigoCupom}</td>
                    <td>${cupom.nomeCupom}</td>
                    <td>R$${cupom.valorMaximo}</td>
                    <td>R$${cupom.valorMinimo}</td>
                    <td>R$${cupom.valorDesconto}</td>
                    <td>${cupom.dataValidadeFormatada}</td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CupomControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoCupom" value="${cupom.codigoCupom}"/>
                            <input type="hidden" name="nomeCupom" value="${cupom.nomeCupom}"/>
                            <input type="hidden" name="valorMaximo" value="${cupom.valorMaximo}"/>
                            <input type="hidden" name="valorMinimo" value="${cupom.valorMinimo}"/>
                            <input type="hidden" name="valorDesconto" value="${cupom.valorDesconto}"/>
                            <input type="hidden" name="dataValidade" value="${cupom.dataValidade}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CupomControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoCupom" value="${cupom.codigoCupom}"/>
                            <input type="hidden" name="nomeCupom" value="${cupom.nomeCupom}"/>
                            <input type="hidden" name="valorMaximo" value="${cupom.valorMaximo}"/>
                            <input type="hidden" name="valorMinimo" value="${cupom.valorMinimo}"/>
                            <input type="hidden" name="valorDesconto" value="${cupom.valorDesconto}"/>
                            <input type="hidden" name="dataValidade" value="${cupom.dataValidade}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

    </body>
</html>
