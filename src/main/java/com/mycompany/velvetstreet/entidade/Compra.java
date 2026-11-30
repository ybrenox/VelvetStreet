/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Entidade que representa o Cabeçalho da Compra (Reposição de Estoque)
 * @author breno
 */
public class Compra {
    
    private Integer codigoCompra;
    private LocalDate dataCompra;
    
    // Associações (Chaves Estrangeiras)
    private Funcionario funcionario = new Funcionario();
    private FormaPagamento formaPagamento = new FormaPagamento();
    private Fornecedor fornecedor = new Fornecedor();

    public Compra() {
    }

    public Integer getCodigoCompra() {
        return codigoCompra;
    }

    public void setCodigoCompra(Integer codigoCompra) {
        this.codigoCompra = codigoCompra;
    }

    public LocalDate getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(LocalDate dataCompra) {
        this.dataCompra = dataCompra;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }
    
    // Método auxiliar para exibir a data no JSP no formato dd/MM/yyyy
    public String getDataCompraFormatada() {
        if (dataCompra == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataCompra.format(formatter);
    }
}