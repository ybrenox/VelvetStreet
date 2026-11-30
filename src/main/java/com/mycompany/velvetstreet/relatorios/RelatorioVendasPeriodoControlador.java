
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
import java.time.LocalDate;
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

@WebServlet("/RelatorioVendasPeriodoControlador")
public class RelatorioVendasPeriodoControlador extends HttpServlet {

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

            String inicio = request.getParameter("dataInicio");
            String fim = request.getParameter("dataFim");

            LocalDate dataInicio = (inicio != null && !inicio.isBlank())
                    ? LocalDate.parse(inicio) : null;

            LocalDate dataFim = (fim != null && !fim.isBlank())
                    ? LocalDate.parse(fim) : null;

            for (Venda venda : vendas) {

                LocalDate dataVenda = venda.getDataVenda();

                if (dataInicio != null && dataVenda.isBefore(dataInicio)) {
                    continue;
                }

                if (dataFim != null && dataVenda.isAfter(dataFim)) {
                    continue;
                }

                double total = 0;

                List<ItensVenda> itens =
                        itensVendaDao.buscarItensPorVendaId(venda.getCodigoVenda());

                for (ItensVenda item : itens) {
                    total += item.getValorTotal();
                }

                DadosRelatorio dado = new DadosRelatorio();

                dado.setCodigo(venda.getCodigoVenda());
                dado.setData(dataVenda.format(formato));
                dado.setCliente(venda.getCliente().getNomeCliente());
                dado.setFuncionario(venda.getFuncionario().getNomeFuncionario());
                dado.setPagamento(venda.getFormaPagamento().getTipo());
                dado.setTotal(total);

                dados.add(dado);
            }

            InputStream arquivo = getClass().getClassLoader()
                    .getResourceAsStream("relatorios/RelatorioVendasPeriodo.jrxml");

            if (arquivo == null) {
                throw new Exception("Arquivo RelatorioVendasPeriodo.jrxml não encontrado.");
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
                    "inline; filename=RelatorioVendasPeriodo.pdf");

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
                        "Erro ao gerar relatório de vendas."
                );
            }
        }
    }
}
