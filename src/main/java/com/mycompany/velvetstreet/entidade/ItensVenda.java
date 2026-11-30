/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.entidade;

/**
 * Entidade que representa os Itens adicionados em uma Venda (Mestre-Detalhe)
 * @author 17701408673
 */
public class ItensVenda {

    private Integer codigoItensVenda;
    private double valorVenda;
    private int quantidade;

    // Associações (Chaves Estrangeiras)
    private Venda venda = new Venda();
    private Produto produto = new Produto();

    public ItensVenda() {
    }

    public ItensVenda(Integer codigoItensVenda, double valorVenda, int quantidade) {
        this.codigoItensVenda = codigoItensVenda;
        this.valorVenda = valorVenda;
        this.quantidade = quantidade;
    }

    /**
     * Retorna o valor total calculado deste item (quantidade * valor unitário)
     */
    public double getValorTotal() {
        return this.quantidade * this.valorVenda;
    }

    public Integer getCodigoItensVenda() {
        return codigoItensVenda;
    }

    public void setCodigoItensVenda(Integer codigoItensVenda) {
        this.codigoItensVenda = codigoItensVenda;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}