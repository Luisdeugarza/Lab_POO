/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica4;
import animales.*;
/**
 *
 * @author luise
 */
public class RunPractica4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Animal a = new Animal("Electrico");
        Gato g = new Gato("Pinut");
        Cuervo c = new Cuervo("Cuervi");
        Perro p = new Perro("Scooby");
        Pajaro pa = new Pajaro("Loco");
        
        a.mostrarNombre();
        a.hacerSonido();
        System.out.println(a.comer());
        
        g.mostrarNombre();
        g.hacerSonido();
        System.out.println(a.comer());
        
        c.mostrarNombre();
        c.hacerSonido();
        System.out.println(a.comer());
        c.volar();
        
        p.mostrarNombre();
        p.hacerSonido();
        System.out.println(a.comer());
        p.morder();
        
        pa.mostrarNombre();
        pa.hacerSonido();
        System.out.println(a.comer());
        pa.picar();
    }
    
    
}
