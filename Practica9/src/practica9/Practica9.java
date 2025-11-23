/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica9;
import java.io.*;
import java.util.Scanner;
/**
 *
 * @author luise
 */
public class Practica9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            String rutaCarpeta = "C:\\Users\\luise\\Downloads\\datos";
        String archivoProductos = rutaCarpeta + "\\productos.txt";
        
        File carpeta = new File(rutaCarpeta);
        
        if (!carpeta.exists()) {
            if (carpeta.mkdirs()) {
                System.out.println("Carpeta 'datos' creada correctamente.");
            } else {
                System.out.println("Error al crear la carpeta 'datos'.");
                return;
            }
        } else {
            System.out.println("Carpeta 'datos' ya existe.");
        }
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== Registro de productos ===");
        System.out.print("Cuantos productos quieres agregar?: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();
        
        String[] productos = new String[cantidad];
        
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nProducto #" + (i + 1));
            System.out.print("ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Categoria: ");
            String categoria = scanner.nextLine();
            
            productos[i] = id + "," + nombre + "," + categoria;
        }
        
        try (FileWriter writer = new FileWriter(archivoProductos)) {
            for (String producto : productos) {
                writer.write(producto + "\n");
            }
            System.out.println("\nProductos guardados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar los productos: " + e.getMessage());
            return;
        }
        
        System.out.println("\n=== Lectura del archivo ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(archivoProductos))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        
        System.out.println("\n 'datos'");
        File[] archivos = carpeta.listFiles();
        if (archivos != null && archivos.length > 0) {
            for (File archivo : archivos) {
                if (archivo.isFile()) {
                    System.out.println(archivo.getName());
                }
            }
        } else {
            System.out.println("No hay archivos en la carpeta.");
        }
        
        scanner.close();
    }
}

