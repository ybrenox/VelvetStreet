/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;


import com.mycompany.velvetstreet.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 13062047631
 */
public class ClienteDao extends GenericoDAO<Cliente>{
    public void salvar (Cliente objCliente){
        String sql = "INSERT INTO cliente(nomeCliente, cpfCliente, emailCliente, telefoneCliente, nascimentoCliente, codigoEndereco) VALUES(?,?,?,?,?,?)";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpfCliente(), objCliente.getEmailCliente(), objCliente.getTelefoneCliente(),objCliente.getNascimentoCliente(), objCliente.getEndereco().getCodigoEndereco());
    }
    public void alterar(Cliente objCliente){
        String sql= "UPDATE cliente SET nomeCliente=?, cpfCliente=?, emailCliente=?, telefoneCliente=?, nascimentoCliente=?, codigoEndereco=? WHERE codigoCliente=?";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpfCliente(), objCliente.getEmailCliente(), objCliente.getTelefoneCliente(), objCliente.getNascimentoCliente(), objCliente.getEndereco().getCodigoEndereco(), objCliente.getCodigoCliente());
    }
    public void excluir(Cliente objCliente){
        String sql= "DELETE FROM cliente WHERE codigoCliente=?";
        save(sql, objCliente.getCodigoCliente());
    }
    
    public List<Cliente> buscarTodosClientes(){
        String sql = "SELECT * FROM cliente";
           return  buscarTodos(sql, new ClienteRowMapper());
    }
    
    public Cliente buscarClientePorId(int id){
        String sql = "SELECT * FROM cliente WHERE codigoCliente=?";
           return buscarPorId(sql, new ClienteRowMapper(), id);
    }
    private static class ClienteRowMapper implements RowMapper<Cliente>{
        EnderecoDao enderecoDao = new EnderecoDao();
        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
           Cliente objCliente = new Cliente();
           objCliente.setCodigoCliente(rs.getInt("codigoCliente"));
           objCliente.setNomeCliente(rs.getString("nomeCliente"));
           objCliente.setCpfCliente(rs.getString("cpfCliente"));
           objCliente.setEmailCliente(rs.getString("emailCliente"));
           objCliente.setTelefoneCliente(rs.getString("telefoneCliente"));
           objCliente.setNascimentoCliente(rs.getDate("nascimentoCliente").toLocalDate());
           
           objCliente.setEndereco(enderecoDao.buscarEnderecoPorId(rs.getInt("codigoEndereco")));
           
           System.out.println("Mapeando o objeto "+objCliente.toString());
           return objCliente;
        }
        
    }
}
