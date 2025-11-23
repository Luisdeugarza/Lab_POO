/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica6;

import tipoDeMotor.ICombustion;
import tipoDeMotor.IElectrico;
import transporte.Vehiculo;

/**
 *
 * @author luise
 */
public class Hibrido extends Vehiculo implements IElectrico, ICombustion {
    
    public Hibrido(String modelo, String marca, double velocidad){
        super(marca, modelo, velocidad);
    }
    @Override
    public void cargar(double KWh) {
        System.out.println("Cargando vehiculo modo electrico");
    }

    @Override
    public void cargarGas(double litrosGas) {
        System.out.println("Cargando vehiculo modo gasolina");
    }

    @Override
    public String tipo() {
        return "Auto hibrido";
    }
    
}
