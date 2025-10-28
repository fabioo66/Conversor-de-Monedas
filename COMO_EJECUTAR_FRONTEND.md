# 🚀 Cómo Ejecutar el Frontend React

## ✅ Requisitos Previos

Necesitas tener instalado **Node.js** en tu computadora.

### Verificar si tienes Node.js instalado

Abre una terminal (cmd o PowerShell) y ejecuta:
```bash
node --version
```

Si ves un número de versión (ej: v18.17.0), **ya lo tienes instalado** ✅  
Si da error, **necesitas instalarlo** ⬇️

### Instalar Node.js

1. Ve a: https://nodejs.org/
2. Descarga la versión **LTS** (Long Term Support)
3. Ejecuta el instalador
4. Acepta todo por defecto
5. Reinicia la terminal después de instalar

---

## 🎯 Pasos para Ejecutar el Frontend

### 1. Abre una terminal en la carpeta del proyecto

```bash
cd C:\Users\Fabio\Desktop\Conversor-de-Monedas
```

### 2. Navega a la carpeta frontend

```bash
cd src\frontend
```

### 3. Instala las dependencias (solo la primera vez)

```bash
npm install
```

Este comando descargará todas las librerías necesarias (React, etc.). Puede tomar 1-2 minutos.

### 4. Inicia el servidor de desarrollo

```bash
npm start
```

### 5. ¡Listo! 🎉

- Se abrirá automáticamente en tu navegador: `http://localhost:3000`
- Si no se abre automáticamente, abre tu navegador y ve a esa dirección
- Verás el conversor de monedas funcionando

---

## 🛑 Detener el Servidor

Para detener el servidor de desarrollo:
- Presiona `Ctrl + C` en la terminal
- Confirma con `S` (Sí) si te pregunta

---

## 🔧 Comandos Disponibles

| Comando | Descripción |
|---------|-------------|
| `npm start` | Inicia el servidor de desarrollo |
| `npm run build` | Crea una versión optimizada para producción |
| `npm test` | Ejecuta los tests (si los hay) |

---

## 📚 Más Información

Para más detalles sobre el proyecto, consulta:
- `README.md` en la carpeta frontend
- `ESTRUCTURA.md` en la raíz del proyecto

