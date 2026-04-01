/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula3.exemplo3.pkgdo.pkgwhile;

import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula3Exemplo3DoWhile {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int i = 0;
            do {
                JOptionPane.showMessageDialog(null,"Valor de i: " + i);
                i++;
            } while (i < 5);

    }
    
}
