package backend.controller;

import backend.model.Currency;
import backend.service.CurrencyService;

public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController() {
        this.currencyService = new CurrencyService();
    }

    public Currency getCurrencyRates(String baseCurrency) {
        try {
            return currencyService.getCurrencyRates(baseCurrency);
        } catch (IllegalArgumentException e) {
            System.err.println("Error de validación: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Error al obtener tasas de conversión: " + e.getMessage());
            throw new RuntimeException("No se pudieron obtener las tasas de conversión", e);
        }
    }

    public double convertCurrency(String fromCurrency, String toCurrency, double amount) {
        try {
            return currencyService.convertCurrency(fromCurrency, toCurrency, amount);
        } catch (IllegalArgumentException e) {
            System.err.println("Error de validación: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Error al convertir moneda: " + e.getMessage());
            throw new RuntimeException("No se pudo realizar la conversión", e);
        }
    }

    public boolean isCurrencySupported(String baseCurrency, String targetCurrency) {
        return currencyService.isCurrencySupported(baseCurrency, targetCurrency);
    }
}
