package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.*;

public class Database {

    public Set<ItemCardapio> listaDeItensCardapio() {
//        List<ItemCardapio> itens = new ArrayList<>();
//        Set<ItemCardapio> itens = new HashSet<>();
        Set<ItemCardapio> itens = new LinkedHashSet<>();


        var refrescoDoChaves = new ItemCardapio(1L, "Refresco do Chaves",
                "Suco de limão que parece tamarindo mas tem gosto de groselha.",
                ItemCardapio.CategoriaCardapio.BEBIDAS, new BigDecimal("2.99"), null);
        itens.add(refrescoDoChaves);

        var sanduicheDoChaves = new ItemCardapio(2L, "Sanduíche de Presunto do Chaves",
                "Sanduíche de presunto simples, mas feito com muito amor.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(3.50), new BigDecimal(2.99));
        itens.add(sanduicheDoChaves);

        var tordaDaDonaFlorinda = new ItemCardapio(3L, "Torta de Frango da Dona Florinda",
                "Torta de frango com recheio cremoso e massa crocante.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(12.99), new BigDecimal(10.99));
        itens.add(tordaDaDonaFlorinda);

        var pipocaDoQuico = new ItemCardapio(4L, "Pipoca do Quico",
                "Balde de pipoca preparado com carinho pelo Quico.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(4.99), new BigDecimal(3.99));
        itens.add(pipocaDoQuico);

        var aguaDaJamaica = new ItemCardapio(5L, "Água de Jamaica",
                "Água aromatizada com hibisco e toque de açúcar.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(2.5), new BigDecimal(2.0));
        itens.add(aguaDaJamaica);

        var churrosDoChaves = new ItemCardapio(6L, "Churros do Chaves",
                "Churros recheados com doce de leite, clássicos e irresistíveis.",
                ItemCardapio.CategoriaCardapio.SOBREMESA, new BigDecimal(4.99), new BigDecimal(3.99));
        itens.add(churrosDoChaves);

        var tacosDeCarnitas = new ItemCardapio(7L, "Tacos de Carnitas",
                "Tacos recheados com carne tenra.",
                ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal(25.9), null);
        itens.add(tacosDeCarnitas);

        return itens;
    }
}
