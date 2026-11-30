/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Cidade;
import com.mycompany.velvetstreet.entidade.UF;
import com.mycompany.velvetstreet.modelo.dao.CidadeDao;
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
@WebServlet(WebConstante.BASE_PATH+"/CidadeControlador")
public class CidadeControlador extends HttpServlet{
    String codigoCidade="", nomeCidade="", uf="", opcao="";
    Cidade objCidade = new Cidade();
    CidadeDao objCidadeDao = new CidadeDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoCidade = request.getParameter("codigoCidade");
            nomeCidade = request.getParameter("nomeCidade");
            uf = request.getParameter("uf");
            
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
        objCidade.setNomeCidade(nomeCidade);
        objCidade.setUf(uf);
        objCidadeDao.salvar(objCidade);
         request.setAttribute("mensagem","Cidade cadastrada com sucesso");
         encaminharPagina(request, response);

}
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
    List<Cidade> listaCidade = objCidadeDao.buscarTodasCidades();
    request.setAttribute("listaCidade", listaCidade);
    request.setAttribute("UF", UF.values());
    RequestDispatcher dispatcher =
    request.getRequestDispatcher("/CadastroCidade.jsp");
    dispatcher.forward(request, response);
}
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoCidade", codigoCidade);
        request.setAttribute("nomeCidade", nomeCidade);
        request.setAttribute("uf", uf);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCidade.setCodigoCidade(Integer.valueOf(codigoCidade));
        objCidade.setNomeCidade(nomeCidade);
        objCidade.setUf(uf);
        objCidadeDao.alterar(objCidade);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoCidade", codigoCidade);
        request.setAttribute("nomeCidade", nomeCidade);
        request.setAttribute("uf", uf);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCidade.setCodigoCidade(Integer.valueOf(codigoCidade));
        objCidadeDao.excluir(objCidade);
        request.setAttribute("mensagem", "Cidade excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCidade", "0");
        request.setAttribute("nomeCidade", "");
        request.setAttribute("uf", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }

}

