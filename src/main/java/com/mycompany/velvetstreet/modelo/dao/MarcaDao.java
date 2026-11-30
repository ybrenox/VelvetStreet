package com.mycompany.velvetstreet.modelo.dao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author breno
 */

/**
 *
 * @author 17480220677
 */
import com.mycompany.velvetstreet.entidade.Marca;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 17480220677
 */
public class MarcaDao extends GenericoDAO {
    public void salvar (Marca objMarca){
        String sql = "INSERT INTO Marca(nomeMarca) VALUES(?)";
        save(sql, objMarca.getNomeMarca());
    }
    public void alterar(Marca objMarca){
        String sql= "UPDATE marca SET nomeMarca=? WHERE codigoMarca=?";
        save(sql, objMarca.getNomeMarca(), objMarca.getCodigoMarca());
    }
    public void excluir(Marca objMarca){
        String sql= "DELETE FROM marca WHERE codigoMarca=?";
        save(sql, objMarca.getCodigoMarca());
    }
    
    public List<Marca> buscarTodosMarcas(){
        String sql = "SELECT * FROM marca";
           return  buscarTodos(sql, new MarcaRowMapper());
    }
    
    public Marca buscarMarcaPorId(int id){
        String sql = "SELECT * FROM marca WHERE codigoMarca=?";
           return (Marca) buscarPorId(sql, new MarcaRowMapper(), id);//(possível erro)-> Ver o porque do (Marca) aparecer 
    }
    private static class MarcaRowMapper implements RowMapper<Marca>{

        private MarcaRowMapper() {
        }

        @Override
        public Marca mapRow(ResultSet rs) throws SQLException {
           Marca objMarca = new Marca();
           objMarca.setCodigoMarca(rs.getInt("codigoMarca"));
           objMarca.setNomeMarca(rs.getString("nomeMarca"));
           
            System.out.println("Mapeando o objeto "+objMarca.toString());
           
            return objMarca;
        }
        
    }
}

