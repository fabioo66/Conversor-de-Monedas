package backend.service;

import backend.api.ExchangeRateApi;
import backend.model.Currency;

public class CurrencyService {

    private final ExchangeRateApi exchangeRateApi;

    public CurrencyService() {
        this.exchangeRateApi = new ExchangeRateApi();
    }

    public Currency getCurrencyRates(String baseCurrency) {
        validateCurrencyCode(baseCurrency);
        return exchangeRateApi.getCurrency(baseCurrency.toUpperCase());
    }

    public double convertCurrency(String fromCurrency, String toCurrency, double amount) {
        validateCurrencyCode(fromCurrency);
        validateCurrencyCode(toCurrency);
        validateAmount(amount);

        Currency currencyData = exchangeRateApi.getCurrency(fromCurrency.toUpperCase());

        Double conversionRate = currencyData.conversion_rates().get(toCurrency.toUpperCase());

        if (conversionRate == null) {
            throw new IllegalArgumentException("No se encontró la tasa de conversión para: " + toCurrency);
        }

        return amount * conversionRate;
    }

    public boolean isCurrencySupported(String baseCurrency, String targetCurrency) {
        try {
            Currency currencyData = exchangeRateApi.getCurrency(baseCurrency.toUpperCase());
            return currencyData.conversion_rates().containsKey(targetCurrency.toUpperCase());
        } catch (Exception e) {
            return false;
        }
    }

    private void validateCurrencyCode(String currencyCode) {
        if (currencyCode == null || currencyCode.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de moneda no puede estar vacío");
        }
        if (currencyCode.length() != 3) {
            throw new IllegalArgumentException("El código de moneda debe tener 3 caracteres (ej: USD, EUR, ARS)");
        }
    }

    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
    }
}
