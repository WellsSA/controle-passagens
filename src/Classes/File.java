/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Classes;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Wellington Almeida
 */
public class File {
    
    public void gravar(){
    
        try{
            String caminho = ClassLoader.getSystemResource("").getPath().replace("%20", " ");
            
            FileWriter arq = new FileWriter(caminho + "/passagem/teste.txt");
            PrintWriter gravarArq = new PrintWriter(arq);

            gravarArq.printf("+--Resultado--+%n");

            arq.close();
        }catch(Exception e){
            
        }
    }
    public static void main(String[] args) throws Exception {
        String caminho = ClassLoader.getSystemResource("").getPath().replace("%20", " ");
        
//        OutputStream bytes = new FileOutputStream(caminho + "passagem/teste.txt", true); // passado "true" para gravar no mesmo arquivo
//		OutputStreamWriter chars = new OutputStreamWriter(bytes);
//		BufferedWriter strings = new BufferedWriter(chars);
//		strings.write("Zulencio");
//		strings.close();

        PrintStream ps = new PrintStream(caminho + "passagem/teste.txt");
        for(int i = 0; i < 3; i++)
        ps.println("uhulUhul");
    }
//    public static void main(String[] args) throws Exception {
//       int i;
//       int n = 10;
//       String caminho = ClassLoader.getSystemResource("").getPath().replace("%20", " ");
//        System.out.println(caminho);
//        //System.exit(0);
//       FileWriter arq = new FileWriter(caminho + "passagem/tabuada.txt");
//       PrintWriter gravarArq = new PrintWriter(arq);
//
//       gravarArq.printf("+--Resultado--+%n");
//       for (i=1; i<=10; i++) {
//         gravarArq.printf("| %2d X %d = %2d |%n", i, n, (i*n));
//       }
//       gravarArq.printf("+-------------+%n");
//
//       arq.close();
//
//       System.out.printf("\nTabuada do %d foi gravada com sucesso em \"d:\\tabuada.txt\".\n", n);
//    }
    
}
