
package pe.edu.unsch.aplicacion;

import pe.edu.unsch.aplicacion.puertos.CuentaUseCase;
import pe.edu.unsch.aplicacion.puertos.MovimientoRepository;
import pe.edu.unsch.dominio.CuentaBancaria;

import java.math.BigDecimal;

public class CuentaService implements CuentaUseCase {

    private CuentaBancaria cuenta;
    private final MovimientoRepository repository;

    public CuentaService(MovimientoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void registrarCuenta(String titular, BigDecimal saldoInicial) {

        if (cuenta != null) {
            throw new IllegalStateException(
                    "Ya existe una cuenta activa"
            );
        }

        cuenta = new CuentaBancaria(titular, saldoInicial);

        repository.guardar(
                "Cuenta creada | Titular: " + titular +
                        " | Saldo inicial: S/ " + saldoInicial
        );
    }

    @Override
    public void depositar(BigDecimal monto) {

        verificarCuenta();

        cuenta.depositar(monto);

        repository.guardar(
                "Titular: " + cuenta.getTitular() +
                        " | Deposito: S/ " + monto +
                        " | Saldo actual: S/ " + cuenta.getSaldo()
        );
    }

    @Override
    public void retirar(BigDecimal monto) {

        verificarCuenta();

        cuenta.retirar(monto);

        repository.guardar(
                "Titular: " + cuenta.getTitular() +
                        " | Retiro: S/ " + monto +
                        " | Saldo actual: S/ " + cuenta.getSaldo()
        );
    }

    @Override
    public BigDecimal consultarSaldo() {

        verificarCuenta();

        return cuenta.getSaldo();
    }

    @Override
    public String consultarTitular() {

        verificarCuenta();

        return cuenta.getTitular();
    }

    private void verificarCuenta() {

        if (cuenta == null) {
            throw new IllegalStateException(
                    "Primero debe registrar una cuenta"
            );
        }
    }
}
