
package com.mycompany.velvetstreet.relatorios;

import com.mycompany.velvetstreet.entidade.Produto;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RelatorioProdutoExcel {

    public void gerarRelatorio(HttpServletResponse response,
            List<Produto> produtos) throws IOException {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Produtos");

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

        // Cabeçalho
        Row cabecalho = sheet.createRow(0);

        String[] colunas = {
            "Código",
            "Produto",
            "Categoria",
            "Marca",
            "Preço de Compra",
            "Preço de Venda",
            "Estoque"
        };

        for (int i = 0; i < colunas.length; i++) {
            Cell celula = cabecalho.createCell(i);
            celula.setCellValue(colunas[i]);
            celula.setCellStyle(estiloCabecalho);
        }

        // Dados dos produtos
        int linha = 1;

        for (Produto produto : produtos) {

            Row row = sheet.createRow(linha++);

            row.createCell(0).setCellValue(
                    produto.getCodigoProduto());

            row.createCell(1).setCellValue(
                    produto.getNomeProduto());

            row.createCell(2).setCellValue(
                    produto.getCategoria() != null
                    ? produto.getCategoria().getNomeCategoria()
                    : "");

            row.createCell(3).setCellValue(
                    produto.getMarca() != null
                    ? produto.getMarca().getNomeMarca()
                    : "");

            row.createCell(4).setCellValue(
                    produto.getPrecoCompra() != null
                    ? produto.getPrecoCompra() : 0);

            row.createCell(5).setCellValue(
                    produto.getPrecoVenda() != null
                    ? produto.getPrecoVenda() : 0);

            row.createCell(6).setCellValue(
                    produto.getQuantidadeEstoque());
        }

        // Ajustar largura das colunas
        for (int i = 0; i < colunas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Download do arquivo
        response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=relatorio_produtos.xlsx");

        workbook.write(response.getOutputStream());
        workbook.close();
    }
}
