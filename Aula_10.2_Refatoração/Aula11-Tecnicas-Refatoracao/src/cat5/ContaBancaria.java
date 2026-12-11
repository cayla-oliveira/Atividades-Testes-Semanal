package cat5;

public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void retirada(double quantia) {
        if (quantia > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para realizar a retirada.");
        }
        saldo -= quantia;
    }

    public double getSaldo() {
        return saldo;
    }
}