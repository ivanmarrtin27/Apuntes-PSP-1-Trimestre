# Tarea 02 — Comunicación entre procesos II

**Alumno:** Iván Martín Molina  
**Nota:** 8,75  
**Estado:** correcciones del profesor incorporadas (ver `feedback-profesor/comentarios-tareas-anteriores.md`)

## Enunciado (resumen)
Ampliar la comunicación entre procesos: argumentos, códigos de salida y pipes bidireccionales.

## Contenido
- `Visualizador` / `EjecutaVisualizador` — argumentos + exit code (valida repeticiones no numéricas y negativas).
- `ValidarArgumentos` / `EjecutaValidaArgumentos` — clasificación por código de salida.
- `TransformatorTxt` / `LectorTxt` — mayúsculas vía pipe.
- `Aleatorios` / `GeneraAleatorios` — aleatorio 0–10 por cada línea; al `fin` cierra stdin + `waitFor()`; trata `null` y rango.

## Cómo ejecutar
Proyecto Gradle. Lanzar las clases `Ejecuta*` del paquete correspondiente.
