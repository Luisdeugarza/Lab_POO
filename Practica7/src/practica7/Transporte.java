/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica7;

/**
 *
 * @author luise
 */
public abstract class Transporte {
    // encapsulamiento
    private String id;
    private int capacidad;
    
    public Transporte(String id, int capacidad) {
        this.id = id;
        setCapacidad(capacidad); 
    }
    
    // ENCAPSULAMIENTO: getters y setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public int getCapacidad() {
        return capacidad;
    }
    
    public void setCapacidad(int capacidad) {
        
        if (capacidad > 500) {
            throw new IllegalArgumentException("La capacidad no puede ser mayor a 500");
        }
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        this.capacidad = capacidad;
    }
    
    
    public void transportar(int pasajeros) throws CapacidadExcedidaException {
        if (pasajeros > capacidad) {
            throw new CapacidadExcedidaException(
                String.format("Pasajeros (%d) exceden capacidad (%d) en %s", 
                    pasajeros, capacidad, tipo())
            );
        }
        System.out.printf("Transportando %d pasajeros en %s [%s]%n", 
                         pasajeros, tipo(), id);
    }
    
    // herencia
    public abstract String tipo();
    public abstract void mover();
}
