package mx.florinda.leitor;

import mx.florinda.modelo.ItemCardapio;

import java.io.IOException;

public interface LeitorItensCardapio {

    // Define um contrato: toda classe que implementar esta interface
    // DEVE fornecer uma implementação para este método.
    // Métodos em interfaces são public e abstract por padrão.
    ItemCardapio[] processaArquivo(String nomeArquivo) throws IOException;

    static LeitorItensCardapio criaLeitor(String nomeArquivo) {

        if (nomeArquivo.endsWith(".csv")) {
            return new LeitorItensCardapioCSV(nomeArquivo);
        } else if (nomeArquivo.endsWith(".json")) {
            return new LeitorItensCardapioGSON(nomeArquivo);
        }

        // Em vez de retornar null, lança uma exceção indicando o erro.
        throw new IllegalArgumentException("Extensão do arquivo é inválida: " + nomeArquivo);
    }
}