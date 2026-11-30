
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Relatórios - VelvetStreet</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700;800&display=swap" rel="stylesheet">

    <style>
        :root {
            --vs-black: #090909;
            --vs-panel: #141414;
            --vs-panel-2: #1c1c1c;
            --vs-red: #B00008;
            --vs-red-dark: #790006;
            --vs-highlight: #E01822;
            --vs-white: #f8f8f8;
            --vs-muted: #aaa;
            --vs-line: #303030;
        }

        body {
            background: var(--vs-black);
        }

        .pagina-relatorios {
            font-family: 'Poppins', sans-serif;
            color: var(--vs-white);
            width: 90%;
            max-width: 1250px;
            margin: 0 auto;
            padding: 45px 0 65px;
        }

        .cabecalho-relatorios {
            margin-bottom: 45px;
            padding: 35px;
            background:
                radial-gradient(ellipse at 90% 15%, rgba(176,0,8,.25), transparent 40%),
                linear-gradient(115deg, #111, #1b090a);
            border: 1px solid #351114;
            border-left: 4px solid var(--vs-red);
            border-radius: 7px;
        }

        .titulo-relatorios {
            color: var(--vs-white) !important;
            font-size: clamp(2rem, 4vw, 3rem);
            font-weight: 800;
            margin: 0 0 12px;
            letter-spacing: -1px;
        }

        .titulo-relatorios i {
            color: var(--vs-highlight);
            margin-right: 10px;
        }

        .descricao-relatorios {
            color: #aaa;
            font-size: .95rem;
            margin: 0;
        }

        .secao-relatorios {
            margin-bottom: 45px;
        }

        .secao-relatorios h2 {
            color: var(--vs-white) !important;
            font-size: 1.25rem;
            font-weight: 700;
            margin-bottom: 22px;
            padding-bottom: 13px;
            border-bottom: 1px solid var(--vs-line);
        }

        .secao-relatorios h2 i {
            color: var(--vs-highlight);
            margin-right: 9px;
        }

        .grade-relatorios {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(230px, 1fr));
            gap: 18px;
        }

        .card-relatorio {
            position: relative;
            overflow: hidden;
            display: flex;
            flex-direction: column;
            background: linear-gradient(145deg, #191919, #111);
            padding: 24px;
            border-radius: 7px;
            border: 1px solid var(--vs-line);
            min-height: 225px;
            transition: transform .2s ease, border-color .2s ease;
        }

        .card-relatorio::before {
            content: "";
            position: absolute;
            top: 0;
            left: 0;
            width: 0;
            height: 3px;
            background: var(--vs-red);
            transition: width .25s ease;
        }

        .card-relatorio:hover {
            transform: translateY(-5px);
            border-color: #6b171b;
            background: linear-gradient(145deg, #202020, #121212);
        }

        .card-relatorio:hover::before {
            width: 100%;
        }

        .card-relatorio > i {
            display: flex;
            align-items: center;
            justify-content: center;
            width: 46px;
            height: 46px;
            background: var(--vs-red);
            color: white;
            border-radius: 5px;
            font-size: 1.2rem;
            margin-bottom: 18px;
            box-shadow: 0 5px 14px rgba(176,0,8,.2);
        }

        .card-relatorio h3 {
            color: var(--vs-white);
            font-size: 1rem;
            font-weight: 700;
            margin: 0 0 9px;
        }

        .card-relatorio p {
            color: var(--vs-muted);
            font-size: .83rem;
            line-height: 1.6;
            margin: 0 0 22px;
            flex: 1;
        }

        .botao-relatorio {
            display: flex;
            align-items: center;
            justify-content: space-between;
            width: 100%;
            background: #242424;
            color: var(--vs-white) !important;
            text-decoration: none;
            padding: 11px 13px;
            border: 1px solid #3b3b3b;
            border-radius: 4px;
            font-size: .76rem;
            font-weight: 700;
            letter-spacing: .7px;
            text-transform: uppercase;
            transition: all .2s ease;
        }

        .botao-relatorio i {
            color: var(--vs-highlight);
            transition: transform .2s ease;
        }

        .botao-relatorio:hover {
            background: var(--vs-red);
            border-color: var(--vs-red);
            color: white !important;
        }

        .botao-relatorio:hover i {
            color: white;
            transform: translateX(3px);
        }

        @media (max-width: 768px) {
            .pagina-relatorios {
                width: 92%;
                padding-top: 28px;
            }

            .cabecalho-relatorios {
                padding: 25px 20px;
            }

            .grade-relatorios {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>

<body>

    <jsp:include page="/menu.jsp"/>

    <main class="pagina-relatorios">

        <header class="cabecalho-relatorios">
            <h1 class="titulo-relatorios">
                <i class="fa-solid fa-chart-column"></i>
                Relatórios
            </h1>

            <p class="descricao-relatorios">
                Consulte informações e acompanhe os resultados do VelvetStreet.
            </p>
        </header>

        <!-- RELATÓRIOS EXCEL -->

        <section class="secao-relatorios">

            <h2>
                <i class="fa-solid fa-file-excel"></i>
                Relatórios Excel — Apache POI
            </h2>

            <div class="grade-relatorios">

                <div class="card-relatorio">
                    <i class="fa-solid fa-users"></i>
                    <h3>Funcionários</h3>
                    <p>Informações dos funcionários cadastrados.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioFuncionarioControlador">
                        <span>Gerar Excel</span>
                        <i class="fa-solid fa-download"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-user"></i>
                    <h3>Clientes</h3>
                    <p>Dados dos clientes cadastrados.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioClienteControlador">
                        <span>Gerar Excel</span>
                        <i class="fa-solid fa-download"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-truck"></i>
                    <h3>Fornecedores</h3>
                    <p>Informações dos fornecedores.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioFornecedorControlador">
                        <span>Gerar Excel</span>
                        <i class="fa-solid fa-download"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-box"></i>
                    <h3>Produtos por Categoria</h3>
                    <p>Produtos organizados por categoria.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioProdutoControlador">
                        <span>Gerar Excel</span>
                        <i class="fa-solid fa-download"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-cart-shopping"></i>
                    <h3>Compras por Fornecedor</h3>
                    <p>Compras realizadas de cada fornecedor.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioCompraControlador">
                        <span>Gerar Excel</span>
                        <i class="fa-solid fa-download"></i>
                    </a>
                </div>

            </div>
        </section>

        <!-- RELATÓRIOS PDF -->

        <section class="secao-relatorios">

            <h2>
                <i class="fa-solid fa-file-pdf"></i>
                Relatórios PDF — JasperReports
            </h2>

            <div class="grade-relatorios">

                <div class="card-relatorio">
                    <i class="fa-solid fa-calendar-days"></i>
                    <h3>Vendas por Período</h3>
                    <p>Consulta das vendas realizadas em determinado período.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioVendasPeriodoControlador">
                        <span>Gerar PDF</span>
                        <i class="fa-solid fa-file-pdf"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-user-tie"></i>
                    <h3>Vendas por Funcionário</h3>
                    <p>Acompanhamento das vendas realizadas por funcionário.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioVendasFuncionarioControlador">
                        <span>Gerar PDF</span>
                        <i class="fa-solid fa-file-pdf"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-credit-card"></i>
                    <h3>Vendas por Pagamento</h3>
                    <p>Vendas organizadas por forma de pagamento.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioVendasPagamentoControlador">
                        <span>Gerar PDF</span>
                        <i class="fa-solid fa-file-pdf"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-bag-shopping"></i>
                    <h3>Compras por Período</h3>
                    <p>Consulta das compras realizadas em determinado período.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioComprasPeriodoControlador">
                        <span>Gerar PDF</span>
                        <i class="fa-solid fa-file-pdf"></i>
                    </a>
                </div>

                <div class="card-relatorio">
                    <i class="fa-solid fa-clock-rotate-left"></i>
                    <h3>Histórico do Cliente</h3>
                    <p>Consulta do histórico de vendas dos clientes.</p>
                    <a class="botao-relatorio" href="${pageContext.request.contextPath}/RelatorioHistoricoClienteControlador">
                        <span>Gerar PDF</span>
                        <i class="fa-solid fa-file-pdf"></i>
                    </a>
                </div>

            </div>
        </section>

    </main>

</body>
</html>
