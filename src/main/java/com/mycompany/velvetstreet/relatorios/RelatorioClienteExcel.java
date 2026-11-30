
package com.mycompany.velvetstreet.relatorios;

import com.mycompany.velvetstreet.entidade.Cliente;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RelatorioClienteExcel {

    private List<Cliente> clientes;

    public RelatorioClienteExcel(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    public void gerarRelatorio(HttpServletResponse response) throws IOException {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Clientes");

        // Cabeçalho
        Row headerRow = sheet.createRow(0);

        String[] colunas = {
            "Código", "Nome", "CPF",
            "E-mail", "Telefone", "Nascimento"
        };

        for (int i = 0; i < colunas.length; i++) {
            headerRow.createCell(i).setCellValue(colunas[i]);
        }

        // Estilo do cabeçalho
        CellStyle estiloCabecalho = workbook.createCellStyle();
        Font fonte = workbook.createFont();

        fonte.setBold(true);
        fonte.setColor(IndexedColors.WHITE.getIndex());

        estiloCabecalho.setFont(fonte);
        estiloCabecalho.setFillForegroundColor(
                IndexedColors.DARK_RED.getIndex()
        );
        estiloCabecalho.setFillPattern(
                FillPatternType.SOLID_FOREGROUND
        );

        for (int i = 0; i < colunas.length; i++) {
            headerRow.getCell(i).setCellStyle(estiloCabecalho);
        }

        // Dados dos clientes
        int linha = 1;

        for (Cliente cliente : clientes) {

            Row row = sheet.createRow(linha++);

            row.createCell(0).setCellValue(
                    cliente.getCodigoCliente()
            );

            row.createCell(1).setCellValue(
                    cliente.getNomeCliente()
            );

            row.createCell(2).setCellValue(
                    cliente.getCpfCliente()
            );

            row.createCell(3).setCellValue(
                    cliente.getEmailCliente()
            );

            row.createCell(4).setCellValue(
                    cliente.getTelefoneCliente()
            );

            row.createCell(5).setCellValue(
                    cliente.getNascimentoFormatado()
            );
        }

        // Ajustar largura das colunas
        for (int i = 0; i < colunas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Configurar download
        response.setContentType(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );

        response.setHeader(
            "Content-Disposition",
            "attachment; filename=relatorio_clientes.xlsx"
        );

        try (ServletOutputStream outputStream = response.getOutputStream()) {
            workbook.write(outputStream);
            outputStream.flush();
        } finally {
            workbook.close();
        }
    }
}
