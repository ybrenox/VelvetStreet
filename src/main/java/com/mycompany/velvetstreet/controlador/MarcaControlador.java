/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

/**
 *
 * @author breno
 */
import com.mycompany.velvetstreet.entidade.Marca;
import com.mycompany.velvetstreet.modelo.dao.MarcaDao;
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
 * @author 17480220677
 */
@WebServlet(WebConstante.BASE_PATH+"/MarcaControlador")
public class MarcaControlador extends HttpServlet{
    String codigoMarca="", nomeMarca="", opcao="";
    Marca objMarca = new Marca();
    MarcaDao objMarcaDao = new MarcaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoMarca = request.getParameter("codigoMarca");
            nomeMarca = request.getParameter("nomeMarca");
            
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
        objMarca.setNomeMarca(nomeMarca);
        objMarcaDao.salvar(objMarca);
         request.setAttribute("mensagem","Marca cadastrado com sucesso");
         encaminharPagina(request, response);

}
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Marca> listaMarca = objMarcaDao.buscarTodosMarcas();
        request.setAttribute("listaMarca", listaMarca);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroMarca.jsp");
        dispacher.forward(request, response);
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoMarca", codigoMarca);
        request.setAttribute("nomeMarca", nomeMarca);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objMarca.setCodigoMarca(Integer.valueOf(codigoMarca));
        objMarca.setNomeMarca(nomeMarca);
        objMarcaDao.alterar(objMarca);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoMarca", codigoMarca);
        request.setAttribute("nomeMarca", nomeMarca);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objMarca.setCodigoMarca(Integer.valueOf(codigoMarca));
        objMarcaDao.excluir(objMarca);
        request.setAttribute("mensagem", "Marca excluída com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoMarca", "0");
        request.setAttribute("nomeMarca", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }

}

