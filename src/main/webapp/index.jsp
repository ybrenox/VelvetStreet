<%-- 
    Document   : Home / Index (Painel do Sistema - VelvetStreet)
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">
        <title>VelvetStreet — Central de Controle</title>

        <style>
            :root {
                --vs-black: #090909;
                --vs-panel: #141414;
                --vs-panel-2: #1c1c1c;
                --vs-red: #B00008;
                --vs-red-dark: #790006;
                --vs-white: #f8f8f8;
                --vs-muted: #aaa;
                --vs-line: #303030;
            }

            html { scroll-behavior: smooth; }
            body { margin: 0; background: var(--vs-black); }

            /* Mantém o menu e o dropdown acima do conteúdo da página */
            nav.navbar { position: relative !important; z-index: 10000 !important; }
            nav.navbar .dropdown { position: relative; z-index: 10001; }
            nav.navbar .submenu { z-index: 10002 !important; }
            .street-admin { position: relative; z-index: 1; }
            .street-admin {
                font-family: 'Poppins', sans-serif;
                background: var(--vs-black);
                color: var(--vs-white);
                min-height: 100vh;
                overflow-x: hidden;
                line-height: 1.6;
            }
            .street-admin * { box-sizing: border-box; }
            .street-admin a { text-decoration: none; }
            .titulo-poster {
                font-family: 'Poppins', sans-serif;
                text-transform: uppercase;
                letter-spacing: 1.4px;
                line-height: 1.02;
            }

            /* Banner principal */
            .admin-hero {
                position: relative;
                isolation: isolate;
                overflow: hidden;
                background:
                    radial-gradient(ellipse at 90% 15%, rgba(176,0,8,.28), transparent 36%),
                    linear-gradient(115deg, #090909 0%, #151515 62%, #220406 100%);
                border-bottom: 1px solid #3a1113;
                padding: clamp(48px, 7vw, 86px) 6vw 54px;
            }
            .admin-hero::after {
                content: "VS";
                position: absolute;
                z-index: -1;
                right: 5vw;
                top: -70px;
                font-family: 'Poppins', sans-serif;
                font-size: clamp(15rem, 30vw, 28rem);
                line-height: 1;
                color: rgba(255,255,255,.025);
                transform: skew(-8deg);
                pointer-events: none;
            }
            .admin-hero-conteudo { max-width: 1380px; margin: 0 auto; position: relative; }
            .hero-layout {
                display: grid;
                grid-template-columns: minmax(260px, 0.85fr) minmax(0, 1.4fr);
                align-items: center;
                gap: clamp(36px, 6vw, 100px);
            }
            .hero-logo-area { display: flex; align-items: center; justify-content: flex-start; min-width: 0; }
            .hero-logo {
                display: block;
                width: min(100%, 460px);
                max-height: 330px;
                object-fit: contain;
                object-position: left center;
                margin: 0;
                filter: drop-shadow(0 8px 24px rgba(176, 0, 8, .16));
            }
            .hero-texto { min-width: 0; position: relative; z-index: 1; }
            .hero-titulo {
                color: var(--vs-white) !important;
                font-family: 'Poppins', sans-serif;
                font-size: clamp(2rem, 4vw, 3.65rem);
                font-weight: 800;
                letter-spacing: -1.8px;
                margin: 0 0 16px;
                max-width: 850px;
                line-height: 1.12;
            }
            .badge-modulo {
                display: inline-flex;
                align-items: center;
                gap: 9px;
                color: #fff !important;
                background: rgba(176,0,8,.16);
                border: 1px solid rgba(220,30,40,.55);
                font-weight: 700;
                font-size: .75rem;
                letter-spacing: 1.6px;
                text-transform: uppercase;
                padding: 8px 13px;
                border-radius: 4px;
                margin-bottom: 20px;
            }
            .badge-modulo i { color: #e33139; }
            .admin-hero h1 {
                color: var(--vs-white) !important;
                font-size: clamp(2.8rem, 6vw, 5.4rem);
                margin: 0 0 18px;
                max-width: 850px;
            }
            .admin-hero h1 .destaque { color: #e01822 !important; }
            .admin-hero p {
                color: #c4c4c4 !important;
                font-size: clamp(.98rem, 1.4vw, 1.1rem);
                max-width: 650px;
                margin: 0 0 28px;
            }

            /* Busca */
            .busca-container { position: relative; max-width: 560px; }
            .busca-container i {
                position: absolute; left: 17px; top: 50%;
                transform: translateY(-50%); color: #e01822; font-size: 1rem;
            }
            .busca-input {
                width: 100%;
                min-height: 48px;
                background: rgba(255,255,255,.055);
                border: 1px solid #424242;
                color: var(--vs-white);
                padding: 12px 16px 12px 48px;
                border-radius: 5px;
                font-family: inherit;
                font-size: .95rem;
                transition: border-color .2s, background .2s, box-shadow .2s;
            }
            .busca-input:focus {
                outline: none; border-color: #c20b14;
                background: #171717;
                box-shadow: 0 0 0 3px rgba(176,0,8,.18);
            }
            .busca-input::placeholder { color: #858585; }

            /* Conteúdo */
            .secao { padding: 34px 6vw; max-width: 1440px; margin: 0 auto; }
            .secao-cabecalho { margin-bottom: 20px; }
            .secao-cabecalho .rotulo {
                display: block; color: #e01822 !important;
                font-weight: 700; letter-spacing: 2px;
                text-transform: uppercase; font-size: .72rem; margin-bottom: 5px;
            }
            .secao-cabecalho h2 {
                font-size: clamp(1.55rem, 2.6vw, 2rem);
                margin: 0; color: var(--vs-white) !important;
                letter-spacing: -.5px;
            }
            .secao-cabecalho h2::after {
                content: ""; display: block; width: 48px; height: 3px;
                background: var(--vs-red); margin-top: 12px;
            }

            /* Atalhos */
            .atalhos-bar {
                background: linear-gradient(110deg, #171717, #101010);
                border: 1px solid #333;
                border-left: 3px solid var(--vs-red);
                border-radius: 7px;
                padding: 17px 20px;
                display: flex; gap: 10px; flex-wrap: wrap; align-items: center;
            }
            .atalhos-titulo {
                font-weight: 700; text-transform: uppercase; font-size: .78rem;
                letter-spacing: .8px; color: #eee; margin-right: 8px;
            }
            .atalhos-titulo i { color: #e01822; margin-right: 5px; }
            .btn-atalho {
                display: inline-flex; align-items: center; gap: 8px;
                background: #222; color: #eee !important;
                border: 1px solid #3b3b3b;
                padding: 9px 13px; border-radius: 4px;
                font-weight: 700; font-size: .76rem;
                text-transform: uppercase; letter-spacing: .3px;
                transition: all .18s ease;
            }
            .btn-atalho i { color: #e01822; }
            .btn-atalho:hover {
                background: var(--vs-red); border-color: var(--vs-red);
                color: #fff !important; transform: translateY(-2px);
            }
            .btn-atalho:hover i { color: #fff; }

            /* Cards dos módulos */
            .modulos-grid {
                display: grid;
                grid-template-columns: repeat(auto-fit, minmax(245px, 1fr));
                gap: 16px;
            }
            .modulo-card {
                position: relative;
                overflow: hidden;
                background: linear-gradient(145deg, #191919, #111);
                border: 1px solid #303030;
                border-radius: 7px;
                padding: 22px;
                min-height: 210px;
                display: flex; flex-direction: column; justify-content: space-between;
                transition: transform .2s ease, border-color .2s ease, background .2s ease;
            }
            .modulo-card::before {
                content: ""; position: absolute; top: 0; left: 0;
                width: 0; height: 3px; background: var(--vs-red);
                transition: width .22s ease;
            }
            .modulo-card:hover {
                transform: translateY(-4px);
                border-color: #6b171b;
                background: linear-gradient(145deg, #202020, #121212);
            }
            .modulo-card:hover::before { width: 100%; }
            .modulo-topo { display: flex; align-items: center; gap: 13px; margin-bottom: 14px; }
            .modulo-topo i {
                font-size: 1.15rem; color: #fff;
                background: var(--vs-red);
                width: 44px; height: 44px;
                display: flex; align-items: center; justify-content: center;
                border-radius: 5px; flex-shrink: 0;
                box-shadow: 0 5px 14px rgba(176,0,8,.18);
            }
            .modulo-topo h3 {
                font-size: 1rem; margin: 0; color: #f8f8f8;
                text-transform: uppercase; font-weight: 700; letter-spacing: .5px;
            }
            .modulo-card p { font-size: .88rem; color: var(--vs-muted); margin: 0 0 22px; line-height: 1.55; flex: 1; }
            .modulo-card code { color: #e9a0a3; background: #251416; padding: 1px 4px; border-radius: 3px; }
            .btn-modulo {
                display: inline-flex; align-items: center; justify-content: space-between;
                width: 100%; background: #242424; color: #f8f8f8 !important;
                border: 1px solid #3b3b3b; padding: 11px 13px; border-radius: 4px;
                font-weight: 700; font-size: .76rem; letter-spacing: .8px;
                text-transform: uppercase; transition: all .18s ease;
            }
            .btn-modulo i { color: #e01822; transition: transform .18s ease; }
            .btn-modulo:hover { background: var(--vs-red); border-color: var(--vs-red); }
            .btn-modulo:hover i { color: #fff; transform: translateX(3px); }

            /* Rodapé */
            .admin-footer {
                background: #080808; color: #888 !important;
                padding: 24px 6vw; border-top: 1px solid #292929;
                margin-top: 36px; font-size: .8rem; text-align: center;
            }
            .admin-footer strong { color: #eee; letter-spacing: 1px; text-transform: uppercase; }
            .admin-footer code { color: #d85b61; }

            @media (max-width: 800px) {
                .hero-layout { grid-template-columns: 1fr; gap: 24px; }
                .hero-logo-area { justify-content: flex-start; }
                .hero-logo { width: min(72%, 300px); max-height: 190px; }
                .hero-titulo { font-size: clamp(2rem, 8vw, 3rem); letter-spacing: -1px; }
            }
            @media (max-width: 640px) {
                .admin-hero { padding: 32px 6vw 36px; }
                .hero-logo { width: min(78%, 260px); max-height: 160px; }
                .admin-hero::after { right: -30px; top: 5px; font-size: 13rem; }
                .secao { padding: 28px 5vw; }
                .atalhos-bar { align-items: stretch; }
                .atalhos-titulo { width: 100%; margin-bottom: 4px; }
                .btn-atalho { flex: 1; justify-content: center; }
                .modulos-grid { grid-template-columns: 1fr; }
            }
        </style>
    </head>
    <body>
        <%-- Inclui o menu do sistema --%>
        <jsp:include page="/menu.jsp"/>

        <div class="street-admin">

            <!-- HERO BANNER -->
            <section class="admin-hero">
                <div class="admin-hero-conteudo">
                    <div class="hero-layout">
                        <div class="hero-logo-area">
                            <img src="${pageContext.request.contextPath}/Imagens/logoVelvet.png" alt="Logo VelvetStreet" class="hero-logo">
                        </div>
                        <div class="hero-texto">
                            <h1 class="hero-titulo">Painel de <span class="destaque">Operações</span></h1>
                            <p>Gerencie os produtos, as vendas, as compras e os cadastros da loja em um só lugar.</p>
                            <!-- Busca rápida no frontend -->
                            <div class="busca-container">
                                <i class="fa-solid fa-magnifying-glass"></i>
                                <input type="text" id="filtroModulos" class="busca-input" placeholder="Buscar um módulo, produto, cliente...">
                            </div>
                        </div>
                    </div>
                </div>
            </section>

            <!-- ATALHOS RÁPIDOS PARA OPERAÇÕES CRÍTICAS -->
            <section class="secao" style="padding-bottom:10px;">
                <div class="atalhos-bar">
                    <span class="atalhos-titulo"><i class="fa-solid fa-bolt"></i> Acesso rápido:</span>
                    <a href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=cancelar" class="btn-atalho">
                        <i class="fa-solid fa-cart-shopping"></i> Venda
                    </a>
                    <a href="${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar" class="btn-atalho">
                        <i class="fa-solid fa-truck-ramp-box"></i> Compra
                    </a>
                    <a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar" class="btn-atalho">
                        <i class="fa-solid fa-shirt"></i> Produto
                    </a>
                    <a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar" class="btn-atalho">
                        <i class="fa-solid fa-user"></i> Cliente
                    </a>
                        <a href="${pageContext.request.contextPath}/Relatorios.jsp" class="btn-atalho">
    <i class="fa-solid fa-chart-column"></i> Relatórios
</a>
                </div>
            </section>

            <!-- BLOCO 1: MOVIMENTAÇÕES DE ESTOQUE E COMÉRCIO -->
            <section class="secao">
                <div class="secao-cabecalho">
                    <span class="rotulo">01 / Operação da loja</span>
                    <h2>Vendas, compras e produtos</h2>
                </div>

                <div class="modulos-grid">
                    
                    <div class="modulo-card" data-busca="venda itensvenda caixa faturamento">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-cart-shopping"></i><h3>Vendas</h3></div>
                            <p>Gestão de pedidos e vendas efetuadas (Tabelas: <code>venda</code> e <code>itensvenda</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=cancelar" class="btn-modulo">
                            <span>Gerenciar Vendas</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="compra itenscompra fornecedor reposicao">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-truck-ramp-box"></i><h3>Compras</h3></div>
                            <p>Entrada de suprimentos e mercadorias (Tabelas: <code>compra</code> e <code>itenscompra</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar" class="btn-modulo">
                            <span>Gerenciar Compras</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="produto roupa catalogo preco">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-shirt"></i><h3>Produtos</h3></div>
                            <p>Cadastro, precificação e controle de vestuário (Tabela: <code>produto</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar" class="btn-modulo">
                            <span>Gerenciar Produtos</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="estoque quantidade inventario saldo">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-boxes-stacked"></i><h3>Estoque</h3></div>
                            <p>Controle das quantidades fisicamente disponíveis (Tabela: <code>estoque</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar" class="btn-modulo">
                            <span>Consultar Estoque</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                </div>
            </section>

            <!-- BLOCO 2: ATORES E ENTIDADES (PESSOAS E EMPRESAS) -->
            <section class="secao" style="padding-top:0;">
                <div class="secao-cabecalho">
                    <span class="rotulo">02 / Relacionamentos</span>
                    <h2>Clientes e equipe</h2>
                </div>

                <div class="modulos-grid">

                    <div class="modulo-card" data-busca="cliente comprador consumidor cpf">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-user"></i><h3>Clientes</h3></div>
                            <p>Registros cadastrais, contato e CPF dos clientes (Tabela: <code>cliente</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar" class="btn-modulo">
                            <span>Gerenciar Clientes</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="funcionario operador equipe salario cargo">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-user-gear"></i><h3>Funcionários</h3></div>
                            <p>Gerenciamento da equipe de colaboradores e gerentes (Tabela: <code>funcionario</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar" class="btn-modulo">
                            <span>Gerenciar Equipe</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="fornecedor marca distribuidor telefone">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-truck"></i><h3>Fornecedores</h3></div>
                            <p>Manutenção das parcerias e fornecedores de peças (Tabela: <code>fornecedor</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador?opcao=cancelar" class="btn-modulo">
                            <span>Gerenciar Fornecedores</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                </div>
            </section>

            <!-- BLOCO 3: PARÂMETROS E CADASTROS DE APOIO -->
            <section class="secao" style="padding-top:0;">
                <div class="secao-cabecalho">
                    <span class="rotulo">03 / Organização</span>
                    <h2>Cadastros de apoio</h2>
                </div>

                <div class="modulos-grid">

                    <div class="modulo-card" data-busca="categoria tipo departamento">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-tags"></i><h3>Categoria</h3></div>
                            <p>Categorização de itens (Tabela: <code>categoria</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar" class="btn-modulo">
                            <span>Acessar</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="marca nike grife fabricantes">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-copyright"></i><h3>Marca</h3></div>
                            <p>Marcas e grifes do catálogo (Tabela: <code>marca</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador?opcao=cancelar" class="btn-modulo">
                            <span>Acessar</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="cupom desconto promocao roro">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-ticket"></i><h3>Cupom</h3></div>
                            <p>Cupons e promoções ativas (Tabela: <code>cupom</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CupomControlador?opcao=cancelar" class="btn-modulo">
                            <span>Acessar</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="formapagamento cartao debito credito cheque pix">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-credit-card"></i><h3>Forma de Pagamento</h3></div>
                            <p>Meios de pagamento aceitos (Tabela: <code>formapagamento</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador?opcao=cancelar" class="btn-modulo">
                            <span>Acessar</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="cidade uf estado machado">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-city"></i><h3>Cidade</h3></div>
                            <p>Municípios e UFs (Tabela: <code>cidade</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador?opcao=cancelar" class="btn-modulo">
                            <span>Acessar</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="modulo-card" data-busca="endereco rua bairro numero">
                        <div>
                            <div class="modulo-topo"><i class="fa-solid fa-location-dot"></i><h3>Endereço</h3></div>
                            <p>Logradouros e bairros (Tabela: <code>endereco</code>).</p>
                        </div>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/EnderecoControlador?opcao=cancelar" class="btn-modulo">
                            <span>Acessar</span><i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                </div>
            </section>

            <footer class="admin-footer">
                <strong>VelvetStreet</strong> &copy; Banco de Dados: <code>velvetstreet</code>
            </footer>

        </div>

        <!-- SCRIPT PARA FILTRO EM TEMPO REAL NOS CARDS -->
        <script>
            document.addEventListener("DOMContentLoaded", function () {
                const inputFiltro = document.getElementById("filtroModulos");
                const cards = document.querySelectorAll(".modulo-card");

                inputFiltro.addEventListener("keyup", function () {
                    const termo = inputFiltro.value.toLowerCase().trim();

                    cards.forEach(card => {
                        const texto = (card.innerText + " " + (card.getAttribute("data-busca") || "")).toLowerCase();
                        if (texto.includes(termo)) {
                            card.style.display = "flex";
                        } else {
                            card.style.display = "none";
                        }
                    });
                });
            });
        </script>
    </body>
</html>