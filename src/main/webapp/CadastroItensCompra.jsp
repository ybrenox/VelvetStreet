<%-- 
    Document   : CadastroItensCompra
    Created on : 30 de jul de 2026, 13:19:22
    Author     : 17701408673
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <title>Adicionar Itens na Compra</title>
        <style>
            :root{
                --vs-preto:#0d0d0d;
                --vs-vinho:#8b1414;
                --vs-vinho-hover:#a81a1a;
                --vs-fundo:#d9d9d9;
                --vs-card:#ffffff;
                --vs-borda:#c9c9c9;
                --vs-texto:#1a1a1a;
                --vs-suave:#6b6b6b;
                --vs-verde:#1e7d32;
                --vs-raio:12px;
                --vs-sombra:0 4px 14px rgba(0,0,0,.10);
            }

            body{ background:var(--vs-fundo); color:var(--vs-texto); }

            .pdv-wrap{ max-width:1180px; margin:0 auto; padding:28px 20px 60px; }

            .pdv-titulo{
                text-align:center;
                font-size:2rem;
                font-weight:800;
                letter-spacing:.5px;
                text-transform:uppercase;
                margin:10px 0 26px;
            }
            .pdv-titulo span{ color:var(--vs-vinho); }

            .pdv-grid{
                display:grid;
                grid-template-columns: 1.35fr .9fr;
                gap:22px;
                align-items:start;
            }
            @media (max-width: 900px){ .pdv-grid{ grid-template-columns:1fr; } }

            .painel{
                background:var(--vs-card);
                border:1px solid var(--vs-borda);
                border-radius:var(--vs-raio);
                box-shadow:var(--vs-sombra);
                padding:18px;
            }

            .painel-titulo{
                display:flex; align-items:center; justify-content:space-between;
                gap:10px;
                font-weight:700;
                font-size:1.05rem;
                margin:0 0 14px;
                padding-bottom:10px;
                border-bottom:2px solid var(--vs-preto);
            }
            .contador{
                background:var(--vs-preto); color:#fff;
                font-size:.72rem; font-weight:700;
                padding:3px 9px; border-radius:999px;
            }

            /* ---- grid de cards de produtos, centralizado ---- */
            .produtos{
                display:grid;
                grid-template-columns:repeat(auto-fill,minmax(180px,1fr));
                gap:12px;
                max-height:460px;
                overflow-y:auto;
                padding:6px;
            }
            .produtos::-webkit-scrollbar{ width:9px; }
            .produtos::-webkit-scrollbar-thumb{ background:#b9b9b9; border-radius:999px; }

            .card-prod{
                display:flex; flex-direction:column; align-items:center; justify-content:center;
                gap:6px;
                text-align:center;
                background:#fff;
                border:1px solid var(--vs-borda);
                border-radius:10px;
                padding:16px 10px;
                cursor:pointer;
                font-size:.9rem;
                font-weight:700;
                transition:transform .12s ease, box-shadow .12s ease, border-color .12s ease;
            }
            .card-prod:hover{ transform:translateY(-2px); box-shadow:0 6px 16px rgba(0,0,0,.14); border-color:var(--vs-vinho); }
            .card-prod.ativo{
                border-color:var(--vs-vinho);
                background:#fdf2f2;
                box-shadow:0 0 0 2px rgba(139,20,20,.18);
            }
            .card-prod small{ color:var(--vs-suave); font-weight:500; }
            .card-prod .preco{ color:var(--vs-vinho); font-weight:800; font-size:.95rem; }
            .vazio{ color:var(--vs-suave); font-size:.9rem; padding:16px; text-align:center; }

            /* ---- formulario lateral (adicionar ao carrinho) ---- */
            .selecionado{
                background:var(--vs-preto); color:#fff;
                border-radius:8px; padding:10px 12px;
                font-size:.85rem; margin-bottom:14px;
                min-height:20px; text-align:center;
            }
            .selecionado b{ color:#ff9d9d; }

            .campo{ margin-bottom:14px; }
            .campo label{ display:block; font-weight:700; font-size:.85rem; margin-bottom:6px; text-align:center; }
            .campo input{
                width:100%;
                padding:11px 12px;
                border:1px solid var(--vs-borda);
                border-radius:8px;
                font-size:.95rem;
                box-sizing:border-box;
                text-align:center;
            }
            .campo input:focus{ outline:none; border-color:var(--vs-vinho); box-shadow:0 0 0 3px rgba(139,20,20,.12); }
            .input-read{ background:#f1f1f1 !important; cursor:not-allowed; }
            .input-total{ background:#e8f5e9 !important; color:var(--vs-verde) !important; font-weight:800; }

            .btn{
                display:inline-flex; align-items:center; justify-content:center; gap:8px;
                border:none; border-radius:8px;
                padding:13px 18px;
                font-weight:700; font-size:.95rem;
                cursor:pointer;
                transition:background .15s ease, transform .1s ease;
                width:100%;
                box-sizing:border-box;
            }
            .btn:active{ transform:translateY(1px); }
            .btn-vinho{ background:var(--vs-vinho); color:#fff; }
            .btn-vinho:hover{ background:var(--vs-vinho-hover); }
            .btn-vinho:disabled{ background:#bfbfbf; cursor:not-allowed; }
            .btn-preto{ background:var(--vs-preto); color:#fff; width:auto; }
            .btn-preto:hover{ background:#262626; }
            .btn-mini{ padding:7px 14px; font-size:.78rem; border-radius:6px; width:auto; }

            /* ---- tabela de itens adicionados ---- */
            .tabela-wrap{ margin-top:26px; overflow-x:auto; border-radius:var(--vs-raio); box-shadow:var(--vs-sombra); }
            table.itens{ width:100%; border-collapse:collapse; background:#fff; }
            table.itens thead th{
                background:var(--vs-preto); color:#fff;
                padding:13px 12px; font-size:.85rem; text-transform:uppercase; letter-spacing:.4px;
            }
            table.itens td{ padding:12px; text-align:center; border-bottom:1px solid #ececec; font-size:.92rem; }
            table.itens tbody tr:hover{ background:#faf5f5; }
            table.itens tfoot td{ background:#f4f4f4; font-weight:800; padding:14px 12px; font-size:1rem; }
            .total-valor{ color:var(--vs-vinho); font-size:1.15rem; }

            .rodape-acoes{ display:flex; justify-content:center; margin-top:26px; }
            .msg{ text-align:center; margin-top:18px; font-weight:700; color:var(--vs-vinho); }
        </style>
    </head>
    <%@include file="menu.jsp" %>
    <body>
    <div class="pdv-wrap">

        <h1 class="pdv-titulo">Entrada de Estoque <span>&mdash; Compra Nº: ${codigoCompra}</span></h1>

        <div class="pdv-grid">

            <!-- ================= LISTA DE PRODUTOS ================= -->
            <div class="painel">
                <div class="painel-titulo">
                    <span>Produtos Disponíveis</span>
                    <span class="contador" id="contProdutos">0</span>
                </div>

                <div class="produtos" id="listaProdutosBox">
                    <c:forEach var="Produto" items="${listaProduto}">
                        <div class="card-prod"
                             data-nome="${Produto.nomeProduto}"
                             data-codigo="${Produto.codigoProduto}"
                             data-preco="${Produto.precoCompra}"
                             onclick="selecionarProduto(this)">
                            ${Produto.nomeProduto}
                            <small>Cód: ${Produto.codigoProduto}</small>
                            <span class="preco">R$ ${Produto.precoCompra}</span>
                        </div>
                    </c:forEach>
                    <c:if test="${empty listaProduto}">
                        <div class="vazio">Nenhum produto cadastrado.</div>
                    </c:if>
                </div>
            </div>

            <!-- ================= FORM DE ADIÇÃO ================= -->
            <div class="painel">
                <div class="painel-titulo"><span>Adicionar ao Carrinho</span></div>

                <div class="selecionado" id="boxSelecionado">Clique em um produto na lista &uarr;</div>

                <form name="formAdicionar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador" id="formItem">
                    <input type="hidden" name="opcao" value="adicionarItem"/>
                    <input type="hidden" name="compra" value="${codigoCompra}"/>
                    <input type="hidden" name="produto" id="inputProduto"/>

                    <div class="campo">
                        <label for="inputQuantidade">Quantidade</label>
                        <input type="number" id="inputQuantidade" name="quantidade" value="1" min="1" required onchange="atualizarValores()" onkeyup="atualizarValores()"/>
                    </div>

                    <div class="campo">
                        <label for="inputValor">Custo Unitário (R$)</label>
                        <input type="number" step="0.01" id="inputValor" name="valorItem" placeholder="0.00" class="input-read" readonly required/>
                    </div>

                    <div class="campo">
                        <label for="inputTotal">Subtotal (R$)</label>
                        <input type="text" id="inputTotal" class="input-read input-total" readonly placeholder="0.00"/>
                    </div>

                    <button type="submit" class="btn btn-vinho" id="btnAdd" disabled>
                        &#128722; Adicionar ao Carrinho
                    </button>
                </form>
            </div>
        </div>

        <!-- ================= TABELA DE ITENS ADICIONADOS ================= -->
        <div class="tabela-wrap">
            <table class="itens">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Produto</th>
                        <th>Qtd</th>
                        <th>Custo Unit.</th>
                        <th>Total</th>
                        <th>Remover</th>
                    </tr>
                </thead>
                <tbody>
                    <c:set var="totalCompra" value="${0}"/>
                    <c:forEach var="Item" items="${listaItensDestaCompra}" varStatus="st">
                        <c:set var="totalCompra" value="${totalCompra + Item.valorTotal}"/>
                        <tr>
                            <td>${st.count}</td>
                            <td>${Item.produto.nomeProduto}</td>
                            <td>${Item.quantidade}</td>
                            <td>R$ ${Item.valorItem}</td>
                            <td>R$ ${Item.valorTotal}</td>
                            <td>
                                <form name="formRemover" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensCompraControlador" style="margin:0;">
                                    <input type="hidden" name="opcao" value="removerItem"/>
                                    <input type="hidden" name="compra" value="${codigoCompra}"/>
                                    <input type="hidden" name="codigoItensCompra" value="${Item.codigoItensCompra}"/>
                                    <button type="submit" class="btn btn-vinho btn-mini">Remover</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty listaItensDestaCompra}">
                        <tr><td colspan="6" class="vazio">Nenhum item adicionado nesta compra ainda.</td></tr>
                    </c:if>
                </tbody>
                <tfoot>
                    <tr>
                        <td colspan="4" style="text-align:right;">Total da Compra:</td>
                        <td class="total-valor">R$ <fmt:formatNumber value="${totalCompra}" pattern="#,##0.00"/></td>
                        <td></td>
                    </tr>
                </tfoot>
            </table>
        </div>

        <div class="rodape-acoes">
            <button type="button" class="btn btn-preto" onclick="window.location.href='${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar'">
                Concluir e Voltar para Compras
            </button>
        </div>

        <c:if test="${not empty mensagem}">
            <p class="msg">${mensagem}</p>
        </c:if>
    </div>

        <!-- JavaScript para seleção de produto e cálculos -->
        <script>
            function selecionarProduto(el){
                document.querySelectorAll('.card-prod').forEach(function(c){ c.classList.remove('ativo'); });
                el.classList.add('ativo');

                document.getElementById('inputProduto').value = el.getAttribute('data-codigo');

                document.getElementById('boxSelecionado').innerHTML =
                    'Selecionado: <b>' + el.getAttribute('data-nome') + '</b>';

                document.getElementById('btnAdd').disabled = false;

                atualizarValores(el);
            }

            function atualizarValores(elSelecionado){
                var inputValor = document.getElementById("inputValor");
                var inputQuantidade = document.getElementById("inputQuantidade");
                var inputTotal = document.getElementById("inputTotal");

                var el = elSelecionado || document.querySelector('.card-prod.ativo');
                if (!el) { return; }

                var preco = parseFloat(String(el.getAttribute("data-preco") || "0").replace(',', '.')) || 0;
                var qtd = parseInt(inputQuantidade.value) || 1;

                inputValor.value = preco.toFixed(2);
                inputTotal.value = (preco * qtd).toFixed(2);
            }

            window.addEventListener('load', function(){
                document.getElementById('contProdutos').textContent =
                    document.querySelectorAll('.card-prod').length;
            });
        </script>
    </body>
</html>
