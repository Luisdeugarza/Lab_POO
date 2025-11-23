/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author luise
 */
public class Aguila extends Animal implements IVolar {

    public Aguila(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " hace sonido");
    }

    public void nadar() {
        System.out.println(nombre + " nadando");
    }

    @Override
    public void volar(){
        System.out.println(nombre + " volando");
    }
    
}
