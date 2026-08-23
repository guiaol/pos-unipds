package mx.florinda.cardapio;

import java.util.*;

public class Main {

    static void main() {

//        Exercicio - mudar o database para ter uma busca por id alem da listagem.

//        Database database = new Database();
//        List<ItemCardapio> itens = database.listaDeItensCardapio();
//        itens.forEach(System.out::println);
//
//        System.out.println("------");
//
//        Optional<ItemCardapio> optionalItem = database.itemCardapioPorId(1L);
//        String mensagem = optionalItem.map(ItemCardapio::toString).orElse("Não encontrado");
//        System.out.println(mensagem);
//
//
//        if (optionalItem.isPresent()) {
//            ItemCardapio itemCardapio = optionalItem.get();
//            System.out.println(itemCardapio);
//        } else {
//            System.out.println("Não encontrado");
//        }
//
//        System.out.println("------");
//
//        // precisa manter as categorias que estao em promocao
//        // *** melhor usar EnumSet - usa bits
//
//        Set<ItemCardapio.CategoriaCardapio> categoriasPromocao = new TreeSet<>();
//        categoriasPromocao.add(SOBREMESA);
//        categoriasPromocao.add(ItemCardapio.CategoriaCardapio.ENTRADAS);
//        categoriasPromocao.forEach(System.out::println);
//
//        System.out.println("-----");
//
//        // Nao moficado set Set.Of(...) coloca coisas que nao mudam
//        Set<ItemCardapio.CategoriaCardapio> categoriaCardapio2 = Set.of(SOBREMESA, ENTRADAS);
//        categoriaCardapio2.forEach(System.out::println);
//        // categoriaCardapio2.add(PRATOS_PRINCIPAIS);
//
//        System.out.println("-----");
//
//        // mantem na ordem da enum
//        Set<ItemCardapio.CategoriaCardapio> categoriaCardapios3 = EnumSet.of(SOBREMESA, ENTRADAS);
//        categoriaCardapios3.add(PRATOS_PRINCIPAIS);
//        categoriaCardapios3.forEach(System.out::println);
//
//        // preciso das descricoes associadas as categorias em promocao
//        // usada onde a chave é um ENUM - é um vetor de bits
//        Map<ItemCardapio.CategoriaCardapio, String> promocoes =  new EnumMap<>(ItemCardapio.CategoriaCardapio.class);
//        promocoes.put(SOBREMESA, "O doce perfeito para você!");
//        promocoes.put(ENTRADAS, "Comece sua refeição com um toque de sabor!");
//        System.out.println(promocoes);

        Database database = new Database();

        // preciso de um historico de visualizacao do cardapio

        HistoricoVisualizacao historico = new HistoricoVisualizacao(database);
        historico.registrarVisualizacao(1L);
        historico.registrarVisualizacao(2L);
        historico.registrarVisualizacao(41L);
        historico.registrarVisualizacao(6L);

        historico.mostrarTotalItensVisualizados();
        historico.listarVisualizacoes();


    }
}