# Estructura del Proyecto - Conversor de Monedas

Este proyecto sigue el patrón **MVC (Model-View-Controller)** separando claramente las responsabilidades entre **Backend (Java)** y **Frontend (React)**.

## 📁 Organización de Carpetas

```
Conversor-de-Monedas/
│
├── src/                        # Código fuente del proyecto
│   │
│   ├── backend/                # Backend del proyecto (Java)
│   │   ├── model/              # Modelos de datos
│   │   │   └── Currency.java  # Record que representa moneda y tasas de conversión
│   │   │
│   │   ├── service/            # Servicios de lógica de negocio
│   │   │   └── CurrencyService.java  # Lógica de conversión y validaciones
│   │   │
│   │   ├── controller/         # Controladores
│   │   │   └── CurrencyController.java # Intermediario entre frontend y service
│   │   │
│   │   └── api/                # Comunicación con APIs externas
│   │       └── ExchangeRateApi.java  # Cliente HTTP para ExchangeRate-API
│   │
│   ├── frontend/               # Frontend del proyecto (React)
│   │   ├── public/
│   │   │   └── index.html      # HTML principal
│   │   │
│   │   ├── src/
│   │   │   ├── components/     # Componentes React
│   │   │   │   ├── CurrencyConverter.js  # Componente del conversor
│   │   │   │   └── CurrencyConverter.css # Estilos del componente
│   │   │   │
│   │   │   ├── services/       # Servicios de comunicación
│   │   │   │   └── currencyService.js    # Funciones para consultar API
│   │   │   │
│   │   │   ├── App.js          # Componente raíz
│   │   │   ├── App.css         # Estilos de App
│   │   │   ├── index.js        # Punto de entrada de React
│   │   │   └── index.css       # Estilos globales
│   │   │
│   │   ├── package.json        # Dependencias de Node.js
│   │   ├── .gitignore         # Ignorar node_modules y build
│   │   └── README.md          # Documentación del frontend
│   │
│   └── Main.java               # Clase para probar el backend
│
├── out/                        # Archivos compilados Java (.class)
├── .idea/                      # Configuración de IntelliJ IDEA
├── .git/                       # Repositorio Git
├── .gitignore                  # Archivos a ignorar en Git
├── README.md                   # Documentación principal del proyecto
├── ESTRUCTURA.md               # Este archivo
├── COMO_EJECUTAR_FRONTEND.md   # Guía para ejecutar React
└── Conversor-de-Monedas.iml    # Archivo de configuración del módulo
```

## 🔧 Funcionamiento del Modelo MVC

### Backend (Java)

**MODEL** (`src/backend/model/`)
- Contiene las clases de datos (Records/POJOs)
- `Currency.java`: Record que representa la estructura de datos de la API
- Almacena: moneda base, tasas de conversión, timestamps

**SERVICE** (`src/backend/service/`)
- Contiene toda la lógica de negocio
- `CurrencyService.java`: 
  - Validaciones de códigos de moneda
  - Validaciones de montos
  - Cálculos de conversión
  - Verificación de monedas soportadas

**CONTROLLER** (`src/backend/controller/`)
- Intermediario entre frontend y service
- `CurrencyController.java`:
  - Invoca métodos del Service
  - Maneja errores y excepciones
  - Formatea respuestas
  - (Futuro: Expondrá endpoints REST con Spring Boot)

**API** (`src/backend/api/`)
- Comunicación con APIs externas
- `ExchangeRateApi.java`: 
  - Realiza peticiones HTTP a ExchangeRate-API
  - Usa HttpClient de Java
  - Parsea JSON con Gson

### Frontend (React)

**COMPONENTS** (`src/frontend/src/components/`)
- Componentes reutilizables de la UI
- `CurrencyConverter.js`: 
  - Select para moneda origen
  - Input para monto
  - Select para moneda destino
  - Botón de conversión
  - Botón de intercambio (swap)
  - Display del resultado
