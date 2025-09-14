import java.util.*;

public class TemperatureAnalytics {

    public static Map<String, Double> calcularPromedios(double[][] temps, String[] cities) {
        Map<String, Double> resultados = new LinkedHashMap<>();

        for (int i = 0; i < temps.length; i++) {
            double suma = 0;
            for (int j = 0; j < temps[i].length; j++) {
                suma += temps[i][j];
            }
            double promedio = suma / temps[i].length;
            resultados.put(cities[i], promedio);
        }

        return resultados;
    }

    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Guayaquil", "Cuenca"};
        double[][] datos = {
            {18.2, 17.9, 18.5, 18.0},
            {27.1, 27.5, 28.0, 27.4},
            {15.0, 14.8, 15.2, 14.9}
        };

        Map<String, Double> promedios = calcularPromedios(datos, ciudades);
        System.out.println("Promedios de temperaturas: " + promedios);
    }
}
