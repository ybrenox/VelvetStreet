/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.velvetstreet.controlador;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

 
String caminho = req.getRequestURI()
        .substring(req.getContextPath().length());


boolean paginaPublica =
        caminho.equals("/index.jsp")
        || caminho.equals("/Login.jsp")
        || caminho.equals("/EsqueciSenha.jsp")
        || caminho.equals("/CadastrarUsuario.jsp")
        || caminho.equals("/LoginControlador")
        || caminho.equals("/CadastrarUsuarioControlador")
        || caminho.equals("/RecuperarSenhaControlador")
        || caminho.equals("/RedefinirSenha.jsp")
        || caminho.equals("/RedefinirSenhaControlador")
        || caminho.startsWith("/css/")
        || caminho.startsWith("/Imagens/")
        || caminho.startsWith("/images/")
        || caminho.startsWith("/img/")
        || caminho.startsWith("/js/")
        || caminho.equals("/favicon.ico");


                

        HttpSession sessao = req.getSession(false);

        boolean autenticado = sessao != null
                && sessao.getAttribute("usuarioLogado") != null;

        if (paginaPublica || autenticado) {
            chain.doFilter(request, response);
        } else {
            resp.sendRedirect(
                    req.getContextPath() + "/Login.jsp"
            );
        }
    }
}