- Usa React Hooks: `useState`, `useEffect`

**SERVICES** (`src/frontend/src/services/`)
- Lógica de comunicación con backend/API
- `currencyService.js`:
  - `getCurrencyRates()` - Obtiene todas las tasas para una moneda
  - `convertCurrency()` - Convierte un monto entre dos monedas
  - (Futuro: Se conectará al backend Java)

**APP** (`src/frontend/src/`)
- `App.js`: Componente raíz de la aplicación
  - Carga monedas disponibles al iniciar
  - Maneja estados globales
  - Renderiza el layout principal
- `index.js`: Punto de entrada que monta React en el DOM

**STYLES** (`.css`)
- Estilos modernos con gradientes
- Diseño responsive
- Animaciones y transiciones

## 🔄 Flujo de Datos

### Arquitectura Actual (Frontend → API Directa)

Actualmente el frontend React se conecta **directamente** a ExchangeRate-API:

```
1. Usuario (ingresa datos en React)
      ↓
2. CurrencyConverter.js (componente)
      ↓
3. currencyService.js (hace fetch)
      ↓
4. ExchangeRate-API (responde con datos)
      ↓
5. currencyService.js (procesa respuesta)
      ↓
6. CurrencyConverter.js (actualiza estado)
      ↓
7. UI se actualiza (muestra resultado)
```

### Arquitectura Futura (Frontend → Backend Java → API)

Cuando implementes el backend Java como API REST con Spring Boot:

```
1. Usuario (ingresa datos en React)
      ↓
2. CurrencyConverter.js (componente)
      ↓
3. currencyService.js (hace fetch al backend Java)
      ↓
4. CurrencyController.java (recibe HTTP request)
      ↓
5. CurrencyService.java (valida y procesa)
      ↓
6. ExchangeRateApi.java (consulta API externa)
      ↓
7. Currency.java (modelo de datos)
      ↓
8. CurrencyService.java (calcula conversión)
      ↓
9. CurrencyController.java (devuelve HTTP response)
      ↓
10. currencyService.js (procesa respuesta)
      ↓
11. CurrencyConverter.js (actualiza estado)
      ↓
12. UI se actualiza (muestra resultado)
```

## 📝 Estado Actual del Proyecto

✅ **Completado:**
- ✅ Backend Java con patrón MVC
  - ✅ Model (Currency.java)
  - ✅ Service (CurrencyService.java)
  - ✅ Controller (CurrencyController.java)
  - ✅ API (ExchangeRateApi.java)
- ✅ Frontend React funcional
  - ✅ Componente CurrencyConverter
  - ✅ Servicios de comunicación
  - ✅ Diseño responsive y moderno
  - ✅ Validaciones

⚠️ **Pendiente:**
- ⚠️ Convertir backend Java en API REST con Spring Boot
- ⚠️ Agregar endpoints HTTP (GET/POST)
- ⚠️ Configurar CORS para aceptar peticiones desde React
- ⚠️ Conectar frontend React con backend Java

## 🚀 Próximos Pasos para Conectar Frontend con Backend

### 1. Instalar Node.js
Descarga e instala desde: https://nodejs.org/ (versión LTS)

### 2. Instalar dependencias del frontend
```bash
cd src\frontend
npm install
```

### 3. Ejecutar el frontend React
```bash
npm start
```
Se abrirá en http://localhost:3000

## 🛠️ Tecnologías Utilizadas

**Backend:**
- ☕ Java 17+
- 🌐 HttpClient (para peticiones HTTP)
- 📦 Gson 2.10.1 (para parsing JSON)
- 🔮 (Futuro: Spring Boot para API REST)

**Frontend:**
- ⚛️ React 18
- 🎨 CSS3 (con gradientes y animaciones)
- 🌐 Fetch API (para peticiones HTTP)
- 📦 npm (gestor de paquetes)
