package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;

public class InMemoryDatabase implements Database {

    private final Map<Long, ItemCardapio> itensPorId = new ConcurrentSkipListMap<>();
    private final Map<ItemCardapio, BigDecimal> auditoriaPrecos = new IdentityHashMap<>();

    public InMemoryDatabase() {
        var refrescoDoChaves = new ItemCardapio(1L, "Refresco do Chaves",
                "Suco de limão que parece tamarindo mas tem gosto de groselha.",
                ItemCardapio.CategoriaCardapio.BEBIDAS, new BigDecimal("2.99"), null);
        itensPorId.put(1l, refrescoDoChaves);

        var sanduicheDoChaves = new ItemCardapio(2L, "Sanduíche de Presunto do Chaves",
                "Sanduíche de presunto simples, mas feito com muito amor.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(3.50), new BigDecimal(2.99));
        itensPorId.put(2l, sanduicheDoChaves);

        var tordaDaDonaFlorinda = new ItemCardapio(3L, "Torta de Frango da Dona Florinda",
                "Torta de frango com recheio cremoso e massa crocante.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(12.99), new BigDecimal(10.99));
        itensPorId.put(3l, tordaDaDonaFlorinda);

        var pipocaDoQuico = new ItemCardapio(4L, "Pipoca do Quico",
                "Balde de pipoca preparado com carinho pelo Quico.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(4.99), new BigDecimal(3.99));
        itensPorId.put(4l, pipocaDoQuico);

        var aguaDaJamaica = new ItemCardapio(5L, "Água de Jamaica",
                "Água aromatizada com hibisco e toque de açúcar.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(2.5), new BigDecimal(2.0));
        itensPorId.put(5l, aguaDaJamaica);

        var churrosDoChaves = new ItemCardapio(6L, "Churros do Chaves",
                "Churros recheados com doce de leite, clássicos e irresistíveis.",
                ItemCardapio.CategoriaCardapio.SOBREMESA, new BigDecimal(4.99), new BigDecimal(3.99));
        itensPorId.put(6l, churrosDoChaves);

        var tacosDeCarnitas = new ItemCardapio(7L, "Tacos de Carnitas",
                "Tacos recheados com carne tenra.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(25.9), null);
        itensPorId.put(7l, tacosDeCarnitas);

    }

    @Override
    public List<ItemCardapio> listaDeItensCardapio() {
        return new ArrayList<>(itensPorId.values());
    }

    @Override
    public Optional<ItemCardapio> itemCardapioPorId(long itemId) {
        ItemCardapio itemCardapio = itensPorId.get(itemId);
        return Optional.ofNullable(itemCardapio);
    }

    @Override
    public boolean removerItemCardapio(Long idParaRemover) {
        ItemCardapio itemCardapioRemovido = itensPorId.remove(idParaRemover);
        return itemCardapioRemovido != null;
    }

    @Override
    public boolean alterarPrecoItemCardapio(Long itemId, BigDecimal novoPreco) {
        ItemCardapio itemAntigo = itensPorId.get(itemId);

        if (itemAntigo == null) {
            return false;
        }
        ItemCardapio itemComPrecoAlterado = itemAntigo.alterarPreco(novoPreco);
        itensPorId.put(itemId, itemComPrecoAlterado);

        auditoriaPrecos.put(itemAntigo, novoPreco);

        return true;
    }

    public void imprimirRastroAuditoriaPrecos() {
        System.out.println("\nAuditoria de preços:");
        auditoriaPrecos.forEach((itemAntigo, novoPreco) ->
                System.out.printf("\n- %s: %s => %s", itemAntigo.nome(), itemAntigo.preco(), novoPreco));
        System.out.println();
    }

    @Override
    public void adicionarItemCardapio(ItemCardapio itemCardapio) {
        itensPorId.put(itemCardapio.id(), itemCardapio);
    }

    @Override
    public int totalItensCardapio() {
        return itensPorId.size();
    }
}
