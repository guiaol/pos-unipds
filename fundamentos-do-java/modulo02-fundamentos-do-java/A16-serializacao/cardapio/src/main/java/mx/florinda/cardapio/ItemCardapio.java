package mx.florinda.cardapio;

import java.io.Serializable;
import java.math.BigDecimal;

public record ItemCardapio(
        Long id,
        String nome,
        String descricao,
        ItemCardapio.CategoriaCardapio categoria,
        BigDecimal preco,
        BigDecimal precocomDesconto) implements Serializable {

    public ItemCardapio alterarPreco(BigDecimal novoPreco) {
        return new ItemCardapio(
                id,
                nome,
                descricao,
                categoria,
                novoPreco,
                precocomDesconto);
    }

    public enum CategoriaCardapio {
        ENTRADAS,
        PRATOS_PRINCIPAIS,
        BEBIDAS,
        SOBREMESA;
    }
}
