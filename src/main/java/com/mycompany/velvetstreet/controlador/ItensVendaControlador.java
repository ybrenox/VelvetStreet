/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Produto;
import com.mycompany.velvetstreet.entidade.ItensVenda;
import com.mycompany.velvetstreet.modelo.dao.ProdutoDao;
import com.mycompany.velvetstreet.modelo.dao.ItensVendaDao;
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
 * Controlador dos Itens da Venda (Funcionamento tipo PDV)
 * @author 17701408673
 */
@WebServlet(WebConstante.BASE_PATH + "/ItensVendaControlador")
public class ItensVendaControlador extends HttpServlet {

    private final ItensVendaDao objItensVendaDao = new ItensVendaDao();
    private final ProdutoDao objProdutoDao = new ProdutoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processarRequisicao(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processarRequisicao(request, response);
    }

    private void processarRequisicao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "abrirTela";
            }

            String venda = request.getParameter("venda"); // Recebe o ID da venda principal

            switch (opcao) {
                case "abrirTela":
                    encaminharPagina(request, response, venda);
                    break;
                case "adicionarItem":
                    adicionarItem(request, response, venda);
                    break;
                case "removerItem":
                    removerItem(request, response, venda);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }
        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros numéricos não são válidos.");
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        } catch (Exception ex) {
            response.getWriter().println("Erro inesperado: " + ex.getMessage());
        }
    }

    protected void adicionarItem(HttpServletRequest request, HttpServletResponse response, String venda) throws ServletException, IOException {
        String valorVenda = request.getParameter("valorVenda");
        String quantidade = request.getParameter("quantidade");
        String produto = request.getParameter("produto");

        ItensVenda objItensVenda = new ItensVenda();
        objItensVenda.setValorVenda(Double.parseDouble(valorVenda));
        objItensVenda.setQuantidade(Integer.parseInt(quantidade));
        objItensVenda.getVenda().setCodigoVenda(Integer.valueOf(venda));
        objItensVenda.getProduto().setCodigoProduto(Integer.valueOf(produto));

        objItensVendaDao.salvar(objItensVenda);
        request.setAttribute("mensagem", "Item adicionado à venda com sucesso!");
        encaminharPagina(request, response, venda);
    }

    protected void removerItem(HttpServletRequest request, HttpServletResponse response, String venda) throws ServletException, IOException {
        String codigoItensVenda = request.getParameter("codigoItensVenda");

        ItensVenda objItensVenda = new ItensVenda();
        objItensVenda.setCodigoItensVenda(Integer.valueOf(codigoItensVenda));

        objItensVendaDao.excluir(objItensVenda);

        request.setAttribute("mensagem", "Item removido da venda!");
        encaminharPagina(request, response, venda);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response, String venda) throws ServletException, IOException {
        // 1. Carrega todos os produtos disponíveis para a lista da esquerda
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);

        // 2. Garante que apenas os itens da venda atual sejam mostrados na lista da direita
        if (venda != null && !venda.isEmpty()) {
            List<ItensVenda> listaItensDestaVenda = objItensVendaDao.buscarItensPorVendaId(Integer.parseInt(venda));
            request.setAttribute("listaItensDestaVenda", listaItensDestaVenda);
            request.setAttribute("codigoVenda", venda); // Devolve o ID da venda para a JSP manter a referência
        }

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroItensVenda.jsp");
        dispacher.forward(request, response);
    }
}