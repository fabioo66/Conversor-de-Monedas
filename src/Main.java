import backend.controller.CurrencyController;
import backend.model.Currency;

public class Main {
    public static void main(String[] args) {

        CurrencyController controller = new CurrencyController();

        System.out.println("=== PRUEBAS DEL CONVERSOR DE MONEDAS ===\n");

        // PRUEBA 1: Convertir USD a ARS
        System.out.println("--- Prueba 1: Convertir 100 USD a ARS ---");
        try {
            double resultado = controller.convertCurrency("USD", "ARS", 100);
            System.out.println("100 USD = " + String.format("%.2f", resultado) + " ARS");
            System.out.println("✓ Prueba exitosa\n");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage() + "\n");
        }

        // PRUEBA 2: Convertir EUR a USD
        System.out.println("--- Prueba 2: Convertir 50 EUR a USD ---");
        try {
            double resultado = controller.convertCurrency("EUR", "USD", 50);
            System.out.println("50 EUR = " + String.format("%.2f", resultado) + " USD");
            System.out.println("✓ Prueba exitosa\n");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage() + "\n");
        }

        // PRUEBA 3: Obtener todas las tasas de cambio para USD
        System.out.println("--- Prueba 3: Obtener tasas de cambio para USD ---");
        try {
            Currency currencyData = controller.getCurrencyRates("USD");
            System.out.println("Moneda base: " + currencyData.base_code());
            System.out.println("Última actualización: " + currencyData.time_next_update_utc());
            System.out.println("\nAlgunas tasas de conversión:");
            System.out.println("  USD → ARS: " + currencyData.conversion_rates().get("ARS"));
            System.out.println("  USD → EUR: " + currencyData.conversion_rates().get("EUR"));
            System.out.println("  USD → BRL: " + currencyData.conversion_rates().get("BRL"));
            System.out.println("  USD → MXN: " + currencyData.conversion_rates().get("MXN"));
            System.out.println("✓ Prueba exitosa\n");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage() + "\n");
        }

        // PRUEBA 4: Verificar si una moneda está soportada
        System.out.println("--- Prueba 4: Verificar monedas soportadas ---");
        boolean soportada1 = controller.isCurrencySupported("USD", "ARS");
        boolean soportada2 = controller.isCurrencySupported("USD", "XYZ");
        System.out.println("¿USD → ARS soportado? " + (soportada1 ? "✓ Sí" : "✗ No"));
        System.out.println("¿USD → XYZ soportado? " + (soportada2 ? "✓ Sí" : "✗ No") + "\n");

        // PRUEBA 5: Manejar error con código de moneda inválido
        System.out.println("--- Prueba 5: Probar código de moneda inválido ---");
        try {
            double resultado = controller.convertCurrency("INVALID", "USD", 100);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage() + "\n");
        }

        // PRUEBA 6: Manejar error con monto negativo
        System.out.println("--- Prueba 6: Probar monto negativo ---");
        try {
            double resultado = controller.convertCurrency("USD", "EUR", -50);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage() + "\n");
        }

        // PRUEBA 7: Convertir entre monedas latinoamericanas
        System.out.println("--- Prueba 7: Convertir 1000 ARS a BRL ---");
        try {
            double resultado = controller.convertCurrency("ARS", "BRL", 1000);
            System.out.println("1000 ARS = " + String.format("%.2f", resultado) + " BRL");
            System.out.println("✓ Prueba exitosa\n");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage() + "\n");
        }

        System.out.println("=== FIN DE LAS PRUEBAS ===");
    }
}

