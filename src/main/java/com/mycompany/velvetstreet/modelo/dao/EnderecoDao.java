/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Endereco;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 13062047631
 */
public class EnderecoDao extends GenericoDAO<Endereco>{
    public void salvar (Endereco objEndereco){
        String sql = "INSERT INTO endereco(rua, numero, bairro, codigoCidade) VALUES(?,?,?,?)";
        save(sql, objEndereco.getRua(), objEndereco.getNumero(), objEndereco.getBairro(), objEndereco.getCidade().getCodigoCidade());
    }
    public void alterar(Endereco objEndereco){
        String sql= "UPDATE endereco SET rua=?, numero=?, bairro=?, codigoCidade=? WHERE codigoEndereco=?";
        save(sql, objEndereco.getRua(), objEndereco.getNumero(), objEndereco.getBairro(), objEndereco.getCidade().getCodigoCidade(), objEndereco.getCodigoEndereco());
    }
    public void excluir(Endereco objEndereco){
        String sql= "DELETE FROM endereco WHERE codigoEndereco=?";
        save(sql, objEndereco.getCodigoEndereco());
    }
    
    public List<Endereco> buscarTodosEnderecos(){
        String sql = "SELECT * FROM endereco";
           return  buscarTodos(sql, new EnderecoRowMapper());
    }
    
    public Endereco buscarEnderecoPorId(int id){
        String sql = "SELECT * FROM endereco WHERE codigoEndereco=?";
           return buscarPorId(sql, new EnderecoRowMapper(), id);
    }
    private static class EnderecoRowMapper implements RowMapper<Endereco>{
        CidadeDao cidadeDao = new CidadeDao();
        @Override
        public Endereco mapRow(ResultSet rs) throws SQLException {
           Endereco objEndereco = new Endereco();
           objEndereco.setCodigoEndereco(rs.getInt("codigoEndereco"));
           objEndereco.setRua(rs.getString("rua"));
           objEndereco.setNumero(rs.getString("numero"));
           objEndereco.setBairro(rs.getString("bairro"));
           
           objEndereco.setCidade(cidadeDao.buscarCidadePorId(rs.getInt("codigoCidade")));
           
           System.out.println("Mapeando o objeto "+objEndereco.toString());
           return objEndereco;
        }
        
    }
}
