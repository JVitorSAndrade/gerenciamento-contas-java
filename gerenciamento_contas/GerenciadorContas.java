package gerenciamento_contas;

import java.util.ArrayList;

public class GerenciadorContas {

    private final ArrayList<Conta> contas = new ArrayList<>();

    public void cadastrarConta(String numero, String titular, double saldo) {
        Conta novaConta = new Conta(numero, titular, saldo);

        for (Conta conta : contas) {
            if (conta.getNumero().equals(novaConta.getNumero())) {
                throw new IllegalArgumentException("-> Error: Numero já cadastrado!");
            }
        }

        contas.add(novaConta);
    }

    public Conta buscarContaPorNumero(String numero) {
        if (numero == null || numero.isBlank()) {
            return null;
        }
        numero = numero.trim();

        for (Conta conta : contas) {
            if (conta.getNumero().equals(numero)) {
                return conta;

            }
        }
        return null;
    }

    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("\nNenhuma conta cadastrada!");
            return;
        }

        for (Conta conta : contas) {
            System.out.println("\nNumero: " + conta.getNumero());
            System.out.println("Titular: " + conta.getTitular());
            System.out.println("Saldo: " + conta.getSaldo());
        }
    }

    public void depositar(String numero, double valor) {
        Conta contaDeposito = buscarContaPorNumero(numero);

        if (contaDeposito == null) {
            throw new IllegalArgumentException("-> Error: Conta inexistente!");
        }

        contaDeposito.depositar(valor);
    }

    public boolean sacar(String numero, double valor) {
        Conta contaSaque = buscarContaPorNumero(numero);

        if (contaSaque == null) {
            throw new IllegalArgumentException("-> Error: Conta inexistente!");
        }

        return contaSaque.sacar(valor);
    }

    public ArrayList<Conta> getContas() {
        return new ArrayList<>(contas);
    }
}