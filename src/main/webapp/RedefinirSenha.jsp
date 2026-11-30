
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Redefinir Senha | VelvetStreet</title>

    <style>
        * {
            box-sizing: border-box;
            font-family: 'Poppins', Arial, sans-serif;
        }

        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: #111;
            color: white;
            padding: 20px;
        }

        .caixa {
            width: 100%;
            max-width: 420px;
            background: #1c1c1c;
            padding: 35px;
            border-radius: 12px;
            border-top: 4px solid #b00008;
        }

        h1 {
            text-align: center;
            font-size: 26px;
        }

        p {
            color: #ccc;
            text-align: center;
            font-size: 14px;
        }

        label {
            display: block;
            margin-top: 18px;
            margin-bottom: 7px;
        }

        input {
            width: 100%;
            padding: 12px;
            background: #292929;
            border: 1px solid #444;
            border-radius: 6px;
            color: white;
        }

        button {
            width: 100%;
            margin-top: 24px;
            padding: 13px;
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

        .mensagem {
            text-align: center;
            color: #ff7777;
            margin-top: 15px;
        }

        .sucesso {
            text-align: center;
            color: #70d890;
            margin-top: 15px;
        }
    </style>
</head>

<body>
    <div class="caixa">
        <h1>Nova senha</h1>
        <p>Cadastre uma nova senha para sua conta VelvetStreet.</p>

        <%
            String token = request.getParameter("token");
            boolean tokenPresente = token != null && !token.isBlank();
            String erro = request.getParameter("erro");
        %>

        <% if (tokenPresente) { %>

            <% if ("senha".equals(erro)) { %>
                <div class="mensagem">
                    As senhas devem ter pelo menos 8 caracteres
                    e ser iguais.
                </div>
            <% } %>

            <form action="${pageContext.request.contextPath}/RedefinirSenhaControlador"
                  method="post">

                <input type="hidden" name="token"
                       value="<%= token.replace("&", "&amp;")
                                       .replace("\"", "&quot;")
                                       .replace("<", "&lt;")
                                       .replace(">", "&gt;") %>">

                <label for="senha">Nova senha</label>
                <input type="password"
                       id="senha"
                       name="senha"
                       minlength="8"
                       required
                       autocomplete="new-password">

                <label for="confirmarSenha">Confirmar nova senha</label>
                <input type="password"
                       id="confirmarSenha"
                       name="confirmarSenha"
                       minlength="8"
                       required
                       autocomplete="new-password">

                <button type="submit">REDEFINIR SENHA</button>
            </form>

        <% } else { %>

            <div class="mensagem">
                Link inválido. Solicite uma nova recuperação de senha.
            </div>

            <p>
                <a href="${pageContext.request.contextPath}/EsqueciSenha.jsp"
                   style="color: #ff5555; text-decoration: none;">
                    Solicitar nova recuperação
                </a>
            </p>

        <% } %>
    </div>
</body>
</html>
