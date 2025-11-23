/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author luise
 */
public class Cuervo extends Animal {

    public Cuervo(String nombre) {
        super(nombre);
    }
    
    
    @Override
    public void hacerSonido(){
        System.out.println("El cuervo canta");
    }
    public void volar(){
        System.out.println("Cuervo volando");
    }
}
