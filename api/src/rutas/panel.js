// Página web de solo lectura que muestra el contenido de las tablas de PostgreSQL.
// Sirve para revisar los datos guardados sin instalar un cliente de base de datos.
const express = require('express');
const { manejarAsync } = require('../errores');

// Tablas que se muestran. La columna contrasena_hash nunca se muestra.
const TABLAS = [
  { nombre: 'usuarios', titulo: 'Usuarios' },
  { nombre: 'levantamientos', titulo: 'Levantamientos' },
  { nombre: 'componentes', titulo: 'Componentes' },
  { nombre: 'catalogo_componentes', titulo: 'Catálogo de componentes' },
];
const COLUMNAS_OCULTAS = ['contrasena_hash'];

// Columnas que guardan fechas en milisegundos y se muestran como fecha legible.
const COLUMNAS_DE_FECHA = ['creado_en', 'actualizado_en', 'aprobado_en'];

function escaparHtml(texto) {
  return String(texto)
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/"/g, '&quot;');
}

function formatearValor(columna, valor) {
  if (valor === null || valor === undefined) return '<span class="vacio">—</span>';
  if (COLUMNAS_DE_FECHA.includes(columna)) {
    const fecha = new Date(Number(valor)).toLocaleString('es-CL', { timeZone: 'America/Santiago' });
    return escaparHtml(fecha);
  }
  return escaparHtml(valor);
}

function tablaHtml(titulo, filas) {
  if (filas.length === 0) {
    return `<section><h2>${titulo} <span class="total">0 filas</span></h2><p class="vacio">Sin datos</p></section>`;
  }
  // La columna id va siempre primero; el resto mantiene el orden de la tabla.
  const columnas = Object.keys(filas[0])
    .filter((columna) => !COLUMNAS_OCULTAS.includes(columna))
    .sort((columnaA, columnaB) => Number(columnaB === 'id') - Number(columnaA === 'id'));
  const encabezado = columnas.map((columna) => `<th>${escaparHtml(columna)}</th>`).join('');
  const cuerpo = filas.map((fila) => `<tr>${columnas
    .map((columna) => `<td>${formatearValor(columna, fila[columna])}</td>`).join('')}</tr>`).join('');

  return `<section>
    <h2>${titulo} <span class="total">${filas.length} filas</span></h2>
    <div class="desplazable"><table><thead><tr>${encabezado}</tr></thead><tbody>${cuerpo}</tbody></table></div>
  </section>`;
}

function paginaHtml(secciones) {
  return `<!doctype html>
<html lang="es">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Rack - Pro · Base de datos</title>
  <style>
    body { margin: 0; font-family: system-ui, sans-serif; background: #F3F5F7; color: #1B2A30; }
    header { background: #0B3C49; color: #fff; padding: 20px 16px; }
    header h1 { margin: 0; font-size: 22px; }
    header p { margin: 6px 0 0; opacity: .8; font-size: 13px; }
    main { max-width: 1200px; margin: 0 auto; padding: 16px; }
    section { background: #fff; border: 1px solid #D5DDE3; border-radius: 10px; padding: 14px; margin-bottom: 16px; }
    h2 { margin: 0 0 10px; font-size: 17px; color: #0B3C49; }
    .total { font-size: 12px; font-weight: normal; color: #5F6E76; margin-left: 6px; }
    .desplazable { overflow-x: auto; }
    table { border-collapse: collapse; width: 100%; font-size: 13px; }
    th { background: #0E6B78; color: #fff; text-align: left; padding: 8px; white-space: nowrap; }
    td { padding: 7px 8px; border-bottom: 1px solid #D5DDE3; white-space: nowrap; }
    tr:nth-child(even) td { background: #F3F5F7; }
    .vacio { color: #5F6E76; }
  </style>
</head>
<body>
  <header>
    <h1>Rack - Pro · Base de datos PostgreSQL</h1>
    <p>Contenido actual de las tablas (solo lectura). Las contraseñas no se muestran.</p>
  </header>
  <main>${secciones}</main>
</body>
</html>`;
}

function crearRutasPanel(baseDeDatos) {
  const rutas = express.Router();

  // GET /panel → página HTML con todas las tablas y sus filas.
  rutas.get('/', manejarAsync(async (peticion, respuesta) => {
    const secciones = [];
    for (const { nombre, titulo } of TABLAS) {
      const { rows } = await baseDeDatos.query(`SELECT * FROM ${nombre} ORDER BY id`);
      secciones.push(tablaHtml(titulo, rows));
    }
    respuesta.type('html').send(paginaHtml(secciones.join('')));
  }));

  return rutas;
}

module.exports = { crearRutasPanel };
