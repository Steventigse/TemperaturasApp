public class RegistroTemperaturas {
    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Guayaquil", "Cuenca"};
        String[] dias = {"Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};
        final int SEMANAS = 2;

        // temperaturas[ciudad][semana][día]
        double[][][] temperaturas = {
            {   // Quito
                {12.5, 13.0, 12.8, 14.2, 15.0, 14.5, 13.8}, // S1
                {13.2, 12.9, 13.1, 14.0, 15.3, 14.1, 13.6}  // S2
            },
            {   // Guayaquil
                {25.1, 26.3, 27.0, 28.2, 28.6, 27.9, 26.5},
                {26.0, 26.8, 27.5, 28.0, 29.1, 28.4, 27.2}
            },
            {   // Cuenca
                {10.8, 11.2, 11.5, 12.0, 12.3, 11.9, 11.4},
                {11.0, 11.3, 11.7, 12.1, 12.5, 12.0, 11.6}
            }
        };

        // Salida con promedio, min y max por ciudad/semana
        System.out.println("Promedio (°C) con min/max por semana\n");
        System.out.printf("%-12s %-8s %-10s %-10s %-10s%n", "Ciudad","Semana","Promedio","Mín","Máx");

        for (int c = 0; c < ciudades.length; c++) {
            for (int s = 0; s < SEMANAS; s++) {
                double suma = 0, min = Double.POSITIVE_INFINITY, max = Double.NEGATIVE_INFINITY;
                for (int d = 0; d < dias.length; d++) {
                    double t = temperaturas[c][s][d];
                    suma += t;
                    if (t < min) min = t;
                    if (t > max) max = t;
                }
                double prom = suma / dias.length;
                System.out.printf("%-12s %-8d %-10.1f %-10.1f %-10.1f%n",
                                  ciudades[c], (s + 1), prom, min, max);
            }
        }
    }
}

