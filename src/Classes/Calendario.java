/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Classes;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 *
 * @author Wellington Almeida
 */
public class Calendario {
    public Calendar cal = Calendar.getInstance();
    public DateFormat formatador = new SimpleDateFormat("dd/MM/yy");
    
    public Calendario diaUtil(){
        if(cal.get(Calendar.DAY_OF_WEEK) == 1)//se for domingo
            cal.add(Calendar.DAY_OF_WEEK,1);    
        
        else if(cal.get(Calendar.DAY_OF_WEEK) == 7)//se for sabado
            cal.add(Calendar.DAY_OF_WEEK,2);
        //System.out.println(cal.get(Calendar.DAY_OF_MONTH));  
        return this;
    }
    
    public void setData(String dataStr){
        try{
            cal.setTime(this.formatador.parse(dataStr));
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public String getData(){
        return this.formatador.format(cal.getTime());
    }
    
    public String getDataExtenso(){
        DateFormat df = DateFormat.getDateInstance(DateFormat.FULL, new Locale("pt", "BR"));
        return df.format(cal.getTime());
    }
    public static void main(String[] args) {
        Calendario car = new Calendario();
        System.out.println(car.getDataExtenso());
    }
    /*public static void main(String[] args) {
        Calendario car = new Calendario();
        car.setData("10/09/17");
        System.out.println(car.cal.get(Calendar.DAY_OF_WEEK));
        DateFormat df = DateFormat.getDateInstance(DateFormat.MEDIUM, new Locale("pt", "BR"));
        System.out.println(car.getData());
    }*/
}
