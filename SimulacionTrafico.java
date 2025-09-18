import java.util.Random;

public class SimulacionTrafico {
 
    // ======================
    // Datos del estudio real
    // ======================

// Tiempos observados cuando había un policía de tránsito (en segundos)
    static double[] tiemposPolicia = {45.27, 18.63, 29.82, 18.48};
// Número de autos que pasaron en esos mismos intervalos
    static int[] autosPolicia = {22, 14, 13, 16};

// Datos observados con semáforo
    static double tiempoVerdeSemaforo = 23.91;          // duracion de luz verde
    static double tiempoRojoSemaforo = 25.02;          // duracion de luz roja
    static int minAutosVerde = 12;                    // Min de autos cruzados
    static int maxAutosVerde = 16;                   //  Max de autos cruzados 

    public static void main(String[] args) {
        System.out.println("=== SIMULACIÓN DE TRÁFICO ===\n");

        // ----------------------------
        // Caso 1: Policía de tránsito
        // ----------------------------

        System.out.println("Caso 1: Con Policía de tránsito");

        // Recorre los arreglos y muestra cada intervalo con su tiempo y número de autos.
        
        for (int i = 0; i < tiemposPolicia.length; i++) {
            System.out.printf("Intervalo %d -> Tiempo: %.2f seg | Autos: %d\n",
                    i + 1, tiemposPolicia[i], autosPolicia[i]);
        }

        // Calculamos el promedio de autos que pasaron con el policía
        double promedioAutosPolicia = promedio(autosPolicia);
        System.out.printf("Promedio de autos con policía: %.2f\n\n", promedioAutosPolicia);



        // ----------------------------
        // Caso 2: Semáforo
        // ----------------------------

        System.out.println("Caso 2: Con Semáforo");

        // Usamos un generador de números aleatorios para simular cuántos autos pasan
        Random rand = new Random();

         // Simulamos 4 ciclos de semáforo (verde a rojo)
        for (int i = 1; i <= 4; i++) { 

             // Generamos un número aleatorio entre minAutosVerde y maxAutosVerde
            int autosVerde = rand.nextInt(maxAutosVerde - minAutosVerde + 1) + minAutosVerde;

             // Mostramos los resultados de cada ciclo
            System.out.printf("Ciclo %d -> Verde: %.2f seg (%d autos) | Rojo: %.2f seg (0 autos)\n",
                    i, tiempoVerdeSemaforo, autosVerde, tiempoRojoSemaforo);
        }
    }

    public static double promedio(int[] datos) {
        double suma = 0;
        for (int d : datos) {
            suma += d;
        }
        return suma / datos.length;
    }
}

