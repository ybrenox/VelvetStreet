/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.velvetstreet.modelo.dao;

import com.mycompany.velvetstreet.entidade.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;

public class UsuarioDao {

    public boolean cadastrar(Usuario usuario) throws SQLException {

        String sql = "INSERT INTO usuario "
                   + "(nomeusuario, senhahash, email) "
                   + "VALUES (?, ?, ?)";

        String senhaHash = BCrypt.hashpw(
            usuario.getSenhahash(),
            BCrypt.gensalt()
        );

        try (Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNomeusuario());
            stmt.setString(2, senhaHash);
            stmt.setString(3, usuario.getEmail());

            return stmt.executeUpdate() > 0;
        }
    }

    public Usuario buscarPorNome(String nomeusuario) throws SQLException {

        String sql = "SELECT id, nomeusuario, senhahash, email "
                   + "FROM usuario WHERE nomeusuario = ?";

        try (Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, nomeusuario);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    Usuario usuario = new Usuario();

                    usuario.setId(rs.getInt("id"));
                    usuario.setNomeusuario(rs.getString("nomeusuario"));
                    usuario.setSenhahash(rs.getString("senhahash"));
                    usuario.setEmail(rs.getString("email"));

                    return usuario;
                }
            }
        }

        return null;
    }
    
public Usuario buscarPorEmail(String email) throws SQLException {

    String sql = "SELECT id, nomeusuario, senhahash, email "
               + "FROM usuario WHERE email = ?";

    try (Connection con = ConnectionFactory.getInstance().getConnection();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, email);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNomeusuario(rs.getString("nomeusuario"));
                usuario.setSenhahash(rs.getString("senhahash"));
                usuario.setEmail(rs.getString("email"));
                return usuario;
            }
        }
    }

    return null;
}

    
public boolean emailExiste(String email) throws SQLException {

    String sql = "SELECT id FROM usuario WHERE email = ?";

    try (Connection con = ConnectionFactory.getInstance().getConnection();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, email);

        try (ResultSet rs = stmt.executeQuery()) {
            return rs.next();
        }
    }
}



}
