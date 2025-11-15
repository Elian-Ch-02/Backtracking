
package mochila;

import java.util.Scanner;
import mochila.Backtracking.Solucion;

/**
 * 
 * @author Elian 
 */
public class Mochila {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lectura de la cantidad de objetos
        System.out.print("Cantidad de objetos: ");
        int n = sc.nextInt();
        int[] pesos = new int[n];
        int[] valores = new int[n];

        // Lectura de pesos y valores de cada objeto
        System.out.println("Ingresa peso y valor de cada objeto (uno por línea):");
        for (int i = 0; i < n; i++) {
            pesos[i] = sc.nextInt();
            valores[i] = sc.nextInt();
        }

        // Lectura de la capacidad de la mochila
        System.out.print("Capacidad de la mochila: ");
        int capacidad = sc.nextInt();

        // Validación básica de inputs (mejora: evitar negativos)
        if (n <= 0 || capacidad < 0) {
            System.out.println("Error: Valores inválidos.");
            sc.close();
            return;
        }

        // Inicializamos el objeto para almacenar la mejor solución (evita globals)
        Solucion mejorSolucion = new Solucion();

        // Llamamos al método de backtracking
        Backtracking.metodo(0, 0, 0, pesos, valores, capacidad, "", mejorSolucion);

        // Mostramos el resultado
        System.out.println("=== Resultado optimo ===");
        System.out.println("Valor maximo: " + mejorSolucion.maxValor);
        System.out.println("Objetos incluidos: " + mejorSolucion.mejorCombinacion.trim());
        System.out.println("(Los numeros son los indices de los objetos empezando en 0)");
       

        sc.close();
    }
}
