
package com.mycompany.velvetstreet.relatorios;

import com.mycompany.velvetstreet.entidade.Fornecedor;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RelatorioFornecedorExcel {

    public void gerarRelatorio(HttpServletResponse response,
            List<Fornecedor> fornecedores) throws IOException {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Fornecedores");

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
            "Código", "Nome do Fornecedor", "Telefone"
        };

        for (int i = 0; i < colunas.length; i++) {
            Cell celula = cabecalho.createCell(i);
            celula.setCellValue(colunas[i]);
            celula.setCellStyle(estiloCabecalho);
        }

        // Preenchendo os dados
        int linha = 1;

        for (Fornecedor fornecedor : fornecedores) {

            Row row = sheet.createRow(linha++);

            row.createCell(0).setCellValue(
                    fornecedor.getCodigoFornecedor());

            row.createCell(1).setCellValue(
                    fornecedor.getNomeFornecedor());

            row.createCell(2).setCellValue(
                    fornecedor.getTelefoneFornecedor());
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
                "attachment; filename=relatorio_fornecedores.xlsx");

        workbook.write(response.getOutputStream());
        workbook.close();
    }
}
