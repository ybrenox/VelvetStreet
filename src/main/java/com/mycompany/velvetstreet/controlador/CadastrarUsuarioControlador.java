
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Usuario;
import com.mycompany.velvetstreet.modelo.dao.UsuarioDao;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CadastrarUsuarioControlador")
public class CadastrarUsuarioControlador extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nome = request.getParameter("nomeusuario");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");
        String confirmarSenha = request.getParameter("confirmarSenha");

        String pagina = request.getContextPath()
                + "/CadastrarUsuario.jsp";

        if (nome == null || senha == null || confirmarSenha == null
                || nome.trim().isEmpty()
                || senha.length() < 8
                || !senha.equals(confirmarSenha)) {

            response.sendRedirect(pagina + "?erro=1");
            return;
        }

        try {
            UsuarioDao dao = new UsuarioDao();

            // Verifica se o e-mail foi informado.
            if (email == null || email.trim().isEmpty()) {
                response.sendRedirect(pagina + "?erro=1");
                return;
            }

            email = email.trim();

            // Verifica se o e-mail já está cadastrado.
            if (dao.emailExiste(email)) {
                response.sendRedirect(pagina + "?erro=email");
                return;
            }

            // Verifica se o nome de usuário já existe.
            if (dao.buscarPorNome(nome.trim()) != null) {
                response.sendRedirect(pagina + "?erro=1");
                return;
            }

            Usuario usuario = new Usuario();
            usuario.setNomeusuario(nome.trim());
            usuario.setSenhahash(senha);
            usuario.setEmail(email);

            if (dao.cadastrar(usuario)) {
                response.sendRedirect(pagina + "?sucesso=1");
            } else {
                response.sendRedirect(pagina + "?erro=1");
            }

        } catch (SQLException e) {
            throw new ServletException(
                    "Erro ao cadastrar usuário.", e);
        }
    }
}
