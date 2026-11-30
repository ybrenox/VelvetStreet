/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Venda;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * DAO responsável pelo CRUD do Cabeçalho da Venda
 * @author 13062047631
 */
public class VendaDao extends GenericoDAO<Venda> {

    public void salvar(Venda objVenda) {
        String sql = "INSERT INTO venda(dataVenda, codigoFuncionario, codigoForma, codigoCliente, codigoEnderecoCliente) VALUES(?,?,?,?,?)";
        save(sql,
             objVenda.getDataVenda(),
             objVenda.getFuncionario().getCodigoFuncionario(),
             objVenda.getFormaPagamento().getCodigoFormaPagamento(),
             objVenda.getCliente().getCodigoCliente(),
             objVenda.getEnderecoCliente().getCodigoEndereco());
    }

    public void alterar(Venda objVenda) {
        String sql = "UPDATE venda SET dataVenda=?, codigoFuncionario=?, codigoForma=?, codigoCliente=?, codigoEnderecoCliente=? WHERE codigoVenda=?";
        save(sql,
             objVenda.getDataVenda(),
             objVenda.getFuncionario().getCodigoFuncionario(),
             objVenda.getFormaPagamento().getCodigoFormaPagamento(),
             objVenda.getCliente().getCodigoCliente(),
             objVenda.getEnderecoCliente().getCodigoEndereco(),
             objVenda.getCodigoVenda());
    }

    public void excluir(Venda objVenda) {
        String sql = "DELETE FROM venda WHERE codigoVenda=?";
        save(sql, objVenda.getCodigoVenda());
    }

    public List<Venda> buscarTodosVendas() {
        String sql = "SELECT * FROM venda";
        return buscarTodos(sql, new VendaRowMapper());
    }

    public Venda buscarVendaPorId(int id) {
        String sql = "SELECT * FROM venda WHERE codigoVenda=?";
        return buscarPorId(sql, new VendaRowMapper(), id);
    }

    // Mapeador de linhas do ResultSet para o Objeto Venda
    private static class VendaRowMapper implements RowMapper<Venda> {

        FuncionarioDao funcionarioDao = new FuncionarioDao();
        FormaPagamentoDao formaPagamentoDao = new FormaPagamentoDao();
        ClienteDao clienteDao = new ClienteDao();
        EnderecoDao enderecoDao = new EnderecoDao();

        @Override
        public Venda mapRow(ResultSet rs) throws SQLException {
            Venda objVenda = new Venda();
            objVenda.setCodigoVenda(rs.getInt("codigoVenda"));
            objVenda.setDataVenda(rs.getDate("dataVenda").toLocalDate());

            // Busca e preenche os objetos das chaves estrangeiras
            objVenda.setFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("codigoFuncionario")));
            objVenda.setFormaPagamento(formaPagamentoDao.buscarFormaPagamentoPorId(rs.getInt("codigoForma")));
            objVenda.setCliente(clienteDao.buscarClientePorId(rs.getInt("codigoCliente")));
            objVenda.setEnderecoCliente(enderecoDao.buscarEnderecoPorId(rs.getInt("codigoEnderecoCliente")));

            System.out.println("Mapeando o objeto Venda: " + objVenda.toString());
            return objVenda;
        }
    }
}