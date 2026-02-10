/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package passagem;
import java.sql.*;
/**
 *
 * @author Wellington Almeida
 * 
CREATE DATABASE passagens;
USE passagens;

CREATE TABLE acompPassagens(
atualizacaoIdeal CHAR(8) PRIMARY KEY,
saldoIdeal INT,
atualizacaoMeu CHAR(8),
saldoMeu INT
);
 */
public class Conexao {
    public static Connection abrirConexao() { 
    
    Connection con = null;
    
    try{
        
        Class.forName("com.mysql.jdbc.Driver").newInstance();
        String url = "jdbc:mysql://127.0.0.1/psg?";
        url += "user=root&password=";
        con = DriverManager.getConnection(url);
        System.out.println("Conexão aberta."); 
        
    } catch (SQLException e) { 
        System.out.println("SQLException");
        System.out.println(e.getMessage()); 
        
    } catch (ClassNotFoundException e) { 
        System.out.println("ClassNotFoundException");
        System.out.println(e.getMessage()); 
        
    } catch (Exception e) { 
        
        System.out.println(e.getMessage()); 
        
    }
    
    return con; 
    
    }
    
    public static void fecharConexao(Connection con) { 
    
    try { 
        
        con.close(); 
        System.out.println("Conexão fechada."); 
        
        } catch (SQLException e) { 
            
            System.out.println(e.getMessage());
            
        } catch (Exception e) { 
            
            System.out.println(e.getMessage()); 
            
        } 
    }
    
//    public static void main(String[] args) {
//        Connection con = Conexao.abrirConexao();
//        System.out.println(con);
//    }
}
