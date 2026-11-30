
package com.mycompany.velvetstreet.relatorios;

import com.mycompany.velvetstreet.entidade.Funcionario;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RelatorioFuncionarioExcel {

    private List<Funcionario> funcionarios;

    public RelatorioFuncionarioExcel(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public void gerarRelatorio(HttpServletResponse response) throws IOException {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Funcionarios");

        // Cabeçalho
        Row headerRow = sheet.createRow(0);

        String[] colunas = {
            "Código", "Nome", "Cargo",
            "Salário", "CPF", "Nascimento"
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

        // Dados dos funcionários
        int linha = 1;

        for (Funcionario funcionario : funcionarios) {

            Row row = sheet.createRow(linha++);

            row.createCell(0).setCellValue(
                    funcionario.getCodigoFuncionario()
            );

            row.createCell(1).setCellValue(
                    funcionario.getNomeFuncionario()
            );

            row.createCell(2).setCellValue(
                    funcionario.getCargoFuncionario()
            );

            row.createCell(3).setCellValue(
                    funcionario.getSalarioFuncionario()
            );

            row.createCell(4).setCellValue(
                    funcionario.getCpfFuncionario()
            );

            row.createCell(5).setCellValue(
                    funcionario.getNascimentoFuncionarioFormatado()
            );
        }

        // Ajustar largura das colunas
        for (int i = 0; i < colunas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Configurar download do Excel
        response.setContentType(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );

        response.setHeader(
            "Content-Disposition",
            "attachment; filename=relatorio_funcionarios.xlsx"
        );

        try (ServletOutputStream outputStream = response.getOutputStream()) {
            workbook.write(outputStream);
            outputStream.flush();
        } finally {
            workbook.close();
        }
    }
}
