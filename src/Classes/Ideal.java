/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Classes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Wellington Almeida
 */
public class Ideal extends Cartao /*implements CartaoUtilizavel*/{
    
    public Ideal(Connection con){
        super(con);
    }
    @Override
    public String selecionaUltimaAtualizacao() {
        String result = "";
        try {
            PreparedStatement sd = getCon().prepareStatement("SELECT atualizacaoIdeal FROM acompPassagens");
            ResultSet resultado = sd.executeQuery();
            
            while(resultado.next()){
                result = resultado.getString("atualizacaoIdeal");
            }
        }catch (Exception e) {
            System.err.println("erro ao atualizar data ideal.");
        }finally{
            return result;
        }
//        return "06/06/17";
    }

    @Override
    public int selecionaSaldo() {
        int result = 0;
        try {
            PreparedStatement sd = getCon().prepareStatement("SELECT saldoIdeal FROM acompPassagens");
            ResultSet resultado = sd.executeQuery();
            
            while(resultado.next()){
                result = resultado.getInt("saldoIdeal");
            }
        }catch (Exception e) {
            System.err.println("erro ao atualizar saldo.");
        }finally{
            return result;
        }
    }

    @Override
    public void atualizaSaldo() {
        try {
            PreparedStatement ps = getCon().prepareStatement("UPDATE acompPassagens SET saldoIdeal = ?;");
            ps.setInt(1,this.getSaldo());
            ps.executeUpdate();
        }catch (SQLException e) { 
            System.err.println("erro update:" + e.getMessage() + e.getLocalizedMessage()); 
        }
    }

    @Override
    public void atualizaUltimaAtualizacao() {
        try {
            PreparedStatement ps = getCon().prepareStatement("UPDATE acompPassagens SET atualizacaoIdeal = ?;");
            ps.setString(1,this.getUltimaAtualizacao());
            ps.executeUpdate();
        }catch (SQLException e) { 
            System.err.println("erro update:" + e.getMessage() + e.getLocalizedMessage()); 
        }
    }
    
}
