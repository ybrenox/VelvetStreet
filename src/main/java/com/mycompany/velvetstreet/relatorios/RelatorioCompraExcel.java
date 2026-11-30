
package com.mycompany.velvetstreet.relatorios;

import com.mycompany.velvetstreet.entidade.Compra;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RelatorioCompraExcel {

    public void gerarRelatorio(HttpServletResponse response,
            List<Compra> compras) throws IOException {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Compras");

        // Estilo do cabeçalho
        CellStyle estiloCabecalho = workbook.createCellStyle();

        estiloCabecalho.setFillForegroundColor(
                IndexedColors.DARK_RED.getIndex());
        estiloCabecalho.setFillPattern(
                FillPatternType.SOLID_FOREGROUND);

        Font fonteCabecalho = workbook.createFont();
        fonteCabecalho.setBold(true);
        fonteCabecalho.setColor(IndexedColors.WHITE.getIndex());

        estiloCabecalho.setFont(fonteCabecalho);

        // Criando o cabeçalho
        Row cabecalho = sheet.createRow(0);

        String[] colunas = {
            "Código da Compra",
            "Data da Compra",
            "Fornecedor",
            "Funcionário",
            "Forma de Pagamento"
        };

        for (int i = 0; i < colunas.length; i++) {
            Cell celula = cabecalho.createCell(i);
            celula.setCellValue(colunas[i]);
            celula.setCellStyle(estiloCabecalho);
        }

        // Preenchendo os dados
        int linha = 1;

        for (Compra compra : compras) {

            Row row = sheet.createRow(linha++);

            row.createCell(0).setCellValue(
                    compra.getCodigoCompra());

            row.createCell(1).setCellValue(
                    compra.getDataCompraFormatada());

            row.createCell(2).setCellValue(
                    compra.getFornecedor() != null
                    ? compra.getFornecedor().getNomeFornecedor()
                    : "");

            row.createCell(3).setCellValue(
                    compra.getFuncionario() != null
                    ? compra.getFuncionario().getNomeFuncionario()
                    : "");

            row.createCell(4).setCellValue(
                    compra.getFormaPagamento() != null
                    ? compra.getFormaPagamento().getTipo()
                    : "");
        }

        // Ajustando a largura das colunas
        for (int i = 0; i < colunas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Configurando o download
        response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=relatorio_compras_fornecedor.xlsx");

        workbook.write(response.getOutputStream());
        workbook.close();
    }
}
