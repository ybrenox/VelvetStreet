/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.ItensCompra;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * DAO responsável pelo CRUD dos Itens da Compra
 * @author 17701408673
 */
public class ItensCompraDao extends GenericoDAO<ItensCompra> {
    
    public void salvar(ItensCompra objItensCompra) {
        String sql = "INSERT INTO itenscompra(quantidade, valorItem, codigoCompra, codigoProduto) VALUES(?,?,?,?)";
        save(sql, 
             objItensCompra.getQuantidade(), 
             objItensCompra.getValorItem(),
             objItensCompra.getCompra().getCodigoCompra(), 
             objItensCompra.getProduto().getCodigoProduto());
    }
    
    public void alterar(ItensCompra objItensCompra) {
        String sql = "UPDATE itenscompra SET quantidade=?, valorItem=?, codigoCompra=?, codigoProduto=? WHERE codigoItensCompra=?";
        save(sql, 
             objItensCompra.getQuantidade(), 
             objItensCompra.getValorItem(),
             objItensCompra.getCompra().getCodigoCompra(), 
             objItensCompra.getProduto().getCodigoProduto(), 
             objItensCompra.getCodigoItensCompra());
    }
    
    public void excluir(ItensCompra objItensCompra) {
        String sql = "DELETE FROM itenscompra WHERE codigoItensCompra=?";
        save(sql, objItensCompra.getCodigoItensCompra());
    }
    
    public List<ItensCompra> buscarTodosItensCompras() {
        String sql = "SELECT * FROM itenscompra";
        return buscarTodos(sql, new ItensCompraRowMapper());
    }
    
    public ItensCompra buscarItensCompraPorId(int id) {
        String sql = "SELECT * FROM itenscompra WHERE codigoItensCompra=?";
        return buscarPorId(sql, new ItensCompraRowMapper(), id);
    }

    /**
     * Busca todos os itens associados a uma compra específica para a tela de PDV
     */
    public List<ItensCompra> buscarItensPorCompraId(int codigoCompra) {
        String sql = "SELECT * FROM itenscompra WHERE codigoCompra = ?";
        return buscarTodos(sql, new ItensCompraRowMapper(), codigoCompra);
    }
    
    // Mapeador de linhas do ResultSet para o Objeto ItensCompra
    private static class ItensCompraRowMapper implements RowMapper<ItensCompra> {
        
        private final CompraDao compraDao = new CompraDao();
        private final ProdutoDao produtoDao = new ProdutoDao();
        
        @Override
        public ItensCompra mapRow(ResultSet rs) throws SQLException {
            ItensCompra objItensCompra = new ItensCompra();
            objItensCompra.setCodigoItensCompra(rs.getInt("codigoItensCompra"));
            objItensCompra.setQuantidade(rs.getInt("quantidade"));
            objItensCompra.setValorItem(rs.getDouble("valorItem"));
            
            // Busca e preenche os objetos inteiros das chaves estrangeiras
            if (rs.getObject("codigoCompra") != null) {
                objItensCompra.setCompra(compraDao.buscarCompraPorId(rs.getInt("codigoCompra")));
            }
            if (rs.getObject("codigoProduto") != null) {
                objItensCompra.setProduto(produtoDao.buscarProdutoPorId(rs.getInt("codigoProduto")));
            }
            
            return objItensCompra;
        }
    }
}