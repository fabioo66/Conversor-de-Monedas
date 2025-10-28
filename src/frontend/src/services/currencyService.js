// Este servicio se conectará con tu backend Java
// Por ahora, usamos directamente la API de ExchangeRate
// Cuando tengas el backend Java funcionando como API REST, cambiarás estas URLs

const API_KEY = 'be3680427c55437d983fea07';
const BASE_URL = `https://v6.exchangerate-api.com/v6/${API_KEY}`;

/**
 * Obtiene las tasas de conversión para una moneda base
 * @param {string} baseCurrency - Código de la moneda base (ej: USD, EUR, ARS)
 * @returns {Promise<Object>} Objeto con las tasas de conversión
 */
export const getCurrencyRates = async (baseCurrency) => {
  try {
    const response = await fetch(`${BASE_URL}/latest/${baseCurrency}`);

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }

    const data = await response.json();

    if (data.result === 'error') {
      throw new Error(data['error-type'] || 'Error al obtener tasas de cambio');
    }

    return data;
  } catch (error) {
    console.error('Error fetching currency rates:', error);
    throw error;
  }
};

/**
 * Convierte un monto de una moneda a otra
 * @param {string} fromCurrency - Moneda origen
 * @param {string} toCurrency - Moneda destino
 * @param {number} amount - Monto a convertir
 * @returns {Promise<number>} Monto convertido
 */
export const convertCurrency = async (fromCurrency, toCurrency, amount) => {
  try {
    const data = await getCurrencyRates(fromCurrency);

    const rate = data.conversion_rates[toCurrency];

    if (!rate) {
      throw new Error(`No se encontró la tasa de conversión para ${toCurrency}`);
    }

    return amount * rate;
  } catch (error) {
    console.error('Error converting currency:', error);
    throw error;
  }
};

// TODO: Cuando tengas el backend Java funcionando como API REST,
// descomenta y modifica estas funciones para usar tu backend:

/*
const JAVA_BACKEND_URL = 'http://localhost:8080/api';

export const getCurrencyRates = async (baseCurrency) => {
  try {
    const response = await fetch(`${JAVA_BACKEND_URL}/currency/${baseCurrency}`);
    const data = await response.json();
    return data;
  } catch (error) {
    console.error('Error fetching currency rates:', error);
    throw error;
  }
};

export const convertCurrency = async (fromCurrency, toCurrency, amount) => {
  try {
    const response = await fetch(
      `${JAVA_BACKEND_URL}/convert?from=${fromCurrency}&to=${toCurrency}&amount=${amount}`
    );
    const data = await response.json();
    return data.result;
  } catch (error) {
    console.error('Error converting currency:', error);
    throw error;
  }
};
*/

