/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author breno
 */
public class ProdutoDao extends GenericoDAO<Produto>{
    public void salvar (Produto objProduto){
        String sql = "INSERT INTO produto(nomeProduto, precoVenda, quantidadeEstoque, codigoMarca, codigoCategoria, precoCompra) VALUES(?,?,?,?,?,?)";
        save(sql, objProduto.getNomeProduto(), objProduto.getPrecoVenda(), objProduto.getQuantidadeEstoque(), objProduto.getMarca().getCodigoMarca(), objProduto.getCategoria().getCodigoCategoria(), objProduto.getPrecoCompra());
    }
    public void alterar(Produto objProduto){
        String sql= "UPDATE produto SET nomeProduto=?, precoVenda=?, quantidadeEstoque=?, codigoMarca=?, codigoCategoria=?, precoCompra=? WHERE codigoProduto=?";
        save(sql, objProduto.getNomeProduto(),objProduto.getPrecoVenda(), objProduto.getQuantidadeEstoque(), objProduto.getMarca().getCodigoMarca(), objProduto.getCategoria().getCodigoCategoria(), objProduto.getPrecoCompra(), objProduto.getCodigoProduto());
    }
    public void excluir(Produto objProduto){
        String sql= "DELETE FROM produto WHERE codigoProduto=?";
        save(sql, objProduto.getCodigoProduto());
    }
    
    public List<Produto> buscarTodosProdutos(){
        String sql = "SELECT * FROM produto";
           return  buscarTodos(sql, new ProdutoRowMapper());
    }
    
    public Produto buscarProdutoPorId(int id){
        String sql = "SELECT * FROM produto WHERE codigoProduto=?";
           return buscarPorId(sql, new ProdutoRowMapper(), id);
    }
    private static class ProdutoRowMapper implements RowMapper<Produto>{
        MarcaDao marcaDao = new MarcaDao();
        CategoriaDao categoriaDao = new CategoriaDao();
        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
           Produto objProduto = new Produto();
           objProduto.setCodigoProduto(rs.getInt("codigoProduto"));
           objProduto.setNomeProduto(rs.getString("nomeProduto"));
           objProduto.setPrecoVenda(rs.getDouble("precoVenda"));
           objProduto.setPrecoCompra(rs.getDouble("precoCompra"));
           objProduto.setQuantidadeEstoque(rs.getInt("quantidadeEstoque"));
           
           objProduto.setMarca(marcaDao.buscarMarcaPorId(rs.getInt("codigoMarca")));
           objProduto.setCategoria(categoriaDao.buscarCategoriaPorId(rs.getInt("codigoCategoria")));
           
           System.out.println("Mapeando o objeto "+objProduto.toString());
           return objProduto;
        }        
}
}

