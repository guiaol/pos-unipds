    package mx.florinda.leitor;

import mx.florinda.modelo.ItemCardapio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public abstract class LeitorItensCardapioBase implements LeitorItensCardapio {

    private String nomeArquivo;

    public LeitorItensCardapioBase(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    @Override
    public ItemCardapio[] processaArquivo(String nomeArquivo) throws IOException {
        Path arquivo = Path.of(nomeArquivo);
        String conteudoArquivo = Files.readString(arquivo);
        String[] linhasArquivo = conteudoArquivo.split("\n");
        ItemCardapio[] items = new ItemCardapio[linhasArquivo.length - 1];
        for (int i = 1; i < linhasArquivo.length; i++) {
            String linha = linhasArquivo[i];

            // Chama o método abstrato que será implementado pelas classes filhas
            ItemCardapio item = processaLinha(linha);
            items[i-1] = item;
        }
        return items;
    }


    // Método abstrato: a "lacuna" a ser preenchida pelas classes filhas
    protected abstract ItemCardapio processaLinha(String linha);

}
