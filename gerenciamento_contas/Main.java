package gerenciamento_contas;

import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        GerenciadorContas gerenciadorContas = new GerenciadorContas();
        ArquivoContas arquivoContas = new ArquivoContas();

        // carregar contas
        try {
            ArrayList<Conta> contasCarregadas = arquivoContas.carregarContas();

            if (contasCarregadas.isEmpty()) {
                // lista vazia => criar contas
                // conta 1
                try {
                    gerenciadorContas.cadastrarConta("010", "Vitor", 300);

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                // conta 2
                try {
                    gerenciadorContas.cadastrarConta("020", "Karol", 320);

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                // Conta 3
                try {
                    gerenciadorContas.cadastrarConta("030", "Carlos", 340);

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }

            } else {
                for (Conta conta : contasCarregadas) {
                    gerenciadorContas.cadastrarConta(conta.getNumero(), conta.getTitular(), conta.getSaldo());
                }
            }

            gerenciadorContas.depositar("010", 50);

            gerenciadorContas.listarContas();

            arquivoContas.salvarContas(gerenciadorContas.getContas());

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}