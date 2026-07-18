package mx.florinda.leitor;

import com.google.gson.Gson;
import mx.florinda.modelo.ItemCardapio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LeitorItensCardapioGSON implements LeitorItensCardapio {

    private final String nomeArquivo;

    public LeitorItensCardapioGSON(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    @Override
    public ItemCardapio[] processaArquivo(String nomeArquivo) throws IOException {
        try {
            // Lê todo o conteúdo do arquivo para uma única String
            String conteudoArquivo = Files.readString(Path.of(nomeArquivo));

            // Instancia a biblioteca Gson
            Gson gson = new Gson();

            // Usa Gson para converter a String JSON em um array de ItemCardapio
            // O segundo parâmetro informa à biblioteca o tipo de destino da conversão
            return gson.fromJson(conteudoArquivo, ItemCardapio[].class);

            // captura IOException (checked) e relança como RuntimeException (unchecked)
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
