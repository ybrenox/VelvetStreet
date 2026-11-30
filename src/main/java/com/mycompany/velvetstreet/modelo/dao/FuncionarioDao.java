/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author breno
 */
public class FuncionarioDao extends GenericoDAO {
    public void salvar (Funcionario objFuncionario){
        String sql = "INSERT INTO funcionario(nomeFuncionario,cargoFuncionario,salarioFuncionario, cpfFuncionario, nascimentoFuncionario) VALUES(?,?,?,?,?)";
        save(sql, objFuncionario.getNomeFuncionario(), objFuncionario.getCargoFuncionario(),objFuncionario.getSalarioFuncionario(),objFuncionario.getCpfFuncionario(),objFuncionario.getNascimentoFuncionario());
    }
    public void alterar(Funcionario objFuncionario){
        String sql= "UPDATE funcionario SET nomeFuncionario=?, cargoFuncionario=?, salarioFuncionario=?, cpfFuncionario=?, nascimentoFuncionario=? WHERE codigoFuncionario=?";
        save(sql, objFuncionario.getNomeFuncionario(), objFuncionario.getCargoFuncionario(),objFuncionario.getSalarioFuncionario(),objFuncionario.getCpfFuncionario(),objFuncionario.getNascimentoFuncionario(),objFuncionario.getCodigoFuncionario());
    }
    public void excluir(Funcionario objFuncionario){
        String sql= "DELETE FROM funcionario WHERE codigoFuncionario=?";
        save(sql, objFuncionario.getCodigoFuncionario());
    }
    
    public List<Funcionario> buscarTodosFuncionarios(){
        String sql = "SELECT * FROM funcionario";
           return  buscarTodos(sql, new FuncionarioRowMapper());
    }
    
    public Funcionario buscarFuncionarioPorId(int id){
        String sql = "SELECT * FROM funcionario WHERE codigoFuncionario=?";
           return (Funcionario) buscarPorId(sql, new FuncionarioRowMapper(), id);//(possível erro)-> Ver o porque do (Funcionario) aparecer 
    }
    private static class FuncionarioRowMapper implements RowMapper<Funcionario>{

        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
           Funcionario objFuncionario = new Funcionario();
           objFuncionario.setCodigoFuncionario(rs.getInt("codigoFuncionario"));
           objFuncionario.setNomeFuncionario(rs.getString("nomeFuncionario"));
           objFuncionario.setCargoFuncionario(rs.getString("cargoFuncionario"));
           objFuncionario.setSalarioFuncionario(rs.getDouble("salarioFuncionario"));
           objFuncionario.setCpfFuncionario(rs.getString("cpfFuncionario"));
           objFuncionario.setNascimentoFuncionario(rs.getDate("nascimentoFuncionario").toLocalDate());
           
            System.out.println("Mapeando o objeto "+objFuncionario.toString());
           
            return objFuncionario;
        }
        
    }
}
