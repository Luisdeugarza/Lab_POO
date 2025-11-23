/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Calculador;

/**
 *
 * @author luise
 */
public class Calculadora {
    
    private String marca;
    
    public double suma(double a, double b){
        
        return a+b;
        
    }
    
    public double multiplicacion(double a, double b) {
        return a * b;
    }       
    public double division(double a, double b) {
        
        return a / b;
    }  
    public void resta(double a, double b) {
        double resultado = a - b;
        System.out.println("Resta: " + resultado);
    }
    
}
