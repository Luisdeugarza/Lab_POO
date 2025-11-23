package Transportes;

public class Carro {
    
    private String marca;
    private String modelo;
    private String año;
    private int velocidad;
    private boolean motorEncendido;
    
    public Carro(){
        this.marca = "Toyota";
        this.modelo = "Taurus";
        this.año = "2020";
        this.velocidad = 0;
        this.motorEncendido = false;
    }
    
    public Carro(String marca, String modelo, String año){
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.velocidad = 0;
        this.motorEncendido = false;
    }
    
    public void displayInfo(){
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Ano: " + año);
        System.out.println("Velocidad actual: " + velocidad + " km/h");
    }
    
    public void encenderMotor(){
        motorEncendido = true;
        System.out.println("Motor del carro encendido");
    }
    
    public void acelerar(int incremento) {
        if(motorEncendido) {
            velocidad += incremento;
            System.out.println("Carro acelerando a " + velocidad + " km/h");
        } else {
            System.out.println("Motor apagado");
        }
    }
    
    public void frenar(int decremento) {
        if(velocidad >= decremento) {
            velocidad -= decremento;
        } else {
            velocidad = 0;
        }
        System.out.println("Frenando... velocidad: " + velocidad + " km/h");
    }
}