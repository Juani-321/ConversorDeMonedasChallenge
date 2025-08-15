import java.util.InputMismatchException;
import java.util.Scanner;

public class PrincipalMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsultaApi consultaApi = new ConsultaApi();
        CalculadoraDeConversion calculadora = new CalculadoraDeConversion();

        System.out.println("**************************************************");
        System.out.println("Bienvenido/a al Conversor de Monedas");
        System.out.println("**************************************************");

        while (true) {
            mostrarMenu();
            try {
                int opcion = scanner.nextInt();
                if (opcion == 9) {
                    System.out.println("Gracias por usar el conversor. ¡Hasta luego!");
                    break;
                }

                if (opcion < 1 || opcion > 8) {
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
                    continue;
                }

                System.out.print("Ingrese el valor que desea convertir: ");
                double monto = scanner.nextDouble();

                // Definimos las monedas según la opción
                String monedaOrigen = obtenerMonedaOrigen(opcion);
                String monedaDestino = obtenerMonedaDestino(opcion);

                // Obtenemos todas las tasas de cambio para la moneda de origen
                ApiResponse respuesta = consultaApi.buscarTasasDeCambio(monedaOrigen);

                // Realizamos el cálculo
                calculadora.realizarConversion(monto, monedaDestino, respuesta.conversion_rates());

            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
                scanner.next(); // Limpiar el buffer del scanner
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
                System.out.println("Finalizando la aplicación.");
                break;
            }
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("Elija una opción de conversión:");
        System.out.println("1) Dólar => Peso Argentino");
        System.out.println("2) Peso Argentino => Dólar");
        System.out.println("3) Dólar => Real Brasileño");
        System.out.println("4) Real Brasileño => Dólar");
        System.out.println("5) Dólar => Peso Colombiano");
        System.out.println("6) Peso Colombiano => Dólar");
        System.out.println("7) Dólar => Peso Mexicano");
        System.out.println("8) Peso Mexicano => Dólar");
        System.out.println("9) Salir");
        System.out.print("Opción: ");
    }

    private static String obtenerMonedaOrigen(int opcion) {
        return switch (opcion) {
            case 1, 3, 5, 7 -> "USD";
            case 2 -> "ARS";
            case 4 -> "BRL";
            case 6 -> "COP";
            case 8 -> "MXN";
            default -> "";
        };
    }

    private static String obtenerMonedaDestino(int opcion) {
        return switch (opcion) {
            case 1 -> "ARS";
            case 2, 4, 6, 8 -> "USD";
            case 3 -> "BRL";
            case 5 -> "COP";
            case 7 -> "MXN";
            default -> "";
        };
    }
}
