# Frontend - Conversor de Monedas (React)

Este es el frontend en React para el conversor de monedas.

## 📋 Requisitos Previos

- Node.js 16.x o superior
- npm 7.x o superior

## 🚀 Instalación

1. Asegúrate de estar en la carpeta del frontend:
```bash
cd frontend
```

2. Instala las dependencias:
```bash
npm install
```

## 💻 Desarrollo

Para iniciar el servidor de desarrollo:
```bash
npm start
```

La aplicación se abrirá automáticamente en [http://localhost:3000](http://localhost:3000)

## 🏗️ Compilación para Producción

Para crear una versión optimizada para producción:
```bash
npm run build
```

Los archivos compilados estarán en la carpeta `build/`

## 🔧 Tecnologías Utilizadas

- **React 18** - Librería de UI
- **CSS3** - Estilos personalizados
- **Fetch API** - Para comunicación con el backend

## 📁 Estructura del Proyecto

```
frontend/
├── public/
│   └── index.html
├── src/
│   ├── components/
│   │   ├── CurrencyConverter.js
│   │   └── CurrencyConverter.css
│   ├── services/
│   │   └── currencyService.js
│   ├── App.js
│   ├── App.css
│   ├── index.js
│   └── index.css
├── package.json
└── README.md
```

## 🔌 Conexión con el Backend

Actualmente, el frontend se conecta directamente a la API de ExchangeRate. 

Cuando el backend Java esté funcionando como API REST (usando Spring Boot), deberás:

1. Abrir `src/services/currencyService.js`
2. Descomentar las funciones que usan `JAVA_BACKEND_URL`
3. Comentar las funciones actuales
4. Ajustar la URL del backend según corresponda

## ✨ Características

- ✅ Conversión en tiempo real
- ✅ Más de 160 monedas soportadas
- ✅ Interfaz moderna y responsive
- ✅ Validación de datos
- ✅ Manejo de errores
- ✅ Diseño atractivo con gradientes
{
  "name": "conversor-monedas-frontend",
  "version": "1.0.0",
  "private": true,
  "description": "Frontend React para el conversor de monedas",
  "dependencies": {
    "react": "^18.2.0",
    "react-dom": "^18.2.0",
    "react-scripts": "5.0.1",
    "axios": "^1.6.0"
  },
  "scripts": {
    "start": "react-scripts start",
    "build": "react-scripts build",
    "test": "react-scripts test",
    "eject": "react-scripts eject"
  },
  "eslintConfig": {
    "extends": [
      "react-app"
    ]
  },
  "browserslist": {
    "production": [
      ">0.2%",
      "not dead",
      "not op_mini all"
    ],
    "development": [
      "last 1 chrome version",
      "last 1 firefox version",
      "last 1 safari version"
    ]
  }
}

