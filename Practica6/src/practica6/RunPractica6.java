/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica6;


import java.util.*;
import transporte.Vehiculo;
import tipoDeMotor.ICombustion;
import tipoDeMotor.IElectrico;

/**
 *
 * @author luise
 */
public class RunPractica6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Hibrido b = new Hibrido("byd","dolphin",30.00);
        AutoCombustion combustion = new AutoCombustion("Toyota", "Corolla", 25.00);
        AutoElectrico electrico = new AutoElectrico("Tesla", "Model 3", 40.00);
        System.out.println(b.tipo());
        b.acelerar();
        
        Vehiculo g = new Hibrido("byd","dolphin",30.00);
        
        List<Vehiculo>flota = Arrays.asList(b, combustion, electrico, g); 
        
        
 
        for(Vehiculo v:flota){
            
            v.describir(); 
            v.acelerar();  
            v.describir(); 
            
            if (v instanceof IElectrico) { 
                IElectrico electricoVeh = (IElectrico) v; 
                electricoVeh.cargar(50.0);
            }
            
            if (v instanceof ICombustion) { 
                ICombustion combustionVeh = (ICombustion) v; 
                combustionVeh.cargarGas(40.0);
            }
        }
        
        b.acelerar();
        b.acelerar(25.0);
        b.describir();
    }
   
    
}