import React, { useState, useEffect } from 'react';
import './App.css';
import CurrencyConverter from './components/CurrencyConverter';
import { getCurrencyRates } from './services/currencyService';

function App() {
  const [currencies, setCurrencies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    // Cargar las monedas disponibles al iniciar la aplicación
    const loadCurrencies = async () => {
      try {
        setLoading(true);
        // Obtenemos las tasas desde USD para tener todas las monedas disponibles
        const data = await getCurrencyRates('USD');
        const currencyList = Object.keys(data.conversion_rates).sort();
        setCurrencies(currencyList);
        setError(null);
      } catch (err) {
        setError('Error al cargar las monedas disponibles');
        console.error(err);
      } finally {
        setLoading(false);
      }
    };

    loadCurrencies();
  }, []);

  return (
    <div className="App">
      <header className="App-header">
        <h1>💱 Conversor de Monedas</h1>
        <p>Conversiones en tiempo real</p>
      </header>

      <main className="App-main">
        {loading ? (
          <div className="loading">Cargando monedas disponibles...</div>
        ) : error ? (
          <div className="error">{error}</div>
        ) : (
          <CurrencyConverter currencies={currencies} />
        )}
      </main>

      <footer className="App-footer">
        <p>Powered by ExchangeRate-API</p>
      </footer>
    </div>
  );
}

export default App;

