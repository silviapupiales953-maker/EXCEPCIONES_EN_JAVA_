/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class DeclaracionExcepciones {

    // Método 1: Avisa que puede ocurrir un fallo, pero no lo resuelve aquí
    public void leerArchivo() throws FileNotFoundException {
        File archivo = new File("D:\\prueba\\texto.txt");
        FileReader lector = new FileReader(archivo);
        System.out.println("Archivo abierto correctamente.");
    }

    // Método 2: Al llamar al Método 1, recibe el aviso y decide volver a pasarlo
    public void leerArchivo2() throws IOException {
        leerArchivo();
    }
}
