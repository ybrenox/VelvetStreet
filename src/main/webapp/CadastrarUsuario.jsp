<%-- 
    Document   : CadastrarUsuario
    Created on : 19 de out. de 2026, 22:17:48
    Author     : breno
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastrar usuário | VelvetStreet</title>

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
            color: white;
        }

        .cadastro {
            width: 90%;
            max-width: 420px;
            padding: 30px;
            background: #1c1c1c;
            border-top: 4px solid #b00008;
            border-radius: 12px;
        }

        h1 {
            text-align: center;
        }

        h1 span {
            color: #b00008;
        }

        label {
            display: block;
            margin: 16px 0 7px;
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
            margin-top: 22px;
            padding: 12px;
            border: none;
            border-radius: 6px;
            background: #b00008;
            color: white;
            font-weight: bold;
            cursor: pointer;
        }

        a {
            display: block;
            margin-top: 18px;
            text-align: center;
            color: white;
            text-decoration: none;
        }

        .mensagem {
            text-align: center;
            color: #ff7777;
        }
    </style>
</head>
<body>

    <div class="cadastro">
        <h1>Velvet<span>Street</span></h1>
        <h3 style="text-align:center;">Cadastrar usuário</h3>

        <% if ("1".equals(request.getParameter("erro"))) { %>
            <p class="mensagem">Não foi possível cadastrar. Verifique os dados e tente outro nome de usuário.</p>
        <% } %>

        <% if ("1".equals(request.getParameter("sucesso"))) { %>
            <p style="text-align:center;color:#8fda9b;">
                Cadastro realizado! Você já pode entrar.
            </p>
        <% } %>

        <form action="${pageContext.request.contextPath}/CadastrarUsuarioControlador"
              method="post">
            
<%
    String erro = request.getParameter("erro");

    if ("email".equals(erro)) {
%>
    <p style="color: #ff7777; text-align: center;">
        Este e-mail já está cadastrado. Utilize outro e-mail.
    </p>
<%
    }
%>


            <label for="nomeusuario">Nome de usuário</label>
            <input type="text" id="nomeusuario" name="nomeusuario"
                   required maxlength="255" autocomplete="username">

            <label for="email">E-mail</label>
            <input type="email" id="email" name="email"
                   maxlength="255" autocomplete="email">

            <label for="senha">Senha</label>
            <input type="password" id="senha" name="senha"
                   required minlength="8" autocomplete="new-password">

            <label for="confirmarSenha">Confirmar senha</label>
            <input type="password" id="confirmarSenha"
                   name="confirmarSenha" required minlength="8"
                   autocomplete="new-password">

            <button type="submit">CADASTRAR</button>
        </form>

        <a href="${pageContext.request.contextPath}/Login.jsp">
            Voltar para o login
        </a>
    </div>

</body>
</html>
