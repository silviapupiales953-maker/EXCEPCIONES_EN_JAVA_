/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class ConceptoExcepciones {

    public void ejecutarDivision() {
        int numero1 = 10;
        int numero2 = 0;

        System.out.println("Iniciando cálculo...");

        // Aquí ocurre el fallo inesperado (ArithmeticException)
        // El programa se detendrá justo en esta línea:
        int resultado = numero1 / numero2;

        // Esta línea nunca se llegará a ejecutar
        System.out.println("El resultado es: " + resultado);
    }
}