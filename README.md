# 💱 Conversor de Monedas

Aplicación web moderna de conversión de monedas con **Backend en Java** y **Frontend en React**, que utiliza tasas de cambio en tiempo real.

## ✨ Características

- 🔄 Conversión en tiempo real de más de 160 monedas
- ⚡ Interfaz moderna y responsive con React
- 🎨 Diseño atractivo con gradientes y animaciones
### Frontend
- ⚛️ **React 18** - Librería de UI
- 🎨 **CSS3** - Estilos modernos
- 🌐 **Fetch API** - Comunicación HTTP
- 📦 **npm** - Gestor de paquetes

## 📋 Requisitos Previos

### Para el Backend (Java)
- JDK 17 o superior
- IntelliJ IDEA (recomendado) o cualquier IDE Java
- Librería Gson 2.10.1

### Para el Frontend (React)
- Node.js 16+ y npm 7+
- Navegador moderno (Chrome, Firefox, Edge, Safari)
- 🌐 Frontend React desacoplado y escalable
## 🚀 Instalación y Ejecución

### Opción 1: Solo Frontend (Recomendado para empezar)

El frontend ya funciona de forma independiente conectándose directamente a la API.

1. **Instalar Node.js**  
   Descarga desde: https://nodejs.org/ (versión LTS)

2. **Navegar a la carpeta frontend**
Aplicación web moderna de conversión de monedas con **Backend en Java** y **Frontend en React**, que utiliza tasas de cambio en tiempo real.
   cd frontend
- ☕ **Java 17+**

3. **Instalar dependencias**
- 📦 **Gson 2.10.1** - Parsing JSON
   npm install
- 🎨 Diseño atractivo con gradientes y animaciones

4. **Iniciar la aplicación**
- ⚛️ **React 18** - Librería de UI
   npm start
- 🌐 **Fetch API** - Comunicación HTTP

5. **Abrir en el navegador**  
   Se abrirá automáticamente en: http://localhost:3000

### Opción 2: Backend Java (Para probar la lógica)

1. **Abrir el proyecto en IntelliJ IDEA**

2. **Asegurar que Gson está configurado**  
   Verifica que `gson-2.10.1.jar` esté en el classpath

3. **Ejecutar Main.java**  
   Clic derecho en `src/Main.java` → Run 'Main.main()'

4. **Ver resultados en consola**  
   Se ejecutarán varias pruebas de conversión

## 📁 Estructura del Proyecto

```
Conversor-de-Monedas/
├── src/
│   ├── backend/           # Backend Java (MVC)
│   │   ├── api/          # Comunicación con API externa
│   │   ├── controller/   # Controladores
│   │   ├── model/        # Modelos de datos
│   │   └── service/      # Lógica de negocio
│   └── Main.java         # Pruebas del backend
├── frontend/             # Frontend React
│   ├── src/
│   │   ├── components/   # Componentes React
│   │   ├── services/     # Servicios de API
│   │   ├── App.js
│   │   └── index.js
│   └── package.json
├── ESTRUCTURA.md         # Documentación de arquitectura
├── COMO_EJECUTAR_FRONTEND.md  # Guía paso a paso
└── README.md            # Este archivo
```
### Para el Backend (Java)
Ver `ESTRUCTURA.md` para más detalles sobre la arquitectura.

## 💻 Uso de la Aplicación

1. **Selecciona la moneda origen** (ej: USD)
2. **Ingresa el monto** a convertir (ej: 100)
3. **Selecciona la moneda destino** (ej: ARS)
4. **Haz clic en "Convertir"**
5. **Ve el resultado** con la tasa de cambio actualizada

También puedes usar el botón **⇄** para intercambiar las monedas rápidamente.

## 🌍 Monedas Soportadas

El conversor soporta más de 160 monedas, incluyendo:

- 🇺🇸 USD - Dólar Estadounidense
- 🇦🇷 ARS - Peso Argentino
- 🇧🇷 BRL - Real Brasileño
- 🇪🇺 EUR - Euro
- 🇲🇽 MXN - Peso Mexicano
- 🇨🇴 COP - Peso Colombiano
- 🇨🇱 CLP - Peso Chileno
- 🇬🇧 GBP - Libra Esterlina
- 🇯🇵 JPY - Yen Japonés
- Y muchas más...

## 🔌 API Utilizada
2. **Navegar a la carpeta frontend**
Este proyecto utiliza [ExchangeRate-API](https://www.exchangerate-api.com/) para obtener tasas de cambio actualizadas en tiempo real.
- ☕ **Java 17+**

## 📖 Documentación Adicional

- [ESTRUCTURA.md](ESTRUCTURA.md) - Documentación de la arquitectura del proyecto
- [COMO_EJECUTAR_FRONTEND.md](COMO_EJECUTAR_FRONTEND.md) - Guía paso a paso para el frontend
- [frontend/README.md](frontend/README.md) - Documentación específica del frontend React

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## 👤 Autor

**Fabio**
- GitHub: [@fabioo66](https://github.com/fabioo66)
- Proyecto: [Conversor-de-Monedas](https://github.com/fabioo66/Conversor-de-Monedas)
