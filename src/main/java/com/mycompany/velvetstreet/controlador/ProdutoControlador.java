/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Categoria;
import com.mycompany.velvetstreet.entidade.Marca;
import com.mycompany.velvetstreet.entidade.Produto;
import com.mycompany.velvetstreet.modelo.dao.CategoriaDao;
import com.mycompany.velvetstreet.modelo.dao.MarcaDao;
import com.mycompany.velvetstreet.servico.WebConstante;
import com.mycompany.velvetstreet.modelo.dao.ProdutoDao;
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


@WebServlet(WebConstante.BASE_PATH+"/ProdutoControlador")
public class ProdutoControlador extends HttpServlet{
    String codigoProduto="", nomeProduto="", precoVenda="", quantidadeEstoque="", marcaProduto="", categoriaProduto="", precoCompra="", opcao="";
    Produto objProduto= new Produto();
    ProdutoDao objProdutoDao = new ProdutoDao();
    MarcaDao objMarcaDao = new MarcaDao();
    CategoriaDao objCategoriaDao = new CategoriaDao();
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoProduto = request.getParameter("codigoProduto");
            nomeProduto = request.getParameter("nomeProduto");
            precoVenda = request.getParameter("precoVenda");
            quantidadeEstoque = request.getParameter("quantidadeEstoque");
            marcaProduto = request.getParameter("marcaProduto");
            categoriaProduto = request.getParameter("categoriaProduto");
            precoCompra = request.getParameter("precoCompra");
            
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
        objProduto.setNomeProduto(nomeProduto);
        objProduto.setPrecoVenda(Double.valueOf(precoVenda));
        objProduto.setPrecoCompra(Double.valueOf(precoCompra));
        objProduto.setQuantidadeEstoque(Integer.parseInt(quantidadeEstoque));
        objProduto.getMarca().setCodigoMarca(Integer.valueOf(marcaProduto));
        objProduto.getCategoria().setCodigoCategoria(Integer.valueOf(categoriaProduto));
        objProdutoDao.salvar(objProduto);
         request.setAttribute("mensagem","Produto cadastrado com sucesso");
         encaminharPagina(request, response);


}
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);
     
        List<Marca> listaMarca = objMarcaDao.buscarTodosMarcas();
        request.setAttribute("listaMarca", listaMarca);
        
        List<Categoria> listaCategoria = objCategoriaDao.buscarTodosCategorias();
        request.setAttribute("listaCategoria", listaCategoria);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroProduto.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoProduto", codigoProduto);
        request.setAttribute("nomeProduto", nomeProduto);
        request.setAttribute("precoVenda", precoVenda);
        request.setAttribute("precoCompra", precoCompra);
        request.setAttribute("quantidadeEstoque", quantidadeEstoque);
        request.setAttribute("marcaProduto", marcaProduto);
        request.setAttribute("categoriaProduto", categoriaProduto);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objProduto.setCodigoProduto(Integer.valueOf(codigoProduto));
        objProduto.setNomeProduto(nomeProduto);
        objProduto.setPrecoVenda(Double.valueOf(precoVenda));
        objProduto.setPrecoCompra(Double.valueOf(precoCompra));
        objProduto.setQuantidadeEstoque(Integer.parseInt(quantidadeEstoque));
        objProduto.getMarca().setCodigoMarca(Integer.valueOf(marcaProduto));
        objProduto.getCategoria().setCodigoCategoria(Integer.valueOf(categoriaProduto));
        objProdutoDao.alterar(objProduto);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoProduto", codigoProduto);
        request.setAttribute("nomeProduto", nomeProduto);
        request.setAttribute("precoVenda", precoVenda);
        request.setAttribute("precoCompra", precoCompra);
        request.setAttribute("quantidadeEstoque", quantidadeEstoque);
        request.setAttribute("marcaProduto", marcaProduto);
        request.setAttribute("categoriaProduto", categoriaProduto);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objProduto.setCodigoProduto(Integer.valueOf(codigoProduto));
        objProdutoDao.excluir(objProduto);
        request.setAttribute("mensagem", "Produto excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoProduto", "");
        request.setAttribute("nomeProduto", "");
        request.setAttribute("precoVenda", "");
        request.setAttribute("QuantidadeEstoque", "");
        request.setAttribute("marcaProduto", "");
        request.setAttribute("categoriaProduto", "");
        request.setAttribute("precoCompra", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }
    
    
}

