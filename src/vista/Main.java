/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.io.IOException;
import java.util.Scanner;
import modelo.ConceptoExcepciones;
import modelo.DeclaracionExcepciones;
import modelo.JerarquiaExcepciones;
import modelo.TryCatchFinally;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        System.out.println("=== PRUEBA DE EXCEPCIONES EN JAVA ===");
        System.out.println("1. Concepto: Fallo inesperado (División entre cero)");
        System.out.println("2. Jerarquía: Fallo no verificado en arreglo");
        System.out.println("3. Declaración con 'throws': Leer archivo");
        System.out.println("4. Protección con 'try-catch' y 'finally'");
        System.out.print("Elige el número del ejemplo que deseas probar: ");
        
        opcion = entrada.nextInt();
        System.out.println("-------------------------------------");

        switch (opcion) {
            case 1:
                ConceptoExcepciones ej1 = new ConceptoExcepciones();
                ej1.ejecutarDivision();
                break;

            case 2:
                JerarquiaExcepciones ej2 = new JerarquiaExcepciones();
                ej2.falloNoVerificado();
                break;

            case 3:
                DeclaracionExcepciones ej3 = new DeclaracionExcepciones();
                try {
                    ej3.leerArchivo2();
                } catch (IOException ex) {
                    System.out.println("El aviso llegó hasta el Main: No se encontró el archivo.");
                }
                break;

            case 4:
                TryCatchFinally ej4 = new TryCatchFinally();
                ej4.ejecutarLecturaSegura();
                break;

            default:
                System.out.println("Opción no válida.");
        }
        
        entrada.close();
    }
}
