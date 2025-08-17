import com.google.gson.JsonObject;
import java.util.Scanner;

public class ConversorMonedas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String apiKey = "86ad2d5c3eaec842229fa6ec";
        String monedaBase = "USD";

        ApiService apiService = new ApiService(apiKey, monedaBase);

        String[] monedas = {"PYG", "COP", "BRL", "ARS"};

        try {
            JsonObject conversionRates = apiService.obtenerTasas();
            boolean continuar = true;

            while (continuar) {
                System.out.println("\n=== Conversor de Monedas (Base: " + monedaBase + ") ===");
                for (int i = 0; i < monedas.length; i++) {
                    System.out.println((i + 1) + ". " + monedas[i]);
                }

                System.out.print("Elige una opción de moneda destino (1-" + monedas.length + "): ");
                int opcion = scanner.nextInt();

                if (opcion < 1 || opcion > monedas.length) {
                    System.out.println("Opción inválida.");
                    continue;
                }

                String destino = monedas[opcion - 1];
                double tasaDestino = conversionRates.get(destino).getAsDouble();

                System.out.print("Ingresa el monto en " + monedaBase + " a convertir: ");
                double monto = scanner.nextDouble();

                double convertido = Conversor.convertir(monto, tasaDestino);
                System.out.println("\nResultado: "
                        + String.format("%.2f", monto) + " " + monedaBase
                        + " = " + String.format("%.2f", convertido) + " " + destino);

                System.out.print("\n¿Quieres convertir otro monto? (S/N): ");
                String respuesta = scanner.next().toUpperCase();
                if (!respuesta.equals("S")) {
                    continuar = false;
                    System.out.println("¡Gracias por usar el conversor!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error al conectar con la API: " + e.getMessage());
        }
    }
}

