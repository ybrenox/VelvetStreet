/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Cidade;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author breno
 */
public class CidadeDao extends GenericoDAO {

    public void salvar(Cidade objCidade) {
        String sql = "INSERT INTO cidade(nomeCidade, uf) VALUES (?, ?)";
        save(sql, objCidade.getNomeCidade(), objCidade.getUf());
    }

    public void alterar(Cidade objCidade) {
        String sql = "UPDATE cidade SET nomeCidade=?, uf=? WHERE codigoCidade=?";
        save(sql,
                objCidade.getNomeCidade(),
                objCidade.getUf(),
                objCidade.getCodigoCidade());
    }

    public void excluir(Cidade objCidade) {
        String sql = "DELETE FROM cidade WHERE codigoCidade=?";
        save(sql, objCidade.getCodigoCidade());
    }

    public List<Cidade> buscarTodasCidades() {
        String sql = "SELECT * FROM cidade";
        return buscarTodos(sql, new CidadeRowMapper());
    }

    public Cidade buscarCidadePorId(int id) {
        String sql = "SELECT * FROM cidade WHERE codigoCidade=?";
        return (Cidade) buscarPorId(sql, new CidadeRowMapper(), id);
    }

    private static class CidadeRowMapper implements RowMapper<Cidade> {

        @Override
        public Cidade mapRow(ResultSet rs) throws SQLException {

            Cidade objCidade = new Cidade();

            objCidade.setCodigoCidade(rs.getInt("codigoCidade"));
            objCidade.setNomeCidade(rs.getString("nomeCidade"));
            objCidade.setUf(rs.getString("uf"));

            return objCidade;
        }
    }
}

