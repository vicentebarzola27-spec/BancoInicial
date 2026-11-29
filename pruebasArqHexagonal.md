# Pruebas del Sistema Bancario – Arquitectura Hexagonal

## 1. Objetivo

Comprobar el correcto funcionamiento del sistema bancario desarrollado mediante Arquitectura Hexagonal, verificando las operaciones bancarias, las validaciones del dominio y el funcionamiento de los adaptadores de almacenamiento TXT y memoria.

## 2. Entorno de pruebas

- **Proyecto:** BancoInicial.
- **Lenguaje:** Java.
- **Gestor de dependencias:** Maven.
- **Entorno de desarrollo:** IntelliJ IDEA.
- **Arquitectura:** Hexagonal (Puertos y Adaptadores).
- **Almacenamientos utilizados:** Archivo TXT y memoria.

## 3. Matriz de pruebas

| Código | Prueba | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|
| P01 | Registrar una cuenta con saldo inicial de S/ 1000. | Cuenta registrada correctamente. | Se registró la cuenta sin errores. | Aprobada |
| P02 | Depositar S/ 500. | El saldo aumenta a S/ 1500. | Depósito exitoso y saldo actualizado. | Aprobada |
| P03 | Retirar S/ 200. | El saldo disminuye a S/ 1300. | Retiro exitoso y saldo actualizado. | Aprobada |
| P04 | Intentar retirar S/ 2000. | La operación debe rechazarse por fondos insuficientes. | El sistema mostró el mensaje "Fondos insuficientes". | Aprobada |
| P05 | Intentar depositar -S/ 10. | La operación debe rechazarse por monto inválido. | El sistema mostró el mensaje "El monto debe ser mayor que cero". | Aprobada |
| P06 | Guardar movimientos mediante el adaptador TXT. | Los movimientos deben registrarse en movimientos.txt. | Se registraron la creación de cuenta, el depósito y el retiro con fecha y hora. | Aprobada |
| P07 | Guardar movimientos mediante el adaptador de memoria. | Los movimientos deben almacenarse en una lista durante la ejecución. | El sistema funcionó correctamente utilizando MemoriaMovimientoRepository. | Aprobada |
| P08 | Cambiar entre los adaptadores TXT y memoria. | El cambio debe realizarse sin modificar el dominio ni los casos de uso. | Ambas configuraciones compilaron correctamente sin modificar CuentaService ni CuentaBancaria. | Aprobada |

## 4. Resultados obtenidos

Durante las pruebas de las operaciones bancarias se comprobó que el sistema permite registrar cuentas, realizar depósitos y efectuar retiros correctamente. También se verificó que las operaciones inválidas son rechazadas sin alterar el saldo disponible.

El resultado final de las operaciones válidas fue:

- Saldo inicial: S/ 1000.
- Depósito: S/ 500.
- Retiro: S/ 200.
- Saldo final: **S/ 1300**.

En las pruebas de almacenamiento se comprobó que el adaptador TXT registra los movimientos en el archivo `movimientos.txt`, mientras que el adaptador de memoria permite almacenarlos temporalmente mediante una lista.

Finalmente, se verificó que es posible cambiar entre ambas implementaciones modificando la configuración de `Main`, sin alterar las reglas del dominio ni la lógica de los casos de uso.

## 5. Conclusión

Las pruebas realizadas permitieron comprobar que el sistema bancario funciona correctamente y cumple con los objetivos de la Arquitectura Hexagonal. La separación entre puertos y adaptadores facilita cambiar los mecanismos de almacenamiento sin modificar la lógica principal del sistema. De esta manera, el proyecto queda preparado para incorporar nuevas implementaciones de almacenamiento en el futuro.