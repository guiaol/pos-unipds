package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface Database {

    List<ItemCardapio> listaDeItensCardapio();

    Optional<ItemCardapio> itemCardapioPorId(long itemId);

    boolean removerItemCardapio(Long idParaRemover);

    boolean alterarPrecoItemCardapio(Long itemId, BigDecimal novoPreco);

    // void imprimirRastroAuditoriaPrecos();

    int totalItensCardapio();

    void adicionarItemCardapio(ItemCardapio itemCardapio);
}
