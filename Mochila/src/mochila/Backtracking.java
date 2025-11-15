/*
 * Este archivo contiene la lógica del algoritmo de backtracking para el problema de la mochila.
 * Backtracking explicado: Es un método de búsqueda que construye soluciones candidatas de forma incremental.
 * En cada paso, decide si incluir o no un objeto. Si una rama no es viable (excede peso o no mejora el valor),
 * retrocede y prueba otra opción. Explora un árbol de decisiones exhaustivamente, pero con poda para eficiencia.
 */
package mochila;

/**
 * Clase que implementa el algoritmo de backtracking para el problema de la mochila 0/1.
 * @author Elian (mejorado)
 */
public class Backtracking {

    // Clase interna para almacenar la mejor solución (evita variables estáticas globales)
    public static class Solucion {
        int maxValor = 0;
        String mejorCombinacion = "";
    }

    /**
     * 
     * Explora todas las combinaciones posibles de inclusión/exclusión de objetos.
     * 
     * @param indice Índice del objeto actual que se está evaluando.
     * @param pesoActual Peso acumulado en la mochila hasta ahora.
     * @param valorActual Valor acumulado en la mochila hasta ahora.
     * @param pesos Array con los pesos de los objetos.
     * @param valores Array con los valores de los objetos.
     * @param capacidad Capacidad máxima de la mochila.
     * @param combinacionActual String que registra los objetos incluidos (para visualización).
     * @param mejorSolucion Objeto que almacena la mejor solución encontrada.
     */
    public static void metodo(
            int indice, int pesoActual, int valorActual,
            int[] pesos, int[] valores, int capacidad,
            String combinacionActual, Solucion mejorSolucion) {

        // Caso base:sea evaluado todos los objetos (fin de la rama del árbol de decisiones)
        if (indice == pesos.length) {
            // Si esta combinación da un valor mejor, actualizamos la solución óptima
            if (valorActual > mejorSolucion.maxValor) {
                mejorSolucion.maxValor = valorActual;
                mejorSolucion.mejorCombinacion = combinacionActual;
            }
            return; // Retrocedemos (backtrack) a la llamada anterior
        }

        //  Poda (pruning) - Calculamos una estimación del valor máximo posible restante
        // Sumamos los valores de los objetos restantes (bound optimista)
        int valorRestante = 0;
        for (int i = indice; i < valores.length; i++) {
            valorRestante += valores[i];
        }
        // Si el valor actual + restante no supera el máximo conocido, no exploramos esta rama
        if (valorActual + valorRestante <= mejorSolucion.maxValor) {
            return; // Poda: Evitamos computación innecesaria
        }

        // Rama 1: NO incluir el objeto actual (siempre posible, no afecta el peso)
        // Avanzamos al siguiente objeto sin cambios en peso/valor
        metodo(indice + 1, pesoActual, valorActual, pesos, valores, capacidad, combinacionActual, mejorSolucion);

        // Rama 2: SÍ incluir el objeto actual (solo si no excede la capacidad)
        if (pesoActual + pesos[indice] <= capacidad) {
            // Actualizamos la combinación (agregamos el objeto)
            String nuevaCombinacion = combinacionActual + "Obj" + indice + " ";
            // Avanzamos recursivamente con el objeto incluido
            metodo(indice + 1, pesoActual + pesos[indice], valorActual + valores[indice],
                    pesos, valores, capacidad, nuevaCombinacion, mejorSolucion);
        }
        // Al terminar esta llamada, retrocedemos automáticamente (backtrack) y probamos otras ramas
    }
}

