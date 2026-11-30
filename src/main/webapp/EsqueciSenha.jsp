<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Recuperar senha | VelvetStreet</title>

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
            padding: 20px;
        }

        .recuperacao {
            width: 90%;
            max-width: 420px;
            padding: 30px;
            background: #1c1c1c;
            border-top: 4px solid #b00008;
            border-radius: 12px;
        }

        h1, p {
            text-align: center;
        }

        h1 span {
            color: #b00008;
        }

        label {
            display: block;
            margin: 20px 0 7px;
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

        button:hover {
            background: #d0000a;
        }

        a {
            display: block;
            margin-top: 18px;
            text-align: center;
            color: white;
            text-decoration: none;
        }

        .mensagem {
            color: #8fda9b;
            text-align: center;
        }
    </style>
</head>

<body>
    <div class="recuperacao">
        <h1>Velvet<span>Street</span></h1>
        <p>Esqueceu sua senha?</p>
        <p>Informe seu nome de usuário e o e-mail cadastrado na conta.</p>

        <% if ("1".equals(request.getParameter("enviado"))) { %>
            <p class="mensagem">
                Se os dados corresponderem a uma conta, você receberá as instruções de recuperação.
            </p>
        <% } %>

        <form action="${pageContext.request.contextPath}/RecuperarSenhaControlador"
              method="post">

            <label for="nomeusuario">Nome de usuário</label>
            <input type="text" id="nomeusuario" name="nomeusuario"
                   required maxlength="100" autocomplete="username">

            <label for="email">E-mail cadastrado</label>
            <input type="email" id="email" name="email"
                   required maxlength="255" autocomplete="email">
            
            
<% if ("1".equals(request.getParameter("erro"))) { %>
    <p style="color: #ff7777; text-align: center;">
        Usuário ou e-mail incorreto. Confira os dados e tente novamente.
    </p>
<% } %>


            <button type="submit">RECUPERAR SENHA</button>
        </form>

        <a href="${pageContext.request.contextPath}/Login.jsp">
            Voltar para o login
        </a>
    </div>
</body>
</html>
