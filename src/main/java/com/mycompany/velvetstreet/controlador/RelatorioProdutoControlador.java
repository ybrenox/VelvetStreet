
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Produto;
import com.mycompany.velvetstreet.modelo.dao.ProdutoDao;
import com.mycompany.velvetstreet.relatorios.RelatorioProdutoExcel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/RelatorioProdutoControlador")
public class RelatorioProdutoControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        ProdutoDao produtoDAO = new ProdutoDao();

        List<Produto> produtos =
                produtoDAO.buscarTodosProdutos();

        RelatorioProdutoExcel relatorio =
                new RelatorioProdutoExcel();

        relatorio.gerarRelatorio(response, produtos);
    }
}
