/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicauno;

import Calculador.Calculadora;

/**
 *
 * @author luise
 */
public class RunPracticaUno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Calculadora casio = new Calculadora();
        
        System.out.println("Suma: " + casio.suma(10, 60));
        System.out.println("Multiplicacion: " + casio.multiplicacion(5, 7));
        System.out.println("Division: " + casio.division(24, 4));
        
        
        casio.resta(50, 15);
        
        
    
    }
    
}
