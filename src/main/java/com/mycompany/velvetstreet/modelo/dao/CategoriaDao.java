/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Categoria;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author breno
 */
public class CategoriaDao extends GenericoDAO {
    public void salvar (Categoria objCategoria){
        String sql = "INSERT INTO Categoria(nomeCategoria) VALUES(?)";
        save(sql, objCategoria.getNomeCategoria());
    }
    public void alterar(Categoria objCategoria){
        String sql= "UPDATE Categoria SET nomeCategoria=? WHERE codigoCategoria=?";
        save(sql, objCategoria.getNomeCategoria(),objCategoria.getCodigoCategoria());
    }
    public void excluir(Categoria objCategoria){
        String sql= "DELETE FROM Categoria WHERE codigoCategoria=?";
        save(sql, objCategoria.getCodigoCategoria());
    }
    
    public List<Categoria> buscarTodosCategorias(){
        String sql = "SELECT * FROM Categoria";
           return  buscarTodos(sql, new CategoriaRowMapper());
    }
    
    public Categoria buscarCategoriaPorId(int id){
        String sql = "SELECT * FROM Categoria WHERE codigoCategoria=?";
           return (Categoria) buscarPorId(sql, new CategoriaRowMapper(), id);//(possível erro)-> Ver o porque do (Categoria) aparecer 
    }
    private static class CategoriaRowMapper implements RowMapper<Categoria>{

        @Override
        public Categoria mapRow(ResultSet rs) throws SQLException {
           Categoria objCategoria = new Categoria();
           objCategoria.setCodigoCategoria(rs.getInt("codigoCategoria"));
           objCategoria.setNomeCategoria(rs.getString("nomeCategoria"));
           
            System.out.println("Mapeando o objeto "+objCategoria.toString());
           
            return objCategoria;
        }
        
    }
}

