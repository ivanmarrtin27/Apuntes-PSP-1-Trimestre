# Resumen U2 — Programación multihilo y comunicación II

Ideas clave a partir de los módulos del profesor (`Hilos`, `SincronizacionHilos`, `MecanismosAvanzadosSincronizacion`, `ConcurrenciaModerna`) y de la Tarea 02.

## Hilos básicos
- Un hilo comparte el heap del proceso; varios hilos pueden ejecutar código a la vez.
- Formas de crearlos:
  - Extender `Thread` y sobrescribir `run()`.
  - Implementar `Runnable` (preferible: más flexible).
  - Clases anónimas / lambdas: `new Thread(() -> { ... }).start()`.
- Métodos útiles: `start()`, `join()`, `sleep()`, `interrupt()`, `currentThread()`.

## Sincronización
Sin control, el acceso concurrente a datos compartidos provoca **condiciones de carrera**.
- `synchronized` (método o bloque) → exclusión mutua con el monitor del objeto.
- `wait()` / `notify()` / `notifyAll()` para coordinación productor-consumidor.
- Mecanismos avanzados: `Lock`/`ReentrantLock`, `Semaphore`, `CountDownLatch`, `CyclicBarrier`, colecciones concurrentes.

## Concurrencia moderna
- **ExecutorService**: pools (`fixed`, `single`, `scheduled`) en lugar de crear hilos a mano.
- **Callable + Future**: tareas que devuelven resultado; `get()`, timeouts, cancelación.
- **CompletableFuture**: encadenar (`thenApply`, `thenCombine`, `allOf`/`anyOf`), manejar errores (`exceptionally`, `handle`).

## Comunicación entre procesos (refuerzo — Tarea 02)
La Tarea 02 sigue centrada en **procesos** (no hilos), profundizando patrones del U1:

| Ejercicio | Idea |
|-----------|------|
| Visualizador | Argumentos al hijo + código de salida 0/1 |
| ValidarArgumentos | Clasificar entrada con `System.exit(1..4)` |
| TransformatorTxt | Padre ↔ hijo por pipes; hijo pasa texto a mayúsculas; `flush` obligatorio |
| Aleatorios | Mismo patrón pipe; hijo responde un aleatorio 0–10 por cada línea |

Reglas prácticas:
- Siempre `flush()` (o `PrintWriter` autoflush) al escribir al hijo.
- Cerrar el stdin del hijo o destruirlo al terminar el bucle (`fin`).
- Usar `java.class.path` en el `ProcessBuilder` para lanzar clases del mismo proyecto.
