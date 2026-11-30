<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login | VelvetStreet</title>

    <style>
        * {
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background: #111;
            color: #fff;
        }

        .login {
            width: 90%;
            max-width: 400px;
            padding: 35px;
            background: #1c1c1c;
            border-radius: 12px;
            border-top: 4px solid #b00008;
        }

        h1 {
            text-align: center;
            margin-top: 0;
        }

        h1 span {
            color: #b00008;
        }

        label {
            display: block;
            margin: 18px 0 7px;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #444;
            border-radius: 6px;
            background: #292929;
            color: white;
        }

        button {
            width: 100%;
            margin-top: 25px;
            padding: 12px;
            border: none;
            border-radius: 6px;
            background: #b00008;
            color: white;
            font-weight: bold;
            cursor: pointer;
        }

        button:hover {
            background: #d0000a;
        }

        .erro {
            color: #ff7777;
            text-align: center;
        }

        .sucesso {
            color: #70d890;
            text-align: center;
        }

        .link {
            display: block;
            margin-top: 18px;
            text-align: center;
            color: #ddd;
            text-decoration: none;
        }

        .link:hover {
            color: #ff5555;
        }

        .cadastro {
            margin-top: 25px;
            padding-top: 18px;
            border-top: 1px solid #444;
            text-align: center;
            color: #ccc;
            font-size: 14px;
        }

        .cadastro a {
            display: inline-block;
            margin-top: 8px;
            color: #ff5555;
            text-decoration: none;
            font-weight: bold;
        }

        .cadastro a:hover {
            color: #fff;
        }
    </style>
</head>
<body>

    <div class="login">
        <h1>Velvet<span>Street</span></h1>
        <p style="text-align:center;">Acesse sua conta</p>

        <% if ("1".equals(request.getParameter("erro"))) { %>
            <p class="erro">Usuário ou senha inválidos.</p>
        <% } %>

        <% if ("1".equals(request.getParameter("senhaAlterada"))) { %>
            <p class="sucesso">
                Senha alterada com sucesso! Faça login com sua nova senha.
            </p>
        <% } %>

        <form action="${pageContext.request.contextPath}/LoginControlador"
              method="post">

            <label for="nomeusuario">Nome de usuário</label>
            <input type="text" id="nomeusuario" name="nomeusuario"
                   required autocomplete="username">

            <label for="senha">Senha</label>
            <input type="password" id="senha" name="senha"
                   required autocomplete="current-password">

            <a class="link"
               href="${pageContext.request.contextPath}/EsqueciSenha.jsp">
                Esqueci minha senha
            </a>

            <button type="submit">ENTRAR</button>
        </form>

        <div class="cadastro">
            <p>Não tem uma conta?</p>

            <a href="${pageContext.request.contextPath}/CadastrarUsuario.jsp">
                CRIAR USUÁRIO
            </a>
        </div>

    </div>

</body>
</html>
