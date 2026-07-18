package mx.florinda.cardapio;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    static void main() {

//        Database database = new Database();
//        List<ItemCardapio> itens = database.listaDeItensCardapio();

//        for (ItemCardapio item : itens) {
//            System.out.println(item);
//        }
//
//        ItemCardapio itemCardapio = itens.get(4);
//        System.out.println(itemCardapio);
//
//        System.out.println(itens.size());
//        itens.remove(1);
//        System.out.println(itens.size());
//
//        itens.forEach(System.out::println);

        // saber quais as categorias realmente tenho no cardapio
//
//        itens.stream()
//                .map(ItemCardapio::categoria)
//                .forEach(System.out::println);
//        for (ItemCardapio item : itens) {
//            ItemCardapio.CategoriaCardapio categoria = item.categoria();
//            System.out.println(categoria);
//        }

//        Database database = new Database();
//        Set<ItemCardapio> itens = database.listaDeItensCardapio();
//
//        Comparator<ItemCardapio.CategoriaCardapio> comparadorPorNome = Comparator.comparing(ItemCardapio.CategoriaCardapio::name);
//        Set<ItemCardapio.CategoriaCardapio> categorias = new TreeSet<>(comparadorPorNome);
//        for (ItemCardapio item : itens) {
//            ItemCardapio.CategoriaCardapio categoria = item.categoria();
//            categorias.add(categoria);
//        }
//
//        for (ItemCardapio.CategoriaCardapio categoria : categorias) {
//            System.out.println(categoria);
//        }
//
//        System.out.println("----");
//
//        itens.stream()
//                .map(ItemCardapio::categoria)
//                .collect(Collectors.toCollection(() -> new TreeSet<>(comparadorPorNome)))
//                .forEach(System.out::println);

        // quantos itens de cada categoria realmente tem no cardapio
        // Categoria => Quantidae

        Database database = new Database();
        Set<ItemCardapio> itens = database.listaDeItensCardapio();

//        Map<ItemCardapio.CategoriaCardapio, Integer> itensPorCategoria = new HashMap<>();
        Map<ItemCardapio.CategoriaCardapio, Integer> itensPorCategoria = new TreeMap<>();
        for (ItemCardapio item : itens) {
            ItemCardapio.CategoriaCardapio categoria = item.categoria();
            if(!itensPorCategoria.containsKey(categoria)) {
                itensPorCategoria.put(categoria, 1);
            } else {
                Integer quantidadeAnterior = itensPorCategoria.get(categoria);
                itensPorCategoria.put(categoria, quantidadeAnterior + 1);
            }
        }

        System.out.println(itensPorCategoria);

        System.out.println("-----");

        itens.stream()
                .collect(Collectors.groupingBy(
                        ItemCardapio::categoria,
                        TreeMap::new,
                        Collectors.counting()
                ))
                .forEach((chave, valor) -> System.out.println(chave + "=>" + valor));

        // Ordenar pela ordem natural da enum - TreeMap


//        Exercicio - mudar o database para ter uma busca por id alem da listagem.



    }
}
