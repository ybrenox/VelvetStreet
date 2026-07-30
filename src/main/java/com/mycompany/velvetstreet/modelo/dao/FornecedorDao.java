/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Fornecedor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author breno
 */
public class FornecedorDao extends GenericoDAO {
    public void salvar (Fornecedor objFornecedor){
        String sql = "INSERT INTO fornecedor(nomeFornecedor,telefoneFornecedor) VALUES(?,?)";
        save(sql, objFornecedor.getNomeFornecedor(), objFornecedor.getTelefoneFornecedor());
    }
    public void alterar(Fornecedor objFornecedor){
        String sql= "UPDATE fornecedor SET nomeFornecedor=?, telefoneFornecedor=? WHERE codigoFornecedor=?";
        save(sql, objFornecedor.getNomeFornecedor(), objFornecedor.getTelefoneFornecedor(), objFornecedor.getCodigoFornecedor());
    }
    public void excluir(Fornecedor objFornecedor){
        String sql= "DELETE FROM fornecedor WHERE codigoFornecedor=?";
        save(sql, objFornecedor.getCodigoFornecedor());
    }
    
    public List<Fornecedor> buscarTodosFornecedors(){
        String sql = "SELECT * FROM fornecedor";
           return  buscarTodos(sql, new FornecedorRowMapper());
    }
    
    public Fornecedor buscarFornecedorPorId(int id){
        String sql = "SELECT * FROM fornecedor WHERE codigoFornecedor=?";
           return (Fornecedor) buscarPorId(sql, new FornecedorRowMapper(), id);//(possível erro)-> Ver o porque do (Fornecedor) aparecer 
    }
    private static class FornecedorRowMapper implements RowMapper<Fornecedor>{

        @Override
        public Fornecedor mapRow(ResultSet rs) throws SQLException {
           Fornecedor objFornecedor = new Fornecedor();
           objFornecedor.setCodigoFornecedor(rs.getInt("codigoFornecedor"));
           objFornecedor.setNomeFornecedor(rs.getString("nomeFornecedor"));
           objFornecedor.setTelefoneFornecedor(rs.getString("telefoneFornecedor"));
           
            System.out.println("Mapeando o objeto "+objFornecedor.toString());
           
            return objFornecedor;
        }
        
    }
}

