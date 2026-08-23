package mx.florinda.cli;

import mx.florinda.modelo.Cardapio;
import mx.florinda.modelo.ItemCardapio;
import mx.florinda.modelo.Restaurante;

public class Teste {

    void main() {

        IO.println("-------");

        Restaurante restaurante = new Restaurante("Restaurante da Florinda", "Rua das Acácias, 125, Santa Efigência, Belo Horizonte, MG");
        IO.println(restaurante.toString());

        Cardapio cardapio = new Cardapio();

        restaurante.setCardapio(cardapio);

        String linha = IO.readln("Digite um id de um item de cardápio: ");
        long idSelecionado = Long.parseLong(linha);

        ItemCardapio itemSelecionado = cardapio.getItens()[((int) idSelecionado) - 1];

        IO.println("== Item do Cardápio ==");
        IO.println("Id: " + itemSelecionado.getId());
        IO.println("Nome: " + itemSelecionado.getNome());
        IO.println("Descrição: " + itemSelecionado.getDescricao());
        if (itemSelecionado.isEmPromocao()) {
            IO.println("Item em promoção! 🤑");
            double porcentagemDesconto = itemSelecionado.calculaPorcentagemDesconto();
            IO.println("Preco: de " + itemSelecionado.getPreco() + " por " + itemSelecionado.getPrecoComDesconto());
            IO.println("Porcentagem de desconto: " + porcentagemDesconto);
        } else {
            IO.println("Preco: " + itemSelecionado.getPreco());
            IO.println("Item não está em promoção");
        }
        IO.println("Categoria: " + itemSelecionado.obtemNomeCategoria());

        IO.println("-------");

        IO.println("Soma dos preços: " + cardapio.obtemSomaDosPrecos());
        IO.println("Total de itens em promoção: " + cardapio.obtemTotalDeItensEmPromocao());

        double precoLimite = 10.0;
        IO.println("O primeiro preço que é maior que " + precoLimite + ": " + cardapio.obtemPrimeiroPrecoMaiorQueLimite(precoLimite));

        IO.println("-------");

        // Imprimir todos os precos menores ou iguais ao limite
        for (ItemCardapio item : cardapio.getItens()) {
            if (item.getPreco() <= precoLimite) {
                IO.println("Preço menor que " + precoLimite + ": " + item.getPreco());
            }
        }

        IO.println("-------");

        IO.println("Imposto: " + itemSelecionado.calculaImposto());

        IO.println("-------");

        IO.println("ID: " + restaurante.getCardapio().getItens()[((int) idSelecionado) - 1].getId());

    }
}