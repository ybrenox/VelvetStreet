/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Fornecedor;
import com.mycompany.velvetstreet.modelo.dao.FornecedorDao;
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
@WebServlet(WebConstante.BASE_PATH+"/FornecedorControlador")
public class FornecedorControlador extends HttpServlet{
    String codigoFornecedor="", nomeFornecedor="", telefoneFornecedor="", opcao="";
    Fornecedor objFornecedor = new Fornecedor();
    FornecedorDao objFornecedorDao = new FornecedorDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoFornecedor = request.getParameter("codigoFornecedor");
            nomeFornecedor = request.getParameter("nomeFornecedor");
            telefoneFornecedor = request.getParameter("telefoneFornecedor");
            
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
        objFornecedor.setNomeFornecedor(nomeFornecedor);
        objFornecedor.setTelefoneFornecedor(telefoneFornecedor);
        objFornecedorDao.salvar(objFornecedor);
         request.setAttribute("mensagem","Fornecedor cadastrado com sucesso");
         encaminharPagina(request, response);

}
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Fornecedor> listaFornecedor = objFornecedorDao.buscarTodosFornecedors();
        request.setAttribute("listaFornecedor", listaFornecedor);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFornecedor.jsp");
        dispacher.forward(request, response);
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoFornecedor", codigoFornecedor);
        request.setAttribute("nomeFornecedor", nomeFornecedor);
        request.setAttribute("telefoneFornecedor", telefoneFornecedor);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFornecedor.setCodigoFornecedor(Integer.valueOf(codigoFornecedor));
        objFornecedor.setNomeFornecedor(nomeFornecedor);
        objFornecedor.setTelefoneFornecedor(telefoneFornecedor);
        objFornecedorDao.alterar(objFornecedor);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoFornecedor", codigoFornecedor);
        request.setAttribute("nomeFornecedor", nomeFornecedor);
        request.setAttribute("telefoneFornecedor", telefoneFornecedor);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFornecedor.setCodigoFornecedor(Integer.valueOf(codigoFornecedor));
        objFornecedorDao.excluir(objFornecedor);
        request.setAttribute("mensagem", "Fornecedor excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoFornecedor", "0");
        request.setAttribute("nomeFornecedor", "");
        request.setAttribute("telefoneFornecedor", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }

}

