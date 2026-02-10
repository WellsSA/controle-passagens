/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Classes;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Wellington Almeida
 */
public class IdealTxt extends Cartao{
    
    final int DATA_IDEAL = 1;
    final int SALDO_IDEAL = 2;
    public IdealTxt(){
        super(null);
    }
    /*
    linha 1 = dataIdeal
    linha 2 = saldoIdeal
    linha 3 = dataMeu
    linha 4 = dataIdeal
    */
    
    
    public BufferedReader lerArquivo(){
        FileReader fr = null;
        try {
            String caminho = ClassLoader.getSystemResource("").getPath().replace("%20", " ");
            fr = new FileReader(caminho + "/passagem/bd.txt");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(IdealTxt.class.getName()).log(Level.SEVERE, null, ex);
        }
        return new BufferedReader(fr);
    }
    
    public PrintStream gravarArquivo(){
        PrintStream ps = null;
        try {
            String caminho = ClassLoader.getSystemResource("").getPath().replace("%20", " ");
            ps = new PrintStream(caminho + "passagem/bd.txt");
            //ps.print("uhulUhul");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(IdealTxt.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ps;
    }
    
    
    public String getLinha(int linha){
        
        String ret = "";
        try {
            BufferedReader arquivo = lerArquivo();
            for(int i = 0; i < linha; i++){
                ret = arquivo.readLine();
            }
        } catch (IOException ex) {
            Logger.getLogger(IdealTxt.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ret;
    }
    
    @Override
    public String selecionaUltimaAtualizacao() {
        return getLinha(this.DATA_IDEAL);
    }
    
    @Override
    public int selecionaSaldo() {
        return Integer.parseInt(getLinha(this.SALDO_IDEAL));
    }

    @Override
    public void atualizaSaldo() {
        this.setLinha(this.SALDO_IDEAL,String.valueOf(this.getSaldo()));
    }

    @Override
    public void atualizaUltimaAtualizacao() {
        this.setLinha(this.DATA_IDEAL, this.getUltimaAtualizacao());
    }
    
    public void setLinha(int linha, String texto){
        String[] linhas = new String[5];
        for(int i = 1; i <= 4; i++)
            linhas[i] = this.getLinha(i);
        linhas[linha] = texto;    
        PrintStream gravar = gravarArquivo();

        for(int i = 1; i <= 4; i++)
            gravar.println(linhas[i]);
    }
    
}
