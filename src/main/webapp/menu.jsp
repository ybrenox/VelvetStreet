<head>
    <link rel="stylesheet" href="css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Space+Grotesk:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>

<body>

    <nav class="navbar">

        <div class="logo">
            <img src="${pageContext.request.contextPath}/Imagens/logoVelvet.png" alt="VelvetStreet">
        </div>

        <ul class="nav-links">

            <li>
                <a href="${pageContext.request.contextPath}/index.jsp">
                    <i class="fa-solid fa-house"></i>
                    <span>Home</span>
                </a>
            </li>

            <li class="dropdown">

                <a href="#" id="cadastroMenu" aria-expanded="false">
                    <i class="fa-solid fa-layer-group"></i>
                    <span>Cadastros</span>
                    <i class="fa-solid fa-chevron-down seta-menu"></i>
                </a>

                <ul class="submenu" id="submenuCadastro">

                    <li class="submenu-titulo">GERENCIAMENTO</li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar">
                            <i class="fa-solid fa-tags"></i> Categoria
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador?opcao=cancelar">
                            <i class="fa-solid fa-city"></i> Cidade
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CupomControlador?opcao=cancelar">
                            <i class="fa-solid fa-ticket"></i> Cupom
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador?opcao=cancelar">
                            <i class="fa-solid fa-truck-fast"></i> Fornecedor
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">
                            <i class="fa-solid fa-users"></i> Funcionários
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador?opcao=cancelar">
                            <i class="fa-solid fa-copyright"></i> Marca
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/EnderecoControlador?opcao=cancelar">
                            <i class="fa-solid fa-location-dot"></i> Endereço
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador?opcao=cancelar">
                            <i class="fa-solid fa-credit-card"></i> Formas de pagamento
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">
                            <i class="fa-solid fa-user"></i> Clientes
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar">
                            <i class="fa-solid fa-shirt"></i> Produtos
                        </a>
                    </li>

                    <li class="submenu-divisor"></li>

                    <li class="submenu-titulo">MOVIMENTAÇÕES</li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar">
                            <i class="fa-solid fa-bag-shopping"></i> Compras
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=cancelar">
                            <i class="fa-solid fa-cash-register"></i> Vendas
                        </a>
                    </li>
                    <li>
    <a href="${pageContext.request.contextPath}/Relatorios.jsp">
        <i class="fa-solid fa-chart-column"></i>
        <span>Relatórios</span>
    </a>
</li>

                </ul>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar">
                    <i class="fa-solid fa-bag-shopping"></i>
                    <span>Compras</span>
                </a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=cancelar">
                    <i class="fa-solid fa-cash-register"></i>
                    <span>Vendas</span>
                </a>
            </li>

            
<% if (session.getAttribute("usuarioLogado") != null) { %>
    <li>
        <a href="${pageContext.request.contextPath}/LogoutControlador">
            <i class="fa-solid fa-right-from-bracket"></i>
            <span>Sair</span>
        </a>
    </li>
<% } else { %>
    <li>
        <a href="${pageContext.request.contextPath}/Login.jsp">
            <i class="fa-solid fa-right-to-bracket"></i>
            <span>Login</span>
        </a>
    </li>
<% } %>


        </ul>

       

    </nav>

    <script>
        const menu = document.getElementById("cadastroMenu");
        const submenu = document.getElementById("submenuCadastro");
        const dropdown = document.querySelector(".dropdown");

        menu.addEventListener("click", function (e) {
            e.preventDefault();

            const aberto = dropdown.classList.toggle("ativo");

            submenu.style.display = aberto ? "block" : "none";
            menu.setAttribute("aria-expanded", aberto);
        });

        document.addEventListener("click", function (e) {
            if (!e.target.closest(".dropdown")) {
                submenu.style.display = "none";
                dropdown.classList.remove("ativo");
                menu.setAttribute("aria-expanded", "false");
            }
        });
    </script>

</body>