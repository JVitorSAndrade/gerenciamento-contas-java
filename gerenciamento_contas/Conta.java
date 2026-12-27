package gerenciamento_contas;

public class Conta {

    private final String numero;
    private final String titular;
    private double saldo;

    public Conta(String numero, String titular, double saldo) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("-> Error: Número da conta invalido!");
        }

        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("-> Error: Titular da conta invalido!");
        }

        if (saldo < 0) {
            throw new IllegalArgumentException("-> Error: Saldo inicial não pode ser negativo");
        }

        numero = numero.trim();
        titular = titular.trim();

        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumero() {
        return this.numero;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("-> Error: Valor do deposito menor que ou igual zero!");

        }
        this.saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("-> Error: Valor de saque menor ou igual zero!");

        }

        if (valor > saldo) {
            return false;
        }

        this.saldo -= valor;
        return true;
    }
}
