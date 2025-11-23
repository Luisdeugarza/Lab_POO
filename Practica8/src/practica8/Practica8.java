/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
/**
 *
 * @author luise
 */
public class Practica8 {
    public static void main(String[] args) {
        System.out.println("=== MINI INVENTARIO CON COLECCIONES ===\n");
        
        // A. ArrayList 
        System.out.println("  ArrayList: Exhibicion ");
        ArrayList<Producto> listaExhibicion = new ArrayList<>();
        
        
        listaExhibicion.add(new Producto(1, "Teclado", "Perifericos"));
        listaExhibicion.add(new Producto(2, "Mouse", "Perifericos"));
        listaExhibicion.add(new Producto(3, "Monitor", "Pantallas"));
        listaExhibicion.add(new Producto(4, "Cable HDMI", "Oferta"));
        
        
        for (Producto producto : listaExhibicion) {
            System.out.println(producto);
        }
        
        // B. LinkedList 
        System.out.println("\n  LinkedList: Reabastecer ");
        LinkedList<Producto> colaReabastecer = new LinkedList<>();
        
        
        colaReabastecer.addLast(new Producto(5, "Laptop", "Computo"));
        colaReabastecer.addFirst(new Producto(6, "Webcam", "Perifericos"));
        
        // Recorrer con for-each
        for (Producto producto : colaReabastecer) {
            System.out.println(producto);
        }
        
        
        System.out.println("\n  HashSet: Categorias unicas ");
        HashSet<String> categorias = new HashSet<>();
        
        
        categorias.add("Perifericos");
        categorias.add("Computo");
        categorias.add("Pantallas");
        
        categorias.add("Perifericos"); 
        categorias.add("Computo");     
        
        System.out.println(categorias);
        
        // D. HashMap
        System.out.println("\n  HashMap: Consulta por id ");
        HashMap<Integer, Producto> mapaPorId = new HashMap<>();
        
        
        for (Producto producto : listaExhibicion) {
            mapaPorId.put(producto.getId(), producto);
        }
        for (Producto producto : colaReabastecer) {
            mapaPorId.put(producto.getId(), producto);
        }
        
        Producto productoConsultado = mapaPorId.get(3);
        System.out.println("id=3 -> " + productoConsultado);
        
        
        System.out.println("\nRecorriendo HashMap (entrySet):");
        for (Map.Entry<Integer, Producto> entry : mapaPorId.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        
        // E. Iterator
        System.out.println("Iterator: eliminar categoria 'Oferta' en listaExhibicion");
        
        
        Iterator<Producto> iterator = listaExhibicion.iterator();
        while (iterator.hasNext()) {
            Producto producto = iterator.next();
            if ("Oferta".equals(producto.getCategoria())) {
                iterator.remove();
            }
        }
        
        System.out.println("Despues de eliminar:");
        for (Producto producto : listaExhibicion) {
            System.out.println(producto);
        }
        
    }
}
 
