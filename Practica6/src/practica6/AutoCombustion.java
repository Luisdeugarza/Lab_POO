/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica6;
import tipoDeMotor.ICombustion;
import transporte.Vehiculo;
/**
 *
 * @author luise
 */
public class AutoCombustion extends Vehiculo implements ICombustion {
    
    public AutoCombustion(String marca, String modelo, double velocidad){
        super(marca, modelo, velocidad);
    }
    
    @Override
    public String tipo() {
        return "Auto de Combustión";
    }

    @Override
    public void cargarGas(double litrosGas) {
        System.out.println(marca + " " + modelo + " cargando " + litrosGas + " litros de gasolina");
    }
    public void describir() {
        System.out.println(marca + " " + modelo + " - Velocidad: " + getVelocidad() + " km/h");
    }
}
