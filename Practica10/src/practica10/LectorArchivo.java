/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica10;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author luise
 */
public class LectorArchivo extends Thread {
    private String nombreArchivo;
    
    public LectorArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }
    
    @Override
    public void run() {
        try {
            java.io.BufferedReader reader = new java.io.BufferedReader(
                new java.io.FileReader(nombreArchivo));
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(Thread.currentThread().getName() + " leyendo: " + linea);
                Thread.sleep(500);
            }
            reader.close();
        } catch (java.io.IOException | InterruptedException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}