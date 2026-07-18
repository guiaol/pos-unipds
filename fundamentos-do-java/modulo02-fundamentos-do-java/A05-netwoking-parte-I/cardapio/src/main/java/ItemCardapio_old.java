import java.math.BigDecimal;

public class ItemCardapio_old {

    public enum CategoriaCardapio {
        ENTRADAS,
        PRATOS_PRINCIPAIS,
        BEBIDAS,
        SOBREMESA;
    }

    private Long id;
    private final String nome;
    private final String descricao;
    private final CategoriaCardapio categoria;
    private final BigDecimal preco;
    private final BigDecimal precocomDesconto;

    public ItemCardapio_old(Long id, String nome, String descricao, CategoriaCardapio categoria, BigDecimal preco, BigDecimal precocomDesconto) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.preco = preco;
        this.precocomDesconto = precocomDesconto;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public CategoriaCardapio getCategoria() {
        return categoria;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public BigDecimal getPrecocomDesconto() {
        return precocomDesconto;
    }
}
