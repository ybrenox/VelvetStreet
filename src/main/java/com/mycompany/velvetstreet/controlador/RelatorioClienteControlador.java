
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.modelo.dao.ClienteDao;
import com.mycompany.velvetstreet.entidade.Cliente;
import com.mycompany.velvetstreet.relatorios.RelatorioClienteExcel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/RelatorioClienteControlador")
public class RelatorioClienteControlador extends HttpServlet {

    private ClienteDao clienteDAO = new ClienteDao();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Cliente> clientes =
                clienteDAO.buscarTodosClientes();

        RelatorioClienteExcel relatorio =
                new RelatorioClienteExcel(clientes);

        relatorio.gerarRelatorio(response);
    }
}
