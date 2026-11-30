
package com.mycompany.velvetstreet.controlador;

import com.mycompany.velvetstreet.modelo.dao.FuncionarioDao;
import com.mycompany.velvetstreet.entidade.Funcionario;
import com.mycompany.velvetstreet.relatorios.RelatorioFuncionarioExcel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/RelatorioFuncionarioControlador")
public class RelatorioFuncionarioControlador extends HttpServlet {

    private FuncionarioDao funcionarioDAO = new FuncionarioDao();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Funcionario> funcionarios =
                funcionarioDAO.buscarTodosFuncionarios();

        RelatorioFuncionarioExcel relatorio =
                new RelatorioFuncionarioExcel(funcionarios);

        relatorio.gerarRelatorio(response);
    }
}
