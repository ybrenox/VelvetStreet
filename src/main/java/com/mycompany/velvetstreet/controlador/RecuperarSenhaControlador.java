
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.modelo.dao.UsuarioDao;
import com.mycompany.velvetstreet.entidade.Usuario;
import com.mycompany.velvetstreet.modelo.dao.ConnectionFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Base64;

@WebServlet("/RecuperarSenhaControlador")
public class RecuperarSenhaControlador extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String nomeusuario = request.getParameter("nomeusuario");
            String email = request.getParameter("email");

            if (nomeusuario == null || nomeusuario.isBlank()
                    || email == null || email.isBlank()) {
                response.sendRedirect(request.getContextPath()
                        + "/EsqueciSenha.jsp?erro=1");
                return;
            }

            UsuarioDao dao = new UsuarioDao();
            Usuario usuario = dao.buscarPorNome(nomeusuario.trim());

            if (usuario == null || usuario.getEmail() == null
                    || !usuario.getEmail().trim()
                            .equalsIgnoreCase(email.trim())) {
                response.sendRedirect(request.getContextPath()
                        + "/EsqueciSenha.jsp?erro=1");
                return;
            }

            byte[] bytes = new byte[32];
            new SecureRandom().nextBytes(bytes);

            String token = Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(bytes);

            byte[] hashBytes = MessageDigest.getInstance("SHA-256")
                    .digest(token.getBytes(java.nio.charset.StandardCharsets.UTF_8));

            StringBuilder hash = new StringBuilder();
            for (byte b : hashBytes) {
                hash.append(String.format("%02x", b & 0xff));
            }

            LocalDateTime expiracao = LocalDateTime.now().plusMinutes(30);

            try (Connection conexao =
                    ConnectionFactory.getInstance().getConnection()) {

                conexao.setAutoCommit(false);

                try {
                    String invalidar = "UPDATE recuperacao_senha "
                            + "SET usado = TRUE "
                            + "WHERE usuario_id = ? AND usado = FALSE";

                    try (PreparedStatement ps =
                            conexao.prepareStatement(invalidar)) {
                        ps.setInt(1, usuario.getId());
                        ps.executeUpdate();
                    }

                    String inserir = "INSERT INTO recuperacao_senha "
                            + "(usuario_id, token_hash, expira_em, usado) "
                            + "VALUES (?, ?, ?, FALSE)";

                    try (PreparedStatement ps =
                            conexao.prepareStatement(inserir)) {
                        ps.setInt(1, usuario.getId());
                        ps.setString(2, hash.toString());
                        ps.setTimestamp(3, Timestamp.valueOf(expiracao));
                        ps.executeUpdate();
                    }

                    conexao.commit();

                } catch (Exception e) {
                    conexao.rollback();
                    throw e;
                }
            }

            response.sendRedirect(request.getContextPath()
                    + "/RedefinirSenha.jsp?token=" + token);

        } catch (Exception e) {
            log("Erro ao iniciar recuperação de senha.", e);

            if (!response.isCommitted()) {
                response.sendRedirect(request.getContextPath()
                        + "/EsqueciSenha.jsp?erro=1");
            }
        }
    }
}
