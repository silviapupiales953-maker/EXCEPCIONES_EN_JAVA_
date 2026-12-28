/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;

public class TryCatchFinally {

    public void leerArchivo() throws FileNotFoundException, IOException {
        File archivo = new File("D:\\prueba\\texto.txt");
        FileReader lector = new FileReader(archivo);
        BufferedReader memoria = new BufferedReader(lector);
        
        String linea = memoria.readLine();
        System.out.println("Contenido del archivo: " + linea);
        memoria.close();
    }

    public void ejecutarLecturaSegura() {
        try {
            // 1. Intenta realizar la tarea riesgosa
            leerArchivo();
            
        } catch (FileNotFoundException ex) {
            // 2. Se activa solo si el archivo no existe en esa ruta
            JOptionPane.showMessageDialog(null, "No se encontró el archivo. Verifica la ruta.");
            
        } catch (IOException e) {
            // 3. Se activa si ocurre otro problema al leer el texto
            JOptionPane.showMessageDialog(null, "Ocurrió un problema al leer el archivo.");
            
        } finally {
            // 4. Se ejecuta SIEMPRE (haya funcionado o haya fallado)
            System.out.println("Proceso de lectura finalizado.");
        }

        // Gracias al try-catch, el programa NO se bloquea y llega hasta aquí
        System.out.println("El programa sigue funcionando con normalidad.");
    }
}