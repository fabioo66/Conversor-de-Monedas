import React, { useState } from 'react';
import './CurrencyConverter.css';
import { convertCurrency } from '../services/currencyService';

function CurrencyConverter({ currencies }) {
  const [fromCurrency, setFromCurrency] = useState('USD');
  const [toCurrency, setToCurrency] = useState('ARS');
  const [amount, setAmount] = useState('100');
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const handleConvert = async (e) => {
    e.preventDefault();

    if (!amount || parseFloat(amount) <= 0) {
      setError('Por favor ingresa un monto válido mayor a 0');
      return;
    }

    try {
      setLoading(true);
      setError(null);

      const convertedAmount = await convertCurrency(
        fromCurrency,
        toCurrency,
        parseFloat(amount)
      );

      setResult(convertedAmount);
    } catch (err) {
      setError('Error al realizar la conversión. Intenta nuevamente.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleSwap = () => {
    setFromCurrency(toCurrency);
    setToCurrency(fromCurrency);
    setResult(null);
  };

  return (
    <div className="currency-converter">
      <form onSubmit={handleConvert} className="converter-form">
        <div className="input-group">
          <label htmlFor="amount">Cantidad</label>
          <input
            type="number"
            id="amount"
            value={amount}
            onChange={(e) => setAmount(e.target.value)}
            placeholder="Ingresa el monto"
            step="0.01"
            min="0"
          />
        </div>

        <div className="currency-selectors">
          <div className="input-group">
            <label htmlFor="fromCurrency">De</label>
            <select
              id="fromCurrency"
              value={fromCurrency}
              onChange={(e) => setFromCurrency(e.target.value)}
            >
              {currencies.map((currency) => (
                <option key={currency} value={currency}>
                  {currency}
                </option>
              ))}
            </select>
          </div>

          <button
            type="button"
            onClick={handleSwap}
            className="swap-button"
            title="Intercambiar monedas"
          >
            ⇄
          </button>

          <div className="input-group">
            <label htmlFor="toCurrency">A</label>
            <select
              id="toCurrency"
              value={toCurrency}
              onChange={(e) => setToCurrency(e.target.value)}
            >
              {currencies.map((currency) => (
                <option key={currency} value={currency}>
                  {currency}
                </option>
              ))}
            </select>
          </div>
        </div>

        <button type="submit" className="convert-button" disabled={loading}>
          {loading ? 'Convirtiendo...' : '💱 Convertir'}
        </button>
      </form>

      {error && (
        <div className="error-message">
          ⚠️ {error}
        </div>
      )}

      {result !== null && !error && (
        <div className="result">
          <div className="result-amount">
            <span className="from-amount">
              {parseFloat(amount).toLocaleString('es-AR', {
                minimumFractionDigits: 2,
                maximumFractionDigits: 2
              })} {fromCurrency}
            </span>
            <span className="equals">=</span>
            <span className="to-amount">
              {result.toLocaleString('es-AR', {
                minimumFractionDigits: 2,
                maximumFractionDigits: 2
              })} {toCurrency}
            </span>
          </div>
          <div className="exchange-rate">
            1 {fromCurrency} = {(result / parseFloat(amount)).toFixed(6)} {toCurrency}
          </div>
        </div>
      )}
    </div>
  );
}

export default CurrencyConverter;

