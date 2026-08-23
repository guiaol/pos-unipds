package mx.florinda.leitor;

import mx.florinda.modelo.ItemCardapio;

import java.io.IOException;

public interface LeitorItensCardapio {

    // Define um contrato: toda classe que implementar esta interface
    // DEVE fornecer uma implementação para este método.
    // Métodos em interfaces são public e abstract por padrão.
    ItemCardapio[] processaArquivo(String nomeArquivo) throws IOException;

}
