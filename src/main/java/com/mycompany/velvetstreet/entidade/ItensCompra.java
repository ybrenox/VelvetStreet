/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.entidade;

/**
 * Entidade que representa os Itens adicionados em uma Compra (Mestre-Detalhe)
 * @author 17701408673
 */
public class ItensCompra {
    
    private Integer codigoItensCompra;
    private double valorItem;
    private int quantidade;
    
    // Associações (Chaves Estrangeiras)
    private Compra compra = new Compra();
    private Produto produto = new Produto();

    public ItensCompra() {
    }

    public ItensCompra(Integer codigoItensCompra, double valorItem, int quantidade) {
        this.codigoItensCompra = codigoItensCompra;
        this.valorItem = valorItem;
        this.quantidade = quantidade;
    }

    /**
     * Retorna o valor total calculado deste item (quantidade * valor unitário)
     */
    public double getValorTotal() {
        return this.quantidade * this.valorItem;
    }

    public Integer getCodigoItensCompra() {
        return codigoItensCompra;
    }

    public void setCodigoItensCompra(Integer codigoItensCompra) {
        this.codigoItensCompra = codigoItensCompra;
    }

    public double getValorItem() {
        return valorItem;
    }

    public void setValorItem(double valorItem) {
        this.valorItem = valorItem;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
}