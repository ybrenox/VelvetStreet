<%-- 
    Document   : CadastroProduto
    Created on : 1 de jul. de 2026, 22:30:15
    Author     : breno
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Cadastro de Produtos</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Produto</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codigoProduto" value="${codigoProduto}"/>
            <p><label>Produto:</label> <input type="text" name="nomeProduto" value="${nomeProduto}" size="40" required/></p>
            <p><label>Preço de Venda:</label> <input type="number" name="precoVenda" value="${precoVenda}" size="40" required/></p>
            <p><label>Preço de Compra:</label> <input type="number" name="precoCompra" value="${precoCompra}" size="40" required/></p>
            <p><label>Quantidade no estoque:</label> <input type="number" name="quantidadeEstoque" value="${quantidadeEstoque}" size="40" required/></p>
          
            <p><label>Marca</label>
                <select name="marcaProduto">
                    <option value="" disabled selected>-- Selecionar Marca --</option>
                    <c:forEach var="Marca" items="${listaMarca}">
                        <c:choose>
                            <c:when test="${Marca.codigoMarca eq marcaProduto}">
                                <option selected value="${Marca.codigoMarca}">
                                    ${Marca.nomeMarca}
                                </option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Marca.codigoMarca}">${Marca.nomeMarca}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                    </select>
            </p>
                                
            <p><label>Categoria</label>
                <select name="categoriaProduto">
                    <option value="" disabled selected>-- Selecionar Categoria --</option>
                    <c:forEach var="Categoria" items="${listaCategoria}">
                        <c:choose>
                            <c:when test="${Categoria.codigoCategoria eq categoriaProduto}">
                                <option selected value="${Categoria.codigoCategoria}">
                                    ${Categoria.nomeCategoria}
                                </option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Categoria.codigoCategoria}">${Categoria.nomeCategoria}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>
            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right:3px"/>
        </form>
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>
        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaProduto}">
                <tr>
                <tr><th>Código</th><th>Produto</th><th>Preço Venda</th><th>Preço Compra</th><th>Quantidade no Estoque</th><th>Marca</th><th>Categoria</th><th>Alterar</th><th>Excluir</th></tr>
            </tr>
        </c:if>

        <c:forEach var="Produto" items="${listaProduto}">
            <tr>
                <td>${Produto.codigoProduto}</td>
                <td>${Produto.nomeProduto}</td>
                <td>R$${Produto.precoVenda}</td>
                <td>R$${Produto.precoCompra}</td>
                <td>${Produto.quantidadeEstoque}</td>
                <td>${Produto.marca.nomeMarca}</td>
                <td>${Produto.categoria.nomeCategoria}</td>
                <td>
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                        <input type="hidden" name="codigoProduto" value="${Produto.codigoProduto}"/>
                        <input type="hidden" name="nomeProduto" value="${Produto.nomeProduto}"/>
                        <input type="hidden" name="precoVenda" value="${Produto.precoVenda}"/>
                        <input type="hidden" name="precoCompra" value="${Produto.precoCompra}"/>
                        <input type="hidden" name="quantidadeEstoque" value="${Produto.quantidadeEstoque}"/>
                        <input type="hidden" name="marcaProduto" value="${Produto.marca.codigoMarca}"/>
                        <input type="hidden" name="categoriaProduto" value="${Produto.categoria.codigoCategoria}"/>
                        <button type="submit">Alterar</button>
                    </form>
                </td>
                <td>
                    
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                        <input type="hidden" name="codigoProduto" value="${Produto.codigoProduto}"/>
                        <input type="hidden" name="nomeProduto" value="${Produto.nomeProduto}"/>
                        <input type="hidden" name="precoVenda" value="${Produto.precoVenda}"/>
                        <input type="hidden" name="precoCompra" value="${Produto.precoCompra}"/>
                        <input type="hidden" name="quantidadeEstoque" value="${Produto.quantidadeEstoque}"/>
                        <input type="hidden" name="marcaProduto" value="${Produto.marca.codigoMarca}"/>
                        <input type="hidden" name="categoriaProduto" value="${Produto.categoria.codigoCategoria}"/>
                        <button type="submit">Excluir</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>


