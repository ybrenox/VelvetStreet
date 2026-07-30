/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.FormaPagamento;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 17701408673
 */
public class FormaPagamentoDao extends GenericoDAO{
    public void salvar (FormaPagamento objFormaPagamento){
        String sql = "INSERT INTO FormaPagamento(tipo) VALUES(?)";
        save(sql, objFormaPagamento.getTipo());
    }
    public void alterar(FormaPagamento objFormaPagamento){
        String sql= "UPDATE FormaPagamento SET tipo=? WHERE codigoFormaPagamento=?";
        save(sql, objFormaPagamento.getTipo(),objFormaPagamento.getCodigoFormaPagamento());
    }
    public void excluir(FormaPagamento objFormaPagamento){
        String sql= "DELETE FROM FormaPagamento WHERE codigoFormaPagamento=?";
        save(sql, objFormaPagamento.getCodigoFormaPagamento());
    }
    
    public List<FormaPagamento> buscarTodasFormaPagamentos(){
        String sql = "SELECT * FROM FormaPagamento";
           return  buscarTodos(sql, new FormaPagamentoRowMapper());
    }
    
    public FormaPagamento buscarFormaPagamentoPorId(int id){
        String sql = "SELECT * FROM FormaPagamento WHERE codigoFormaPagamento=?";
           return (FormaPagamento) buscarPorId(sql, new FormaPagamentoRowMapper(), id);
    }
    private static class FormaPagamentoRowMapper implements RowMapper<FormaPagamento>{

        @Override
        public FormaPagamento mapRow(ResultSet rs) throws SQLException {
           FormaPagamento objFormaPagamento = new FormaPagamento();
           objFormaPagamento.setCodigoFormaPagamento(rs.getInt("codigoFormaPagamento"));
           objFormaPagamento.setTipo(rs.getString("tipo"));
            System.out.println("Mapeando o objeto "+objFormaPagamento.toString());
            return objFormaPagamento;
        }
     
    }
}
