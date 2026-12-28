/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

/**
 *
 * @author Dell
 */
public class JerarquiaExcepciones {

    // 1. EXCEPCIÓN NO VERIFICADA (RuntimeException)
    // Java te deja ejecutar esto aunque haya un error de lógica
    public void falloNoVerificado() {
        int[] numeros = {10, 20, 30};
        // Error: el arreglo solo tiene posiciones 0, 1 y 2. La posición 5 no existe.
        System.out.println(numeros[5]); 
    }

    // 2. EXCEPCIÓN VERIFICADA (IOException / FileNotFoundException)
    // Java NO te deja ejecutar esto si no pones 'throws' o 'try-catch'
    public void falloVerificado() throws FileNotFoundException {
        File archivo = new File("C:\\carpeta_falsa\\documento.txt");
        FileReader lector = new FileReader(archivo);
    }
}