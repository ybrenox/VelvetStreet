/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Compra;
import com.mycompany.velvetstreet.entidade.FormaPagamento;
import com.mycompany.velvetstreet.entidade.Fornecedor;
import com.mycompany.velvetstreet.entidade.Funcionario;
import com.mycompany.velvetstreet.modelo.dao.CompraDao;
import com.mycompany.velvetstreet.modelo.dao.FormaPagamentoDao;
import com.mycompany.velvetstreet.modelo.dao.FornecedorDao;
import com.mycompany.velvetstreet.modelo.dao.FuncionarioDao;
import com.mycompany.velvetstreet.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author breno
 */
@WebServlet(WebConstante.BASE_PATH+"/CompraControlador")
public class CompraControlador extends HttpServlet{
    String codigoCompra="", dataCompra="", funcionarioCompra="", formaPagamentoCompra="", fornecedorCompra="", opcao="";
    Compra objCompra = new Compra();
    CompraDao objCompraDao = new CompraDao();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    FormaPagamentoDao objFormaPagamentoDao = new FormaPagamentoDao();
    FornecedorDao objFornecedorDao = new FornecedorDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoCompra = request.getParameter("codigoCompra");
            dataCompra = request.getParameter("dataCompra");
            funcionarioCompra = request.getParameter("funcionarioCompra");
            formaPagamentoCompra = request.getParameter("formaPagamentoCompra");
            fornecedorCompra = request.getParameter("fornecedorCompra");
            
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
        objCompra.setDataCompra(LocalDate.parse(dataCompra));
        objCompra.getFuncionario().setCodigoFuncionario(Integer.valueOf(funcionarioCompra));
        objCompra.getFormaPagamento().setCodigoFormaPagamento(Integer.valueOf(formaPagamentoCompra));
        objCompra.getFornecedor().setCodigoFornecedor(Integer.valueOf(fornecedorCompra));
        /*try {
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            Date dataCompraFormatada = formato.parse(dataCompra);
            objCompra.setDataCompra(dataCompraFormatada);
        } catch (Exception e) {
            System.out.println("Erro ao converter data: " + dataCompra);
            e.printStackTrace();
        };*/
        objCompraDao.salvar(objCompra);
         request.setAttribute("mensagem","Compra cadastrada com sucesso");
         encaminharPagina(request, response);
    }
    
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Compra> listaCompra = objCompraDao.buscarTodosCompras();
        
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);
        
        List<FormaPagamento> listaFormaPagamento = objFormaPagamentoDao.buscarTodasFormaPagamentos();
        request.setAttribute("listaFormaPagamento", listaFormaPagamento);
        
        List<Fornecedor> listaFornecedor = objFornecedorDao.buscarTodosFornecedors();
        request.setAttribute("listaFornecedor", listaFornecedor);
        
        
        request.setAttribute("listaCompra", listaCompra);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCompra.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    request.setAttribute("codigoCompra", codigoCompra);
    request.setAttribute("dataCompra", dataCompra);
    request.setAttribute("funcionarioCompra", funcionarioCompra);
    request.setAttribute("formaPagamentoCompra", formaPagamentoCompra);
    request.setAttribute("fornecedorCompra", fornecedorCompra);

    request.setAttribute("opcao", "executarAlterar");
    request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");

    encaminharPagina(request, response);
}
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    objCompra.setCodigoCompra(Integer.valueOf(codigoCompra));
    objCompra.setDataCompra(LocalDate.parse(dataCompra));
    objCompra.getFuncionario().setCodigoFuncionario(Integer.valueOf(funcionarioCompra));
    objCompra.getFormaPagamento().setCodigoFormaPagamento(Integer.valueOf(formaPagamentoCompra));
    objCompra.getFornecedor().setCodigoFornecedor(Integer.valueOf(fornecedorCompra));

    objCompraDao.alterar(objCompra);

    request.setAttribute("mensagem", "Compra alterada com sucesso");
    encaminharPagina(request, response);
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    request.setAttribute("codigoCompra", codigoCompra);

    request.setAttribute("dataCompra", dataCompra);
    request.setAttribute("funcionarioCompra", funcionarioCompra);
    request.setAttribute("formaPagamentoCompra", formaPagamentoCompra);
    request.setAttribute("fornecedorCompra", fornecedorCompra);

    request.setAttribute("opcao", "executarExcluir");
    request.setAttribute("mensagem", "Clique no botão salvar para excluir");

    encaminharPagina(request, response);
}
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCompra.setCodigoCompra(Integer.valueOf(codigoCompra));
        objCompraDao.excluir(objCompra);
        request.setAttribute("mensagem", "Compra excluída com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCompra", "");
        request.setAttribute("dataCompra", "");
        request.setAttribute("funcionarioCompra", "");
        request.setAttribute("formaPagamentoCompra", "");
        request.setAttribute("fornecedorCompra", "");
        encaminharPagina(request, response);

    }

}
