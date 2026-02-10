/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Classes;

/**
 *
 * @author Wellington Almeida
 */
public class MeuCartaoTxt extends IdealTxt{
    final int DATA_MEU = 3;
    final int SALDO_MEU = 4;
    
    @Override
    public String selecionaUltimaAtualizacao() {
        return getLinha(this.DATA_MEU);
    }
    
    @Override
    public int selecionaSaldo() {
        return Integer.parseInt(getLinha(this.SALDO_MEU));
    }

    @Override
    public void atualizaSaldo() {
        this.setLinha(this.SALDO_MEU,String.valueOf(this.getSaldo()));
    }

    @Override
    public void atualizaUltimaAtualizacao() {
        this.setLinha(this.DATA_MEU, this.getUltimaAtualizacao());
    }
    
}
