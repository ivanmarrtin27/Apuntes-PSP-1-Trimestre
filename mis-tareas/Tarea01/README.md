# Tarea 01 — Comunicación entre procesos

**Alumno:** Iván Martín Molina  
**Nota:** 6,50  
**Estado:** correcciones del profesor incorporadas (ver `feedback-profesor/comentarios-tareas-anteriores.md`)

## Enunciado (resumen)
Practicar creación de procesos en Java y comunicación mediante flujos (stdin/stdout) y tuberías.

## Contenido
- `Lector` / `Escritor` — el padre envía un número (`Entrada.entero()` + JitPack); el hijo muestra los 10 siguientes.
- `Tuberia` — encadena `DIR` con `FINDSTR gradle` (`redirectOutput`/`redirectError` INHERIT, `checkError`).
- `ES` — utilidad propia de lectura (sustituida en `Lector` por la clase `Entrada` del aula).

## Cómo ejecutar
Proyecto Gradle. Compilar y ejecutar las clases `org.example.Lector` o `org.example.Tuberia`.
