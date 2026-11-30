
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.modelo.dao.ConnectionFactory;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@WebServlet("/RedefinirSenhaControlador")
public class RedefinirSenhaControlador extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String token = request.getParameter("token");
        String senha = request.getParameter("senha");
        String confirmarSenha = request.getParameter("confirmarSenha");

        String contexto = request.getContextPath();

        if (token == null || token.isBlank()) {
            response.sendRedirect(contexto
                    + "/EsqueciSenha.jsp?erro=token");
            return;
        }

        if (senha == null || senha.length() < 8
                || confirmarSenha == null
                || !senha.equals(confirmarSenha)) {

            response.sendRedirect(contexto
                    + "/RedefinirSenha.jsp?token="
                    + URLEncoder.encode(token, StandardCharsets.UTF_8)
                    + "&erro=senha");
            return;
        }

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] bytes = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8));

            StringBuilder hash = new StringBuilder();

            for (byte b : bytes) {
                hash.append(String.format("%02x", b & 0xff));
            }

            try (Connection conexao = ConnectionFactory
                    .getInstance().getConnection()) {

                conexao.setAutoCommit(false);

                try {
                    String sql = "SELECT id, usuario_id "
                            + "FROM recuperacao_senha "
                            + "WHERE token_hash = ? "
                            + "AND usado = FALSE "
                            + "AND expira_em > ? FOR UPDATE";

                    int usuarioId;
                    int recuperacaoId;

                    try (PreparedStatement ps =
                            conexao.prepareStatement(sql)) {

                        ps.setString(1, hash.toString());

                        ps.setTimestamp(2,
                                Timestamp.valueOf(LocalDateTime.now()));

                        try (ResultSet rs = ps.executeQuery()) {

                            if (!rs.next()) {
                                conexao.rollback();

                                response.sendRedirect(contexto
                                        + "/EsqueciSenha.jsp?erro=token");
                                return;
                            }

                            recuperacaoId = rs.getInt("id");
                            usuarioId = rs.getInt("usuario_id");
                        }
                    }

                    String novaSenhaHash = BCrypt.hashpw(
                            senha, BCrypt.gensalt());

                    String atualizarUsuario =
                            "UPDATE usuario SET senhahash = ? WHERE id = ?";

                    try (PreparedStatement ps =
                            conexao.prepareStatement(atualizarUsuario)) {

                        ps.setString(1, novaSenhaHash);
                        ps.setInt(2, usuarioId);

                        if (ps.executeUpdate() != 1) {
                            throw new Exception(
                                    "Não foi possível atualizar a senha.");
                        }
                    }

                    String invalidarToken =
                            "UPDATE recuperacao_senha SET usado = TRUE "
                            + "WHERE id = ? AND usado = FALSE";

                    try (PreparedStatement ps =
                            conexao.prepareStatement(invalidarToken)) {

                        ps.setInt(1, recuperacaoId);

                        if (ps.executeUpdate() != 1) {
                            throw new Exception(
                                    "Não foi possível invalidar o token.");
                        }
                    }

                    conexao.commit();

                    response.sendRedirect(contexto
                            + "/Login.jsp?senhaAlterada=1");

                } catch (Exception e) {
                    conexao.rollback();
                    throw e;

                } finally {
                    conexao.setAutoCommit(true);
                }
            }

        } catch (Exception e) {
            log("Erro ao redefinir senha.", e);

            response.sendRedirect(contexto
                    + "/EsqueciSenha.jsp?erro=1");
        }
    }
}
