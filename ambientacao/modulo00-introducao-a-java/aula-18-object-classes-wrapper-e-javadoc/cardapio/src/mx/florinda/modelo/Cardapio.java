package mx.florinda.modelo;

import mx.florinda.leitor.FabricaLeitorItensCardapio;
import mx.florinda.leitor.LeitorItensCardapio;
import mx.florinda.modelo.isento.ItemCardapioIsento;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Cardapio {

    private ItemCardapio[] itens;

    public Cardapio(String nomeArquivo) throws IOException {
        FabricaLeitorItensCardapio fabricaLeitor = new FabricaLeitorItensCardapio();
        LeitorItensCardapio leitor = fabricaLeitor.criaLeitor(nomeArquivo);

        if (leitor != null) {
            // Usa a interface para processar o arquivo, sem saber o  tipo concreto
            this.itens = leitor.processaArquivo(nomeArquivo);
        } else {
            //  Trata o caso de extensão inválida
            IO.println("A extensão do arquivo é inválida: " + nomeArquivo);
            this.itens = new ItemCardapio[0];
        }
    }

    public double obtemSomaDosPrecos() {
        double totalDePrecos = 0.0;
        for (ItemCardapio item : itens) {
            totalDePrecos += item.preco;
        }
        return totalDePrecos;
    }

    public int obtemTotalDeItensEmPromocao() {
        int totalItensEmPromocao = 0;
        for (ItemCardapio item : itens) {
            if (item.isEmPromocao()) {
                totalItensEmPromocao++;
            }
        }
        return totalItensEmPromocao;
    }

    public double obtemPrimeiroPrecoMaiorQueLimite(double precoLimite) {
        double precoMaiorQueLimite = -1.0;
        for (ItemCardapio item : itens) {
            if (item.preco > precoLimite) {
                precoMaiorQueLimite = item.preco;
                break;
            }
        }
        return precoMaiorQueLimite;
    }

    public ItemCardapio[] getItens() {
        return itens;
    }

    public void setItens(ItemCardapio[] itens) {
        this.itens = itens;
    }
}

