/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Entidade que representa o Cabeçalho da Venda
 * @author breno
 */
public class Venda {

    private Integer codigoVenda;
    private LocalDate dataVenda;

    // Associações (Chaves Estrangeiras)
    private Funcionario funcionario = new Funcionario();
    private FormaPagamento formaPagamento = new FormaPagamento();
    private Cliente cliente = new Cliente();
    private Endereco enderecoCliente = new Endereco();

    public Venda() {
    }

    public Integer getCodigoVenda() {
        return codigoVenda;
    }

    public void setCodigoVenda(Integer codigoVenda) {
        this.codigoVenda = codigoVenda;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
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

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Endereco getEnderecoCliente() {
        return enderecoCliente;
    }

    public void setEnderecoCliente(Endereco enderecoCliente) {
        this.enderecoCliente = enderecoCliente;
    }

    // Método auxiliar para exibir a data no JSP no formato dd/MM/yyyy
    public String getDataVendaFormatada() {
        if (dataVenda == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataVenda.format(formatter);
    }
}