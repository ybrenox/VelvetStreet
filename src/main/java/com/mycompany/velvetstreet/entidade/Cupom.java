/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author 17701408673
 */
public class Cupom {
    private Integer codigoCupom;
    private String nomeCupom;
    private double valorMaximo, valorMinimo, valorDesconto;
    private LocalDate dataValidade;

    public Integer getCodigoCupom() {
        return codigoCupom;
    }

    public void setCodigoCupom(Integer codigoCupom) {
        this.codigoCupom = codigoCupom;
    }

    public String getNomeCupom() {
        return nomeCupom;
    }

    public void setNomeCupom(String nomeCupom) {
        this.nomeCupom = nomeCupom;
    }

    public double getValorMaximo() {
        return valorMaximo;
    }

    public void setValorMaximo(double valorMaximo) {
        this.valorMaximo = valorMaximo;
    }

    public double getValorMinimo() {
        return valorMinimo;
    }

    public void setValorMinimo(double valorMinimo) {
        this.valorMinimo = valorMinimo;
    }

    public double getValorDesconto() {
        return valorDesconto;
    }

    public void setValorDesconto(double valorDesconto) {
        this.valorDesconto = valorDesconto;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }
    
    public String getNascimentoFormatado() {
        if (dataValidade == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataValidade.format(formatter);
    }
    
    public String getDataValidadeFormatada() {
        if (dataValidade == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataValidade.format(formatter);
    }
}

