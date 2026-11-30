
package com.mycompany.velvetstreet.relatorios;

import com.mycompany.velvetstreet.entidade.Venda;
import com.mycompany.velvetstreet.entidade.ItensVenda;
import com.mycompany.velvetstreet.modelo.dao.VendaDao;
import com.mycompany.velvetstreet.modelo.dao.ItensVendaDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@WebServlet("/RelatorioHistoricoClienteControlador")
public class RelatorioHistoricoClienteControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            VendaDao vendaDao = new VendaDao();
            ItensVendaDao itensVendaDao = new ItensVendaDao();

            List<Venda> vendas = vendaDao.buscarTodosVendas();
            List<DadosRelatorio> dados = new ArrayList<>();

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            String codigoCliente = request.getParameter("codigoCliente");

            for (Venda venda : vendas) {

                if (codigoCliente != null && !codigoCliente.isBlank()
                        && venda.getCliente().getCodigoCliente()
                        != Integer.parseInt(codigoCliente)) {
                    continue;
                }

                double total = 0;

                List<ItensVenda> itens =
                        itensVendaDao.buscarItensPorVendaId(venda.getCodigoVenda());

                for (ItensVenda item : itens) {
                    total += item.getValorTotal();
                }

                DadosRelatorio dado = new DadosRelatorio();

                dado.setCliente(venda.getCliente().getNomeCliente());
                dado.setCodigo(venda.getCodigoVenda());
                dado.setData(venda.getDataVenda().format(formato));
                dado.setFuncionario(venda.getFuncionario().getNomeFuncionario());
                dado.setPagamento(venda.getFormaPagamento().getTipo());
                dado.setTotal(total);

                dados.add(dado);
            }

            InputStream arquivo = getClass().getClassLoader()
                    .getResourceAsStream("relatorios/RelatorioHistoricoCliente.jrxml");

            if (arquivo == null) {
                throw new Exception("Arquivo RelatorioHistoricoCliente.jrxml não encontrado.");
            }

            var relatorio = JasperCompileManager.compileReport(arquivo);

            Map<String, Object> parametros = new HashMap<>();

            JasperPrint resultado = JasperFillManager.fillReport(
                    relatorio,
                    parametros,
                    new JRBeanCollectionDataSource(dados)
            );

            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition",
                    "inline; filename=RelatorioHistoricoCliente.pdf");

            JasperExportManager.exportReportToPdfStream(
                    resultado,
                    response.getOutputStream()
            );

            arquivo.close();

        } catch (Exception e) {
            e.printStackTrace();

            if (!response.isCommitted()) {
                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Erro ao gerar histórico de vendas por cliente."
                );
            }
        }
    }
}
