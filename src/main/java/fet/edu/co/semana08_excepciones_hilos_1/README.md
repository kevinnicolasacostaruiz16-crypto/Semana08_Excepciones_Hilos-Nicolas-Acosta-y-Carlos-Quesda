# Semana08_Excepciones_Hilos

Este proyecto demuestra el uso de **excepciones personalizadas** y **hilos sincronizados** en Java.

##  Flujo del programa
1. Se crea una cuenta bancaria con saldo inicial.
2. Se lanzan 3 hilos (cajeros), cada uno intentando retirar un monto.
3. Se imprime en consola cada intento de retiro y el saldo final.

##  Excepción personalizada
- `SaldoInsuficienteException` se lanza cuando un cajero intenta retirar más dinero del disponible.

##  Sincronización
- Los métodos `depositar` y `retirar` están marcados como `synchronized`.
- Esto asegura que **solo un hilo acceda al saldo a la vez**, evitando inconsistencias.

### Ejemplo con sincronización:

Cajero 1: Retiro de 50  Saldo actual: 50 Cajero 2: Retiro de 30  Saldo actual: 20 Cajero 3: Saldo insuficiente. Intento de retirar: 40  Saldo actual: 20 Saldo final en la cuenta: 20

### Ejemplo sin sincronización:
Si se quita `synchronized`, varios hilos pueden leer el mismo saldo antes de actualizarlo, causando resultados incorrectos:

Cajero 1: Retiro de 50  Saldo actual: 50 Cajero 2: Retiro de 30  Saldo actual: 20 Cajero 3: Retiro de 40  Saldo actual: -20  Saldo final en la cuenta: -20

## Conclusión
La sincronización evita que múltiples hilos modifiquen el saldo al mismo tiempo, garantizando **consistencia y seguridad** en las operaciones bancarias.
