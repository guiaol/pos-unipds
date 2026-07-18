package mx.florinda.modelo;

import mx.florinda.modelo.isento.ItemCardapioIsento;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Cardapio {

    private ItemCardapio[] itens;

    public Cardapio(String nomeArquivo) throws IOException {

        Path arquivo = Path.of(nomeArquivo);
        String conteudoArquivo = Files.readString(arquivo);
        String[] linhasArquivo = conteudoArquivo.split("\n");
        itens = new ItemCardapio[linhasArquivo.length];

        for (int i = 0; i < linhasArquivo.length; i++) {
            String linha = linhasArquivo[i];

            if (nomeArquivo.endsWith(".csv")) {
                String[] partes = linha.split(";");

                long id = Long.parseLong(partes[0]);
                String nome = partes[1];
                String descricao = partes[2];
                double preco = Double.parseDouble(partes[3]);

                CategoriaCardapio categoria = CategoriaCardapio.valueOf(partes[4]);

                ItemCardapio item;

                boolean impostoIsento = Boolean.parseBoolean(partes[7]);

                if(impostoIsento) {
                    item = new ItemCardapioIsento(id, nome, descricao, preco, categoria);
                } else {
                    item = new ItemCardapio(id, nome, descricao, preco, categoria);
                }

                boolean emPromocao = Boolean.parseBoolean(partes[5]);

                if (emPromocao) {
                    double precoComDesconto = Double.parseDouble(partes[6]);
                    item.setPrecoComDesconto(precoComDesconto);
                }

                itens[i] = item;

            } else if (nomeArquivo.endsWith(".json")) {

                linha = linha.replace("{", "");
                linha = linha.replace("}", "");
                linha = linha.replace("[", "");
                linha = linha.replace("]", "");
                linha = linha.replace("\"", "");

                String[] partes = linha.split(",");

                String parteId = partes[0];
                String[] propriedadeEValorId = parteId.split(":");
                String valorId = propriedadeEValorId[1].trim();
                long id = Long.parseLong(valorId);

                String parteNome = partes[1];
                String[] propriedadeEValorNome = parteNome.split(":");
                String nome = propriedadeEValorNome[1].trim();

                String parteDescricao = partes[2];
                String[] propriedadeEValorDescricao = parteDescricao.split(":");
                String descricao = propriedadeEValorDescricao[1].trim();

                String partePreco = partes[3];
                String[] propriedadeEValorPreco = partePreco.split(":");
                String valorPreco = propriedadeEValorPreco[1].trim();
                double preco = Double.parseDouble(valorPreco);

                String parteCategoria = partes[4];
                String[] propriedadeEValorCategoria = parteCategoria.split(":");
                String valorCategoria = propriedadeEValorCategoria[1].trim();
                CategoriaCardapio categoria = CategoriaCardapio.valueOf(valorCategoria);

                ItemCardapio item;

                String parteImpostoIsento = partes[7];
                String[] propriedadeEValorImpostoIsento = parteImpostoIsento.split(":");
                String valorImpostoIsento = propriedadeEValorImpostoIsento[1].trim();
                boolean impostoIsento = Boolean.parseBoolean(valorImpostoIsento);

                if (impostoIsento) {
                    item = new ItemCardapioIsento(id, nome, descricao, preco, categoria);
                } else {
                    item = new ItemCardapio(id, nome, descricao, preco, categoria);
                }

                String parteEmPromocao = partes[5];
                String[] propriedadeEValorEmPromocao = parteEmPromocao.split(":");
                String valorEmPromocao = propriedadeEValorEmPromocao[1].trim();
                boolean emPromocao = Boolean.parseBoolean(valorEmPromocao);

                if (emPromocao) {
                    String partePrecoDesconto = partes[6];
                    String[] propriedadeEValorPrecoDesconto = partePrecoDesconto.split(":");
                    String valorPrecoDesconto = propriedadeEValorPrecoDesconto[1].trim();
                    double precoDesconto = Double.parseDouble(valorPrecoDesconto);
                    item.setPrecoComDesconto(precoDesconto);
                }
                itens[i] = item;

            } else {
                IO.println("Arquivo com extensão de arquivo inválida: " + nomeArquivo);
            }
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

