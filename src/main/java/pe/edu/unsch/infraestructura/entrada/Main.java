
package pe.edu.unsch.infraestructura.entrada;

import pe.edu.unsch.aplicacion.CuentaService;
import pe.edu.unsch.aplicacion.puertos.CuentaUseCase;
import pe.edu.unsch.aplicacion.puertos.MovimientoRepository;
import pe.edu.unsch.infraestructura.salida.MemoriaMovimientoRepository;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Configuración de dependencias
        MovimientoRepository repository =
                new MemoriaMovimientoRepository();

        CuentaUseCase servicio =
                new CuentaService(repository);

        int opcion;

        do {
            System.out.println("\n===== SISTEMA BANCARIO =====");
            System.out.println("1. Registrar cuenta");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Consultar saldo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {

                    case 1:
                        System.out.print("Ingrese el titular: ");
                        String titular = scanner.nextLine();

                        System.out.print("Ingrese el saldo inicial: ");
                        BigDecimal saldoInicial =
                                new BigDecimal(scanner.nextLine());

                        servicio.registrarCuenta(titular, saldoInicial);

                        System.out.println("Cuenta registrada correctamente.");
                        break;

                    case 2:
                        System.out.print("Ingrese el monto a depositar: ");
                        BigDecimal deposito =
                                new BigDecimal(scanner.nextLine());

                        servicio.depositar(deposito);

                        System.out.println("Depósito exitoso.");
                        break;

                    case 3:
                        System.out.print("Ingrese el monto a retirar: ");
                        BigDecimal retiro =
                                new BigDecimal(scanner.nextLine());

                        servicio.retirar(retiro);

                        System.out.println("Retiro exitoso.");
                        break;

                    case 4:
                        System.out.println("Titular: " +
                                servicio.consultarTitular());

                        System.out.println("Saldo actual: S/ " +
                                servicio.consultarSaldo());
                        break;

                    case 5:
                        System.out.println("Gracias por utilizar el sistema bancario.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");

                opcion = 0;

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());

                opcion = 0;
            }

        } while (opcion != 5);

        scanner.close();
    }
}
