/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica7;
import java.util.ArrayList;

/**
 *
 * @author luise
 */
public class Practica7 {

    public static void main(String[] args) {
        System.out.println("SISTEMA BASICO DE TRANSPORTES");
        System.out.println("=" .repeat(50));
        
        // POLIMORFISMO: ArrayList de tipo base Transporte
        ArrayList<Transporte> transportes = new ArrayList<>();
        
        
        transportes.add(new TransporteMaritimo("BAR-01", 70));
        transportes.add(new TransporteTerrestre("BUS-01", 50));
        transportes.add(new TransporteAereo("AV-777", 80));
        transportes.add(new TransporteFerroviario("TREN-001", 100)); 
        
        int pasajeros = 60; 
        
        // POLIMORFISMO: itera sobre todos los transportes
        for (Transporte transporte : transportes) {
            System.out.println("--- " + transporte.tipo() + " ---");
            
            // Método mover() - poliformismo
            transporte.mover();
            
            // manejo de excepciones con try-catch
            try {
                transporte.transportar(pasajeros);
            } catch (CapacidadExcedidaException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
            
            // INTERFACE: llamada al método de la interface

            if (transporte instanceof Operable) {
                ((Operable) transporte).realizarMantenimiento();
            }
            
            System.out.println();
        }
        
        // Demostración de validación en setter
        System.out.println("=" .repeat(50));
        System.out.println("DEMOSTRACION DE VALIDACION EN SETTER:");
        try {
            TransporteTerrestre busGrande = new TransporteTerrestre("BUS-XL", 600);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }
        
        // ENCAPSULAMIENTO: dem getters y setters
        System.out.println("\nDEMOSTRACION DE ENCAPSULAMIENTO:");
        TransporteAereo avion = new TransporteAereo("AV-123", 150);
        System.out.println("Capacidad inicial: " + avion.getCapacidad());
        avion.setCapacidad(200);
        System.out.println("Capacidad despues de setter: " + avion.getCapacidad());
    }
}