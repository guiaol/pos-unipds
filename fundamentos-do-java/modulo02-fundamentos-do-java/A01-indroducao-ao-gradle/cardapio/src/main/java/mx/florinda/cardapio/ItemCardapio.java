package mx.florinda.cardapio;

import java.math.BigDecimal;

public record ItemCardapio(
        Long id,
        String nome,
        String descricao,
        ItemCardapio.CategoriaCardapio categoria,
        BigDecimal preco,
        BigDecimal precocomDesconto) {

    public enum CategoriaCardapio {
        ENTRADAS,
        PRATOS_PRINCIPAIS,
        BEBIDAS,
        SOBREMESA;
    }
}
