package gerenciamento_contas;

import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;

public class ArquivoContas {

    public void salvarContas(ArrayList<Conta> contas) throws IOException {

        ArrayList<String> linhas = new ArrayList<>();

        for (Conta conta : contas) {
            linhas.add(conta.getNumero() + ";" + conta.getTitular() + ";" + conta.getSaldo());
        }

        Files.write(Path.of("gerenciamento_contas", "contas.txt"), linhas);
    }

    public ArrayList<Conta> carregarContas() throws IOException {
        ArrayList<Conta> contasRecuperadas = new ArrayList<>();

        Path caminho = Path.of("gerenciamento_contas", "contas.txt");

        if (!Files.exists(caminho)) {
            return contasRecuperadas;
        }

        List<String> linhas = Files.readAllLines(caminho);

        for (String linha : linhas) {
            String[] dados = linha.split(";");

            String numero = dados[0];
            String titular = dados[1];
            double saldo = Double.parseDouble(dados[2]);

            contasRecuperadas.add(new Conta(numero, titular, saldo));
        }
        return contasRecuperadas;
    }
}