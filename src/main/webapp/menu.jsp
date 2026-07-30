<head>
    <link rel="stylesheet" href="css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">
</head>

<body>
    <nav class="navbar">

        <div class="logo">
            <img src="${pageContext.request.contextPath}/Imagens/logoVelvet.png" alt="VelvetStreet">
        </div>

        <ul class="nav-links">

            <li>
                <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
            </li>

            <li class="dropdown">
                <a href="#" id="cadastroMenu">Cadastro <i class="fa-solid fa-caret-down"></i></a>

                <ul class="submenu" id="submenuCadastro">
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar">Categoria</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador?opcao=cancelar">Cidade</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/CupomControlador?opcao=cancelar">Cupom</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/FornecedorControlador?opcao=cancelar">Fornecedor</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">Funcionário</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/MarcaControlador?opcao=cancelar">Marca</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/EnderecoControlador?opcao=cancelar">Endereço</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador?opcao=cancelar">Forma de Pagamento</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">Cliente</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar">Produto</a></li>
                </ul>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}${URL_BASE}/CompraControlador?opcao=cancelar">Compra</a>
            </li>

            <li>
                <a href="${pageContext.request.contextPath}/login.jsp">Login</a>
            </li>

        </ul>

        <div class="search-box">
            <i class="fa-solid fa-magnifying-glass"></i>
            <input type="text" placeholder="Buscar...">
        </div>

    </nav>
    <script>
        const menu = document.getElementById("cadastroMenu");
        const submenu = document.getElementById("submenuCadastro");
        const dropdown = document.querySelector(".dropdown");

        menu.addEventListener("click", function (e) {
            e.preventDefault();

            dropdown.classList.toggle("ativo");

            if (dropdown.classList.contains("ativo")) {
                submenu.style.display = "block";
            } else {
                submenu.style.display = "none";
            }
        });

        document.addEventListener("click", function (e) {
            if (!e.target.closest(".dropdown")) {
                submenu.style.display = "none";
                dropdown.classList.remove("ativo");
            }
        });
    </script>
</body>
