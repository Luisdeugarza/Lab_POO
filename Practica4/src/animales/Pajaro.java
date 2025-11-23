/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author luise
 */
public class Pajaro extends Animal {
    
    public Pajaro(String nombre) {
        super(nombre);
    }
    @Override
    public void hacerSonido(){
        System.out.println("El pajaro canta");
    }
    public void picar(){
        System.out.println("Pajaro pica un arbol");
    }
}
