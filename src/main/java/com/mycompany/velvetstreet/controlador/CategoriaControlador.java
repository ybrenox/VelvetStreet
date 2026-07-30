/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Categoria;
import com.mycompany.velvetstreet.modelo.dao.CategoriaDao;
import com.mycompany.velvetstreet.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author breno
 */
    @WebServlet(WebConstante.BASE_PATH+"/CategoriaControlador")
public class CategoriaControlador extends HttpServlet{
    String codigoCategoria="", nomeCategoria="", opcao="";
    Categoria objCategoria = new Categoria();
    CategoriaDao objCategoriaDao = new CategoriaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoCategoria = request.getParameter("codigoCategoria");
            nomeCategoria = request.getParameter("nomeCategoria");
            
            switch(opcao){
                case "cadastrar": 
                    cadastrar(request,response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request,response);
                    break;
                case "executarAlterar":
                    executarAlterar(request,response);
                    break;
                    case "enviarExcluir":
                    enviarExcluir(request,response);
                    break;
                case "executarExcluir":
                    executarExcluir(request,response);
                    break;
                case "cancelar":
                    cancelar(request,response);
                default:
                    throw new IllegalArgumentException("opcao inválida: "+opcao);
            }
        }catch(NumberFormatException ex){//lida com os erros de conversão numérica
            response.getWriter().println("Erro: um ou mais parêmetrso não são válidos");
        }catch (IllegalArgumentException ex){// lida com erro de parêmetros ausentes
            response.getWriter().println("Erro um ou mais parâmetros ausentes");
        }
    }
    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setNomeCategoria(nomeCategoria);
        objCategoriaDao.salvar(objCategoria);
         request.setAttribute("mensagem","Categoria cadastrado com sucesso");
         encaminharPagina(request, response);
    }
    
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Categoria> listaCategoria = objCategoriaDao.buscarTodosCategorias();
        request.setAttribute("listaCategoria", listaCategoria);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCategoria.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoCategoria", codigoCategoria);
        request.setAttribute("nomeCategoria", nomeCategoria);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCategoria.setCodigoCategoria(Integer.valueOf(codigoCategoria));
        objCategoria.setNomeCategoria(nomeCategoria);
        objCategoriaDao.alterar(objCategoria);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoCategoria", codigoCategoria);
        request.setAttribute("nomeCategoria", nomeCategoria);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCategoria.setCodigoCategoria(Integer.valueOf(codigoCategoria));
        objCategoriaDao.excluir(objCategoria);
        request.setAttribute("mensagem", "Categoria excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCategoria", "");
        request.setAttribute("nomeCategoria", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }

}

