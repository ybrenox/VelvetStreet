/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.ItensVenda;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * DAO responsável pelo CRUD dos Itens da Venda
 * @author 17701408673
 */
public class ItensVendaDao extends GenericoDAO<ItensVenda> {

    public void salvar(ItensVenda objItensVenda) {
        String sql = "INSERT INTO itensvenda(quantidade, valorVenda, codigoVenda, codigoProduto) VALUES(?,?,?,?)";
        save(sql,
             objItensVenda.getQuantidade(),
             objItensVenda.getValorVenda(),
             objItensVenda.getVenda().getCodigoVenda(),
             objItensVenda.getProduto().getCodigoProduto());
    }

    public void alterar(ItensVenda objItensVenda) {
        String sql = "UPDATE itensvenda SET quantidade=?, valorVenda=?, codigoVenda=?, codigoProduto=? WHERE codigoItensVenda=?";
        save(sql,
             objItensVenda.getQuantidade(),
             objItensVenda.getValorVenda(),
             objItensVenda.getVenda().getCodigoVenda(),
             objItensVenda.getProduto().getCodigoProduto(),
             objItensVenda.getCodigoItensVenda());
    }

    public void excluir(ItensVenda objItensVenda) {
        String sql = "DELETE FROM itensvenda WHERE codigoItensVenda=?";
        save(sql, objItensVenda.getCodigoItensVenda());
    }

    public List<ItensVenda> buscarTodosItensVendas() {
        String sql = "SELECT * FROM itensvenda";
        return buscarTodos(sql, new ItensVendaRowMapper());
    }

    public ItensVenda buscarItensVendaPorId(int id) {
        String sql = "SELECT * FROM itensvenda WHERE codigoItensVenda=?";
        return buscarPorId(sql, new ItensVendaRowMapper(), id);
    }

    /**
     * Busca todos os itens associados a uma venda específica para a tela de PDV
     */
    public List<ItensVenda> buscarItensPorVendaId(int codigoVenda) {
        String sql = "SELECT * FROM itensvenda WHERE codigoVenda = ?";
        return buscarTodos(sql, new ItensVendaRowMapper(), codigoVenda);
    }

    // Mapeador de linhas do ResultSet para o Objeto ItensVenda
    private static class ItensVendaRowMapper implements RowMapper<ItensVenda> {

        private final VendaDao vendaDao = new VendaDao();
        private final ProdutoDao produtoDao = new ProdutoDao();

        @Override
        public ItensVenda mapRow(ResultSet rs) throws SQLException {
            ItensVenda objItensVenda = new ItensVenda();
            objItensVenda.setCodigoItensVenda(rs.getInt("codigoItensVenda"));
            objItensVenda.setQuantidade(rs.getInt("quantidade"));
            objItensVenda.setValorVenda(rs.getDouble("valorVenda"));

            // Busca e preenche os objetos inteiros das chaves estrangeiras
            if (rs.getObject("codigoVenda") != null) {
                objItensVenda.setVenda(vendaDao.buscarVendaPorId(rs.getInt("codigoVenda")));
            }
            if (rs.getObject("codigoProduto") != null) {
                objItensVenda.setProduto(produtoDao.buscarProdutoPorId(rs.getInt("codigoProduto")));
            }

            return objItensVenda;
        }
    }
}