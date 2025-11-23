/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica7;

/**
 *
 * @author luise
 */
public class TransporteFerroviario extends Transporte implements Operable {
    
    public TransporteFerroviario(String id, int capacidad) {
        super(id, capacidad);
    }
    
    @Override
    public String tipo() {
        return "Ferroviario";
    }
    
    @Override
    public void mover() {
        System.out.println("Circulando por rieles...");
    }
    
    @Override
    public void realizarMantenimiento() {
        System.out.println("Mantenimiento ferroviario: revision de rieles y vagones.");
    }
}
