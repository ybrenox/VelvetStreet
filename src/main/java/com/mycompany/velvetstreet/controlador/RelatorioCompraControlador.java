
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.entidade.Compra;
import com.mycompany.velvetstreet.modelo.dao.CompraDao;
import com.mycompany.velvetstreet.relatorios.RelatorioCompraExcel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/RelatorioCompraControlador")
public class RelatorioCompraControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        CompraDao compraDAO = new CompraDao();

        List<Compra> compras =
                compraDAO.buscarTodosCompras();

        RelatorioCompraExcel relatorio =
                new RelatorioCompraExcel();

        relatorio.gerarRelatorio(response, compras);
    }
}
