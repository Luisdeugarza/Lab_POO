/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica5;

import animales.Delfin;
import animales.Aguila;
import animales.Cuervo;
import animales.Perro;
/**
 *
 * @author luise
 */
public class RunPractica5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Delfin d = new Delfin("flipper");
        
        String r;
        r = d.respirar();
        System.out.println(r);
        d.despertar();
        d.comer();
        d.hacerSonido();
        d.nadar();
        
        Aguila a = new Aguila("Ash");
        a.despertar();
        a.comer();
        a.hacerSonido();
        a.volar();
    
      
        Perro p = new Perro("Maxi");
        p.despertar();
        p.comer();
        p.hacerSonido();
        p.correr();
        Cuervo c = new Cuervo("Cuervi");
        c.despertar();
        a.comer();
        a.hacerSonido();
        a.volar();
    }
    
}
