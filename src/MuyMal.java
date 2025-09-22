import java.util.Scanner;

public class MuyMal {
    public static void main(String[] args) throws Exception {
        // ==========Variables==============
        Scanner sc = new Scanner(System.in);
        final int CONDUCTORES = 5;
        final int velocidadMax = 60;
        final float inpuesto = 2.5f;
        // ========Arrays
        String[] names = new String[CONDUCTORES];
        float[] velocidades = new float[CONDUCTORES];
        float[] multas = new float[CONDUCTORES];

        for (int i = 0; i < CONDUCTORES; i++) {
            System.out.printf("Ingresa el nombre del condutor %d: \n", (i + 1));
            names[i] = sc.nextLine();
            System.out.printf("Ingresa la velocidad del condutor %d: \n", (i + 1));
            if (sc.hasNextFloat()) {
                velocidades[i] = sc.nextFloat();
                if (velocidades[i] > velocidadMax) {
                    // Agregar multas por cada conductor
                    multas[i] = (velocidades[i] - velocidadMax) * inpuesto;
                    System.out.println("La multa fue de: $" + multas[i]);
                } else {
                    System.out.println("Felicidades!");
                }
            } else {
                System.out.println("Tipo de dato no valido");
            }

        }

        /*
         * 🌶️
         * ## Ejercicio 3 – **Multómetro™ 3000**
         * 
         * > En un universo paralelo donde los límites de velocidad son una sugerencia y
         * los radares están programados por becarios sin café, existe un sistema que:
         * >
         * 1. Pide nombre y velocidad a **5 conductores**.
         * 2. Si alguien excede los **60 km/h**, le aplica una multa.
         * 3. La multa se calcula como **(velocidad - 60) * 2.5**.
         * 4. Si no se excede, se le felicita.
         * 5. Todo esto debe ocurrir con un **bucle horroroso** y sin arrays, por
         * supuesto.
         * 
         * 📍*Pista picante:*
         * 
         * - El cast a `(int)` es como maquillarle el sueldo a fin de mes: se ve bonito,
         * pero no es real.
         * - El buffer del `Scanner` es un campo minado: no lo limpias, explota.
         * - Los nombres de las variables parecen iniciales de estudiantes reprobando
         * lógica.
         */

        sc.close();
    }
}
