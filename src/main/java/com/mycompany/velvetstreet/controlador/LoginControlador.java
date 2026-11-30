
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Usuario;
import com.mycompany.velvetstreet.modelo.dao.UsuarioDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/LoginControlador")
public class LoginControlador extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nomeusuario = request.getParameter("nomeusuario");
        String senha = request.getParameter("senha");

        if (nomeusuario == null || senha == null
                || nomeusuario.trim().isEmpty()
                || senha.isEmpty()) {

            response.sendRedirect(
                    request.getContextPath() + "/Login.jsp?erro=1");
            return;
        }

        try {
            UsuarioDao dao = new UsuarioDao();
            Usuario usuario = dao.buscarPorNome(nomeusuario.trim());
            
System.out.println("ID do usuário encontrado: "
        + (usuario == null ? "não encontrado" : usuario.getId()));


            // Diagnóstico temporário: não imprime a senha nem o hash.
            System.out.println("===== DIAGNÓSTICO DO LOGIN =====");
            System.out.println("Usuário encontrado: " + (usuario != null));

            if (usuario != null) {
                String hash = usuario.getSenhahash();

                System.out.println("Hash carregado corretamente: "
                        + (hash != null && !hash.isBlank()));

                boolean senhaConfere = false;

                if (hash != null && !hash.isBlank()) {
                    try {
                        senhaConfere = BCrypt.checkpw(senha, hash);
                    } catch (IllegalArgumentException e) {
                        System.out.println("O hash armazenado é inválido.");
                    }
                }

                System.out.println("Senha confere: " + senhaConfere);
                System.out.println("================================");

                if (senhaConfere) {
                    HttpSession sessao = request.getSession(true);

                    sessao.setAttribute("usuarioLogado", usuario);
                    sessao.setAttribute(
                            "nomeusuario", usuario.getNomeusuario());

                    response.sendRedirect(
                            request.getContextPath() + "/index.jsp");
                    return;
                }
            } else {
                System.out.println("================================");
            }

            response.sendRedirect(
                    request.getContextPath() + "/Login.jsp?erro=1");

        } catch (SQLException e) {
            throw new ServletException(
                    "Erro ao consultar o usuário no banco de dados.", e);
        }
    }
}
