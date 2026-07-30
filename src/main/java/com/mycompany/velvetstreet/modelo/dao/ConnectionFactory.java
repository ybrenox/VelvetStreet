/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.velvetstreet.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author 13062047631
 */
public class ConnectionFactory {
    private static final String DB_URL="jdbc:mysql://localhost:3307/velvetstreet?useSSL=false";
    private static final String DB_DRIVER="com.mysql.cj.jdbc.Driver";
    private static final String DB_USER="root";
    private static final String DB_PASSWORD="1234";
    
    //Variavél estática que mantém a instncia única ConnectionFactory
    private static ConnectionFactory instance;
    
    //O construtor é privado para impedir a criação direta de instância da classe fora dela
    /*O construtor é privado para impedir a criação direta de instâncias da classe fora dela mesma. 
    Dentro do construtor, o driver JDBC é carregado usando Class.forName(DB_DRIVER). 
    Se o driver não for encontrado, uma exceção ClassNotFoundException é capturada e uma nova RuntimeException 
    é lançada, indicando que o driver do banco de dados não foi encontrado.*/
    private ConnectionFactory(){
        try{
            Class.forName(DB_DRIVER);
        }catch(ClassNotFoundException ex){
            throw new RuntimeException("Driver do banco de dados não encontrado"+ex);
        }
    }
    //método publico estatico que permite acesso a instacia unica da connectionFactory
    public static ConnectionFactory getInstance(){
        if(instance==null){
            instance=new ConnectionFactory();
        }
        return instance;
    }
    
    public Connection getConnection() throws SQLException{
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
    
    public PreparedStatement getPreparedStatement(String sql) throws SQLException{
    
        Connection con = getConnection();
        return con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
    }
    
}
