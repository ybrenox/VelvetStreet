
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.modelo.dao.FornecedorDao;
import com.mycompany.velvetstreet.relatorios.RelatorioFornecedorExcel;
import com.mycompany.velvetstreet.entidade.Fornecedor;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/RelatorioFornecedorControlador")
public class RelatorioFornecedorControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        FornecedorDao fornecedorDAO = new FornecedorDao();

        List<Fornecedor> fornecedores =
                fornecedorDAO.buscarTodosFornecedors();

        RelatorioFornecedorExcel relatorio =
                new RelatorioFornecedorExcel();

        relatorio.gerarRelatorio(response, fornecedores);
    }
}
