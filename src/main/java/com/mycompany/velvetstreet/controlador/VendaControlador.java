/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Venda;
import com.mycompany.velvetstreet.entidade.FormaPagamento;
import com.mycompany.velvetstreet.entidade.Funcionario;
import com.mycompany.velvetstreet.entidade.Cliente;
import com.mycompany.velvetstreet.entidade.Endereco;
import com.mycompany.velvetstreet.modelo.dao.VendaDao;
import com.mycompany.velvetstreet.modelo.dao.FormaPagamentoDao;
import com.mycompany.velvetstreet.modelo.dao.FuncionarioDao;
import com.mycompany.velvetstreet.modelo.dao.ClienteDao;
import com.mycompany.velvetstreet.modelo.dao.EnderecoDao;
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
 * Controlador do Cabeçalho da Venda
 * @author breno
 */
@WebServlet(WebConstante.BASE_PATH+"/VendaControlador")
public class VendaControlador extends HttpServlet {

    String codigoVenda="", dataVenda="", funcionarioVenda="", formaPagamentoVenda="", clienteVenda="", enderecoClienteVenda="", opcao="";
    Venda objVenda = new Venda();
    VendaDao objVendaDao = new VendaDao();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    FormaPagamentoDao objFormaPagamentoDao = new FormaPagamentoDao();
    ClienteDao objClienteDao = new ClienteDao();
    EnderecoDao objEnderecoDao = new EnderecoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codigoVenda = request.getParameter("codigoVenda");
            dataVenda = request.getParameter("dataVenda");
            funcionarioVenda = request.getParameter("funcionarioVenda");
            formaPagamentoVenda = request.getParameter("formaPagamentoVenda");
            clienteVenda = request.getParameter("clienteVenda");
            enderecoClienteVenda = request.getParameter("enderecoClienteVenda");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }
        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos");
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objVenda.setDataVenda(LocalDate.parse(dataVenda));
        objVenda.getFuncionario().setCodigoFuncionario(Integer.valueOf(funcionarioVenda));
        objVenda.getFormaPagamento().setCodigoFormaPagamento(Integer.valueOf(formaPagamentoVenda));
        objVenda.getCliente().setCodigoCliente(Integer.valueOf(clienteVenda));
        objVenda.getEnderecoCliente().setCodigoEndereco(Integer.valueOf(enderecoClienteVenda));

        objVendaDao.salvar(objVenda);
        request.setAttribute("mensagem", "Venda cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Venda> listaVenda = objVendaDao.buscarTodosVendas();
        request.setAttribute("listaVenda", listaVenda);

        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);

        List<FormaPagamento> listaFormaPagamento = objFormaPagamentoDao.buscarTodasFormaPagamentos();
        request.setAttribute("listaFormaPagamento", listaFormaPagamento);

        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);

        List<Endereco> listaEndereco = objEnderecoDao.buscarTodosEnderecos();
        request.setAttribute("listaEndereco", listaEndereco);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroVenda.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoVenda", codigoVenda);
        request.setAttribute("dataVenda", dataVenda);
        request.setAttribute("funcionarioVenda", funcionarioVenda);
        request.setAttribute("formaPagamentoVenda", formaPagamentoVenda);
        request.setAttribute("clienteVenda", clienteVenda);
        request.setAttribute("enderecoClienteVenda", enderecoClienteVenda);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objVenda.setCodigoVenda(Integer.valueOf(codigoVenda));
        objVenda.setDataVenda(LocalDate.parse(dataVenda));
        objVenda.getFuncionario().setCodigoFuncionario(Integer.valueOf(funcionarioVenda));
        objVenda.getFormaPagamento().setCodigoFormaPagamento(Integer.valueOf(formaPagamentoVenda));
        objVenda.getCliente().setCodigoCliente(Integer.valueOf(clienteVenda));
        objVenda.getEnderecoCliente().setCodigoEndereco(Integer.valueOf(enderecoClienteVenda));

        objVendaDao.alterar(objVenda);
        request.setAttribute("mensagem", "Venda alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoVenda", codigoVenda);
        request.setAttribute("dataVenda", dataVenda);
        request.setAttribute("funcionarioVenda", funcionarioVenda);
        request.setAttribute("formaPagamentoVenda", formaPagamentoVenda);
        request.setAttribute("clienteVenda", clienteVenda);
        request.setAttribute("enderecoClienteVenda", enderecoClienteVenda);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão excluir para confirmar");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objVenda.setCodigoVenda(Integer.valueOf(codigoVenda));
        objVendaDao.excluir(objVenda);
        request.setAttribute("mensagem", "Venda excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoVenda", "");
        request.setAttribute("dataVenda", "");
        request.setAttribute("funcionarioVenda", "");
        request.setAttribute("formaPagamentoVenda", "");
        request.setAttribute("clienteVenda", "");
        request.setAttribute("enderecoClienteVenda", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}