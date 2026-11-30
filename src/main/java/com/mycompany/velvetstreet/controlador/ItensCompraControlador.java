/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Produto;
import com.mycompany.velvetstreet.entidade.ItensCompra;
import com.mycompany.velvetstreet.modelo.dao.ProdutoDao;
import com.mycompany.velvetstreet.modelo.dao.ItensCompraDao;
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
 * Controlador dos Itens da Compra (Funcionamento tipo PDV)
 * @author 17701408673
 */
@WebServlet(WebConstante.BASE_PATH + "/ItensCompraControlador")
public class ItensCompraControlador extends HttpServlet {
    
    private final ItensCompraDao objItensCompraDao = new ItensCompraDao();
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
            
            String compra = request.getParameter("compra"); // Recebe o ID da compra principal
            
            switch (opcao) {
                case "abrirTela": 
                    encaminharPagina(request, response, compra);
                    break;
                case "adicionarItem": 
                    adicionarItem(request, response, compra);
                    break;
                case "removerItem": 
                    removerItem(request, response, compra);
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

    protected void adicionarItem(HttpServletRequest request, HttpServletResponse response, String compra) throws ServletException, IOException {
        String valorItem = request.getParameter("valorItem");
        String quantidade = request.getParameter("quantidade");
        String produto = request.getParameter("produto");

        ItensCompra objItensCompra = new ItensCompra();
        objItensCompra.setValorItem(Double.parseDouble(valorItem));
        objItensCompra.setQuantidade(Integer.parseInt(quantidade));
        objItensCompra.getCompra().setCodigoCompra(Integer.valueOf(compra));
        objItensCompra.getProduto().setCodigoProduto(Integer.valueOf(produto));
        
        objItensCompraDao.salvar(objItensCompra);
        request.setAttribute("mensagem", "Item adicionado à compra com sucesso!");
        encaminharPagina(request, response, compra);
    }

    protected void removerItem(HttpServletRequest request, HttpServletResponse response, String compra) throws ServletException, IOException {
        String codigoItensCompra = request.getParameter("codigoItensCompra");
        
        ItensCompra objItensCompra = new ItensCompra();
        objItensCompra.setCodigoItensCompra(Integer.valueOf(codigoItensCompra));
        
        objItensCompraDao.excluir(objItensCompra);
        
        request.setAttribute("mensagem", "Item removido da compra!");
        encaminharPagina(request, response, compra);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response, String compra) throws ServletException, IOException {
        // 1. Carrega todos os produtos disponíveis para a lista da esquerda
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);
        
        // 2. Garante que apenas os itens da compra atual sejam mostrados na lista da direita
        if (compra != null && !compra.isEmpty()) {
            List<ItensCompra> listaItensDestaCompra = objItensCompraDao.buscarItensPorCompraId(Integer.parseInt(compra));
            request.setAttribute("listaItensDestaCompra", listaItensDestaCompra);
            request.setAttribute("codigoCompra", compra); // Devolve o ID da compra para a JSP manter a referência
        }
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroItensCompra.jsp");
        dispacher.forward(request, response);
    }
}