
package com.mycompany.velvetstreet.relatorios;

import com.mycompany.velvetstreet.entidade.Compra;
import com.mycompany.velvetstreet.entidade.ItensCompra;
import com.mycompany.velvetstreet.modelo.dao.CompraDao;
import com.mycompany.velvetstreet.modelo.dao.ItensCompraDao;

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

@WebServlet("/RelatorioComprasPeriodoControlador")
public class RelatorioComprasPeriodoControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            CompraDao compraDao = new CompraDao();
            ItensCompraDao itensCompraDao = new ItensCompraDao();

            List<Compra> compras = compraDao.buscarTodosCompras();
            List<DadosRelatorio> dados = new ArrayList<>();

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            String inicio = request.getParameter("dataInicio");
            String fim = request.getParameter("dataFim");

            LocalDate dataInicio = (inicio != null && !inicio.isBlank())
                    ? LocalDate.parse(inicio) : null;

            LocalDate dataFim = (fim != null && !fim.isBlank())
                    ? LocalDate.parse(fim) : null;

            for (Compra compra : compras) {

                LocalDate dataCompra = compra.getDataCompra();

                if (dataInicio != null && dataCompra.isBefore(dataInicio)) {
                    continue;
                }

                if (dataFim != null && dataCompra.isAfter(dataFim)) {
                    continue;
                }

                double total = 0;

                List<ItensCompra> itens =
                        itensCompraDao.buscarItensPorCompraId(compra.getCodigoCompra());

                for (ItensCompra item : itens) {
                    total += item.getValorTotal();
                }

                DadosRelatorio dado = new DadosRelatorio();

                dado.setCodigo(compra.getCodigoCompra());
                dado.setData(dataCompra.format(formato));
                dado.setFornecedor(compra.getFornecedor().getNomeFornecedor());
                dado.setFuncionario(compra.getFuncionario().getNomeFuncionario());
                dado.setPagamento(compra.getFormaPagamento().getTipo());
                dado.setTotal(total);

                dados.add(dado);
            }

            InputStream arquivo = getClass().getClassLoader()
                    .getResourceAsStream("relatorios/RelatorioComprasPeriodo.jrxml");

            if (arquivo == null) {
                throw new Exception("Arquivo RelatorioComprasPeriodo.jrxml não encontrado.");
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
                    "inline; filename=RelatorioComprasPeriodo.pdf");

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
                        "Erro ao gerar relatório de compras por período."
                );
            }
        }
    }
}