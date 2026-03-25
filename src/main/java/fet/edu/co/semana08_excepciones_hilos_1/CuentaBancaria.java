package fet.edu.co.semana08_excepciones_hilos_1;

public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito de: " + monto + " | Saldo actual: " + saldo);
    }

    public synchronized void retirar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Intento de retirar: " + monto + " | Saldo actual: " + saldo);
        }
        saldo -= monto;
        System.out.println("Retiro de: " + monto + " | Saldo actual: " + saldo);
    }

    public double getSaldo() {
        return saldo;
    }
}

