package mx.florinda.leitor;

public class FabricaLeitorItensCardapio {

    public LeitorItensCardapio criaLeitor(String nomeArquivo) {
        if (nomeArquivo.endsWith(".csv")) {
            return new LeitorItensCardapioCSV();
        } else if (nomeArquivo.endsWith(".json")) {
            return new LeitorItensCardapioJSON();
        }

        return null;
    }
}