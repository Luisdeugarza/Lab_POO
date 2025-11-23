/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica10;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author luise
 */
public class Practica10 {

    public static void main(String[] args) {
        //esto es para que se obtenga el path y se pueda usar en cualquier laptop que lo corra
        String directorioProyecto = System.getProperty("user.dir");
        System.out.println("Directorio del proyecto: " + directorioProyecto);
        
        crearArchivos(directorioProyecto);
        
        LectorArchivo hilo1 = new LectorArchivo(directorioProyecto + "/sucursal1.txt");
        LectorArchivo hilo2 = new LectorArchivo(directorioProyecto + "/sucursal2.txt");
        LectorArchivo hilo3 = new LectorArchivo(directorioProyecto + "/sucursal3.txt");
        
        hilo1.start();
        hilo2.start();
        hilo3.start();
        
        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            System.out.println("Error en la espera de hilos: " + e.getMessage());
        }
    }
    
    private static void crearArchivos(String directorio) {
        try {
            java.io.FileWriter writer1 = new java.io.FileWriter(directorio + "/sucursal1.txt");
            writer1.write("Ana\nLuis\nSofia\nMau\nAndres\n");
            writer1.close();
            
            java.io.FileWriter writer2 = new java.io.FileWriter(directorio + "/sucursal2.txt");
            writer2.write("Carlos\nMarta\nPedro\n");
            writer2.close();
            
            java.io.FileWriter writer3 = new java.io.FileWriter(directorio + "/sucursal3.txt");
            writer3.write("Laura\nJorge\nDiego\n");
            writer3.close();
            
            System.out.println("Archivos creados en: " + directorio);
            
        } catch (java.io.IOException e) {
            System.out.println("Error al crear archivos: " + e.getMessage());
        }
    }
}
