# Resumen U1 — Gestión de procesos

Ideas clave a partir del material del profesor y de la Tarea 01.

## Proceso vs programa
- Un **programa** es el código; un **proceso** es una instancia en ejecución con su propio espacio de memoria, PID y recursos.
- En Java se crean procesos externos con `ProcessBuilder` (recomendado) o `Runtime.exec`.

## ProcessBuilder
```java
ProcessBuilder pb = new ProcessBuilder("java", "-cp", classpath, "paquete.Clase");
Process p = pb.start();
```
- Permite configurar directorio de trabajo, variables de entorno y redirecciones.
- `pb.redirectErrorStream(true)` mezcla stderr en stdout (útil para depurar).

## Comunicación padre ↔ hijo
| Dirección | API |
|-----------|-----|
| Padre → hijo (stdin del hijo) | `proceso.getOutputStream()` |
| Hijo → padre (stdout del hijo) | `proceso.getInputStream()` |
| Errores del hijo | `proceso.getErrorStream()` |

Patrón habitual:
1. Arrancar el hijo.
2. Escribir datos y **cerrar** el stream de entrada del hijo (o hacer `flush`).
3. Leer la salida hasta EOF.
4. `waitFor()` / comprobar código de salida.

## Tuberías (pipes) entre procesos
Encadenar salida de un proceso a la entrada de otro (como `DIR | FINDSTR`):
- Leer línea a línea del proceso 1 y escribir en el stdin del proceso 2.
- Cerrar el writer del proceso 2 para que termine de leer.
- Esperar ambos con `waitFor()`.

## Códigos de salida
- `System.exit(n)` en el hijo; el padre obtiene `n` con `waitFor()`.
- Convención: `0` = OK; valores distintos = errores o categorías (sin argumentos, no numérico, etc.).

## Relación con Tarea 01
- `Lector` / `Escritor`: el padre pide un número, lo envía por stdin al hijo; el hijo imprime los 10 siguientes.
- `Tuberia`: simula un pipe `CMD DIR` → `FINDSTR gradle`.
