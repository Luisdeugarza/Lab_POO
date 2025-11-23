package practica2;
import Transportes.Automovil;
import Transportes.Carro;

public class RunPractica2 {
    
    public static void main(String[] args) {
        
        Automovil auto = new Automovil();
        auto.setMarca("Ford");
        auto.setModelo("Mustang");
        auto.setColor("Rojo");
        
        System.out.println("El automovil marca: " + auto.getMarca());
        System.out.println("Modelo: " + auto.getModelo());
        System.out.println("Color: " + auto.getColor());
        
        auto.encenderMotor();
        System.out.println(auto.avanzar());
        auto.acelerar(30);
        System.out.println("Velocidad: " + auto.getVelocidad() + " km/h");
        
        System.out.println("-------Carro taurus------");
        
        Carro taurus = new Carro();
        taurus.encenderMotor();
        taurus.displayInfo();
        taurus.acelerar(25);
        
        System.out.println("-------Carro topaz------");
        
        Carro topaz = new Carro("Ford" , "Topaz", "2025");
        topaz.displayInfo();
        topaz.encenderMotor();
        topaz.acelerar(40);
        topaz.frenar(15);
    }
}