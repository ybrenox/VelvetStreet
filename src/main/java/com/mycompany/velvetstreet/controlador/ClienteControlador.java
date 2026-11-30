/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Endereco;
import com.mycompany.velvetstreet.entidade.Cliente;
import com.mycompany.velvetstreet.modelo.dao.EnderecoDao;
import com.mycompany.velvetstreet.modelo.dao.ClienteDao;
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
@WebServlet(WebConstante.BASE_PATH+"/ClienteControlador")
public class ClienteControlador extends HttpServlet{
    String codigoCliente="", cpfCliente="", nomeCliente="", emailCliente="", telefoneCliente="", nascimentoCliente="", enderecoCliente="", opcao="";
    Cliente objCliente= new Cliente();
    ClienteDao objClienteDao = new ClienteDao();
    EnderecoDao objEnderecoDao = new EnderecoDao();
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoCliente = request.getParameter("codigoCliente");
            cpfCliente = request.getParameter("cpfCliente");
            nomeCliente = request.getParameter("nomeCliente");
            emailCliente = request.getParameter("emailCliente");
            telefoneCliente = request.getParameter("telefoneCliente");
            nascimentoCliente = request.getParameter("nascimentoCliente");
            enderecoCliente = request.getParameter("enderecoCliente");
            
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
        objCliente.setCpfCliente(cpfCliente);
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setEmailCliente(emailCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setNascimentoCliente(LocalDate.parse(nascimentoCliente));
        objCliente.getEndereco().setCodigoEndereco(Integer.valueOf(enderecoCliente));
        objClienteDao.salvar(objCliente);
         request.setAttribute("mensagem","Cliente cadastrado com sucesso");
         encaminharPagina(request, response);


}
    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);
        
        List<Endereco> listaEndereco = objEnderecoDao.buscarTodosEnderecos();
        request.setAttribute("listaEndereco", listaEndereco);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispacher.forward(request, response);
        
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoCliente", codigoCliente);
        request.setAttribute("cpfCliente", cpfCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("emailCliente", emailCliente);
        request.setAttribute("telefoneCliente", telefoneCliente);
        request.setAttribute("nascimentoCliente", nascimentoCliente);
        request.setAttribute("enderecoCliente", enderecoCliente);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCliente.setCodigoCliente(Integer.valueOf(codigoCliente));
        objCliente.setCpfCliente(cpfCliente);
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setEmailCliente(emailCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setNascimentoCliente(LocalDate.parse(nascimentoCliente));
        objCliente.getEndereco().setCodigoEndereco(Integer.valueOf(enderecoCliente));
        objClienteDao.alterar(objCliente);
        encaminharPagina(request, response);
        
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codigoCliente", codigoCliente);
        request.setAttribute("cpfCliente", cpfCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("emailCliente", emailCliente);
        request.setAttribute("telefoneCliente", telefoneCliente);
        request.setAttribute("nascimentoCliente", nascimentoCliente);
        request.setAttribute("enderecoCliente", enderecoCliente);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objCliente.setCodigoCliente(Integer.valueOf(codigoCliente));
        objClienteDao.excluir(objCliente);
        request.setAttribute("mensagem", "Cliente excluído com sucesso");
        encaminharPagina(request, response);
    }
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCliente", "");
        request.setAttribute("cpfCliente", "");
        request.setAttribute("nomeCliente", "");
        request.setAttribute("emailCliente", "");
        request.setAttribute("telefoneCliente", "");
        request.setAttribute("nascimentoCliente", "");
        request.setAttribute("enderecoCliente", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }
}
