package Transportes;

public class Automovil {
    
    private String marca;
    private String modelo;
    private String color;
    private int velocidad;
    private boolean motorEncendido;
    
    public Automovil(){
        this.velocidad = 0;
        this.motorEncendido = false;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public int getVelocidad() {
        return velocidad;
    }
    
    public void encenderMotor(){
        motorEncendido = true;
        System.out.println("Motor automovil encendido");
    }
    
    public String avanzar(){
        if(motorEncendido) {
            return "Automovil avanzando";
        } else {
            return "Motor apagado, no puede avanzar";
        }
    }
    
    public void acelerar(int incremento) {
        if(motorEncendido) {
            velocidad += incremento;
            System.out.println("Acelerando... velocidad: " + velocidad + " km/h");
        } else {
            System.out.println("Enciende el motor primero");
        }
    }
}