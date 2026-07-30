/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;
import com.mycompany.velvetstreet.entidade.FormaPagamento;
import com.mycompany.velvetstreet.modelo.dao.FormaPagamentoDao;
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
 * @author 17701408673
 */
@WebServlet(WebConstante.BASE_PATH+"/FormaPagamentoControlador")
public class FormaPagamentoControlador extends HttpServlet{
    String codigoFormaPagamento="", tipo="",opcao="";
    FormaPagamento objFormaPagamento = new FormaPagamento();
    FormaPagamentoDao objFormaPagamentoDao = new FormaPagamentoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoFormaPagamento = request.getParameter("codigoFormaPagamento");
            tipo = request.getParameter("tipo");
            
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
        objFormaPagamento.setTipo(tipo);
        objFormaPagamentoDao.salvar(objFormaPagamento);
         request.setAttribute("mensagem","FormaPagamento cadastrada com sucesso");
         encaminharPagina(request, response);


}
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<FormaPagamento> listaFormaPagamento = objFormaPagamentoDao.buscarTodasFormaPagamentos();
        request.setAttribute("listaFormaPagamento", listaFormaPagamento);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFormaPagamento.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoFormaPagamento", codigoFormaPagamento);
        request.setAttribute("tipo", tipo);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFormaPagamento.setCodigoFormaPagamento(Integer.valueOf(codigoFormaPagamento));
        objFormaPagamento.setTipo(tipo);
        objFormaPagamentoDao.alterar(objFormaPagamento);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoFormaPagamento", codigoFormaPagamento);
        request.setAttribute("tipo", tipo);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFormaPagamento.setCodigoFormaPagamento(Integer.valueOf(codigoFormaPagamento));
        objFormaPagamentoDao.excluir(objFormaPagamento);
        request.setAttribute("mensagem", "FormaPagamento excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoFormaPagamento", "0");
        request.setAttribute("tipo", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
    
}


