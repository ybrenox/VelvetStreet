/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Cupom;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 17701408673
 */
public class CupomDao extends GenericoDAO{
    public void salvar (Cupom objCupom){
        String sql = "INSERT INTO cupom(nomeCupom, valormaximo, valorMinimo, valorDesconto, dataValidade) VALUES(?,?,?,?,?)";
        save(sql, objCupom.getNomeCupom(), objCupom.getValorMaximo(),objCupom.getValorMinimo(),objCupom.getValorDesconto(),objCupom.getDataValidade());
    }
    public void alterar(Cupom objCupom){
        String sql= "UPDATE cupom SET nomeCupom=?, valorMaximo=?, ValorMinimo=?, valorDesconto=?, dataValidade=? WHERE codigoCupom=?";
        save(sql, objCupom.getNomeCupom(), objCupom.getValorMaximo(),objCupom.getValorMinimo(),objCupom.getValorDesconto(),objCupom.getDataValidade(),objCupom.getCodigoCupom());
    }
    public void excluir(Cupom objCupom){
        String sql= "DELETE FROM cupom WHERE codigoCupom=?";
        save(sql, objCupom.getCodigoCupom());
    }
    
    public List<Cupom> buscarTodosCupoms(){
        String sql = "SELECT * FROM cupom";
           return  buscarTodos(sql, new CupomRowMapper());
    }
    
    public Cupom buscarCupomPorId(int id){
        String sql = "SELECT * FROM cupom WHERE codigoCupom=?";
           return (Cupom) buscarPorId(sql, new CupomRowMapper(), id);//(possível erro)-> Ver o porque do (Cupom) aparecer 
    }
    private static class CupomRowMapper implements RowMapper<Cupom>{

        @Override
        public Cupom mapRow(ResultSet rs) throws SQLException {
           Cupom objCupom = new Cupom();
           objCupom.setCodigoCupom(rs.getInt("codigoCupom"));
           objCupom.setNomeCupom(rs.getString("nomeCupom"));
           objCupom.setValorMaximo(rs.getDouble("valorMaximo"));
           objCupom.setValorMinimo(rs.getDouble("valorMinimo"));
           objCupom.setValorDesconto(rs.getDouble("valorDesconto"));
           objCupom.setDataValidade(rs.getDate("dataValidade").toLocalDate());
           
            System.out.println("Mapeando o objeto "+objCupom.toString());
           
            return objCupom;
        }
        
    }
}

