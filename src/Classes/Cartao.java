/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Classes;

import java.sql.Connection;

/**
 *
 * @author Wellington Almeida
 */
public abstract class Cartao{
    public Calendario ultimaAtualizacao = new Calendario();
    protected int saldo;
    public final static int SALDO_TOTAL = 48;
    public final static int SALDO_DIA = 2;
    protected Connection con;
    
    
    Cartao(Connection con){
        this.setCon(con);
        this.setUltimaAtualizacao(this.selecionaUltimaAtualizacao());
        this.setSaldo(this.selecionaSaldo());
    }
    
    public abstract String selecionaUltimaAtualizacao();
    public abstract int selecionaSaldo();
    public abstract void atualizaSaldo();
    public abstract void atualizaUltimaAtualizacao();
    
    public String getUltimaAtualizacao(){
        return this.ultimaAtualizacao.getData();
    }
    
    public void setUltimaAtualizacao(String s){
        this.ultimaAtualizacao.setData(s);
        this.atualizaUltimaAtualizacao();
    }
    
    public String getUltimaAtualizacao(int i){
        return this.ultimaAtualizacao.getDataExtenso();
    }
    public int getSaldo(){
        return this.saldo;
    }
    public void setSaldo(int saldo){
        this.saldo = saldo;
        this.atualizaSaldo();
    }
    public void addSaldo(int saldo){
        this.saldo += saldo;
    }
    
    public void setCon(Connection con) { 
        this.con = con; 
    }
    public Connection getCon(){
        return this.con;
    }
}

/*interface CartaoUtilizavel{
    public String selecionaUltimaAtualizacao();
    public int selecionaSaldo();
}*/
