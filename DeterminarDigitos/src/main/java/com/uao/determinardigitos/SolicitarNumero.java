/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.determinardigitos; 
import Calculos.Digitos;
import javax.swing.JOptionPane;


/**
 *
 * @author Vero
 */
public class SolicitarNumero {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        String numero= JOptionPane.showInputDialog("Ingrese el numero del cual desea saber la cantidad de digitos: ");
        
        Digitos resultado = new Digitos(numero);
        resultado.mostrarDigitos();
        
        
    }
}
    