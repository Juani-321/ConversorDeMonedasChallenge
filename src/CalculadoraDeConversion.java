import java.util.Map;

public class CalculadoraDeConversion {
    public void realizarConversion(double monto, String monedaDestino, Map<String, Double> tasas) {
        // Buscamos la tasa de la moneda destino en el mapa
        Double tasaDeConversion = tasas.get(monedaDestino);

        if (tasaDeConversion == null) {
            System.out.println("No se encontró la tasa de cambio para " + monedaDestino);
        } else {
            // Calculamos el resultado
            double resultado = monto * tasaDeConversion;
            System.out.printf("**************************************************\n");
            System.out.printf("El valor %.2f equivale a %.2f %s\n", monto, resultado, monedaDestino);
            System.out.printf("**************************************************\n\n");
        }
    }
}
