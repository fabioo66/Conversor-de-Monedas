# Currency Converter 
This is a simple currency converter application that allows users to convert amounts between different currencies using real-time exchange rates.

## Features
- Convert amounts between various currencies.
- Fetch real-time exchange rates from a reliable API.
- User-friendly command-line interface.
- Error handling for invalid inputs and network issues.

## Requirements
- JDK 17 or higher
- Internet connection (to fetch real-time exchange rates from ExchangeRate-API)

## Setup
1. Clone the repository:
   ```bash
   git clone https://github.com/fabioo66/Conversor-de-Monedas
   ```
2. Navigate to the project directory:
   ```bash
   cd Conversor-de-Monedas
   ```
3. Compile the Java files:
   ```bash
   javac src/*.java
   ```
4. Run the application:
   ```bash
   java -cp src Converter
   ```

## Usage
1. Run the application and you will see a menu with conversion options:
   - USD to Argentine Peso (ARS)
   - ARS to USD
   - USD to Brazilian Real (BRL)
   - BRL to USD
   - USD to Colombian Peso (COP)
   - COP to USD
2. Select an option (1-6) or choose 7 to exit.
3. Enter the amount you want to convert.
4. The application will display the converted amount based on the latest exchange rates from ExchangeRate-API.

## Supported Currencies
- USD (United States Dollar)
- ARS (Argentine Peso)
- BRL (Brazilian Real)
- COP (Colombian Peso)

## API Used
This application uses the [ExchangeRate-API](https://www.exchangerate-api.com/) to fetch real-time currency exchange rates.
