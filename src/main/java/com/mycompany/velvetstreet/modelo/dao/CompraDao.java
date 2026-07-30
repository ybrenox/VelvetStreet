/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Compra;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 13062047631
 */
public class CompraDao extends GenericoDAO<Compra>{
    public void salvar (Compra objCompra){
        String sql = "INSERT INTO Compra(dataCompra, codigoFuncionario, codigoFormaPagamento, codigoFornecedor) VALUES(?,?,?,?)";
        save(sql, objCompra.getDataCompra(), objCompra.getFuncionario().getCodigoFuncionario(), objCompra.getFormaPagamento().getCodigoFormaPagamento(), objCompra.getFornecedor().getCodigoFornecedor());
    }
    public void alterar(Compra objCompra){
        String sql= "UPDATE Compra SET dataCompra=? , codigoFuncionario=?, codigoFormaPagamento=?, codigoFornecedor=? WHERE codigoCompra=?";
        save(sql, objCompra.getDataCompra(), objCompra.getFuncionario().getCodigoFuncionario(), objCompra.getFormaPagamento().getCodigoFormaPagamento(), objCompra.getFornecedor().getCodigoFornecedor(), objCompra.getCodigoCompra());
    }
    public void excluir(Compra objCompra){
        String sql= "DELETE FROM Compra WHERE codigoCompra=?";
        save(sql, objCompra.getCodigoCompra());
    }
    
    public List<Compra> buscarTodosCompras(){
        String sql = "SELECT * FROM Compra";
           return  buscarTodos(sql, new CompraRowMapper());
    }
    
    public Compra buscarCompraPorId(int id){
        String sql = "SELECT * FROM Compra WHERE codigoCompra=?";
           return buscarPorId(sql, new CompraRowMapper(), id);
    }
    private static class CompraRowMapper implements RowMapper<Compra>{
        FuncionarioDao funcionarioDao = new FuncionarioDao();
        FormaPagamentoDao formaPagamentoDao = new FormaPagamentoDao();
        FornecedorDao fornecedorDao = new FornecedorDao();
        @Override
        public Compra mapRow(ResultSet rs) throws SQLException {
           Compra objCompra = new Compra();
           objCompra.setCodigoCompra(rs.getInt("codigoCompra"));
           objCompra.setDataCompra(rs.getDate("dataCompra").toLocalDate());
           
           objCompra.setFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("codigoFuncionario")));
           
           objCompra.setFormaPagamento(formaPagamentoDao.buscarFormaPagamentoPorId(rs.getInt("codigoFormaPagamento")));
           
           objCompra.setFornecedor(fornecedorDao.buscarFornecedorPorId(rs.getInt("codigoFornecedor")));
           
           System.out.println("Mapeando o objeto "+objCompra.toString());
           return objCompra;
        }
        
    }
}
