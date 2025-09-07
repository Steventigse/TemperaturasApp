import java.util.*;

public class RegistroTemperaturasInteractivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int DIAS = 7;
        String[] dias = {"Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};

        System.out.print("¿Cuántas ciudades? ");
        int C = sc.nextInt();
        System.out.print("¿Cuántas semanas? ");
        int S = sc.nextInt();
        sc.nextLine(); // limpiar salto

        String[] ciudades = new String[C];
        for (int c = 0; c < C; c++) {
            System.out.print("Nombre de la ciudad " + (c+1) + ": ");
            ciudades[c] = sc.nextLine().trim();
            if (ciudades[c].isEmpty()) { ciudades[c] = "Ciudad_" + (c+1); }
        }

        double[][][] temp = new double[C][S][DIAS];

        System.out.println("\nIngrese temperaturas en °C (use punto decimal, ej. 13.5):");
        for (int c = 0; c < C; c++) {
            for (int s = 0; s < S; s++) {
                System.out.println("\n" + ciudades[c] + " - Semana " + (s+1));
                for (int d = 0; d < DIAS; d++) {
                    System.out.printf("  %s: ", dias[d]);
                    while (!sc.hasNextDouble()) {
                        System.out.print("  Valor inválido, intente de nuevo: ");
                        sc.next();
                    }
                    temp[c][s][d] = sc.nextDouble();
                }
            }
        }

        System.out.println("\nPromedio (°C) con min/max por semana\n");
        System.out.printf("%-12s %-8s %-10s %-10s %-10s%n", "Ciudad","Semana","Promedio","Mín","Máx");

        for (int c = 0; c < C; c++) {
            for (int s = 0; s < S; s++) {
                double suma = 0, min = Double.POSITIVE_INFINITY, max = Double.NEGATIVE_INFINITY;
                for (int d = 0; d < DIAS; d++) {
                    double t = temp[c][s][d];
                    suma += t;
                    if (t < min) min = t;
                    if (t > max) max = t;
                }
                double prom = suma / DIAS;
                System.out.printf("%-12s %-8d %-10.1f %-10.1f %-10.1f%n",
                                  ciudades[c], (s + 1), prom, min, max);
            }
        }
        sc.close();
    }
}
