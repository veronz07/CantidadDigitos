/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Calculos;

import javax.swing.JOptionPane;

/**
 *
 * @author Vero
 */
public class Digitos {
    
    private String numero;

    public Digitos(String numero) {
        this.numero = numero;
    }
    
    public int obtenerCantidadDigitos(){
        int contador = 0;
        
        for (int i=0 ; i < numero.length(); i++){
            char c= numero.charAt(i);
            if (Character.isDigit(c)){
                contador++;
            }
        }
        return contador;
    }
    
    public void mostrarDigitos(){
        JOptionPane.showMessageDialog(null,
                "El número ingresado tiene un total de : "+ obtenerCantidadDigitos()+" digitos. c;");
        
    }
}
