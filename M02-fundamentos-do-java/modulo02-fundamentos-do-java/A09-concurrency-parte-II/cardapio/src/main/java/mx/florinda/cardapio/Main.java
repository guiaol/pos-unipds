package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.*;

public class Main {

    static void main() throws InterruptedException {

//        Database database = new Database();
//
//        // preciso de um historico de visualizacao do cardapio
//
//        HistoricoVisualizacao historico = new HistoricoVisualizacao(database);
//        historico.registrarVisualizacao(1L);
//        historico.registrarVisualizacao(2L);
//        historico.registrarVisualizacao(41L);
//        historico.registrarVisualizacao(6L);
//
//        historico.mostrarTotalItensVisualizados();
//        historico.listarVisualizacoes();
//
//        // preciso remover um item de cardapio
//        Long idParaRemover = 1L;
//        boolean removido = database.removerItemCardapio(idParaRemover);
//        if (removido) {
//            System.out.println("Item removido: " + idParaRemover);
//        } else {
//            System.out.println("Item não encontrado: " + idParaRemover);
//        }
//
//        database.listaDeItensCardapio().forEach(System.out::println);
//
//        System.out.println("Solicitando GC ...");
//        System.gc();
//        Thread.sleep(500);
//
//        historico.mostrarTotalItensVisualizados();
//        historico.listarVisualizacoes();

        // PRECISO ALTERAR O PRECO DE UM ITEM DO CARDAPIO

        Database database = new Database();

        ItemCardapio item = database.itemCardapioPorId(1L).orElseThrow();
//        System.out.printf("\n%s (%d) R$ %s", item.nome(), item.id(), item.preco());

        database.alterarPrecoItemCardapio(1L, new BigDecimal("3.99")); // 2.99 -> 3.99
//        ItemCardapio item1 = database.itemCardapioPorId(1L).orElseThrow();
//        System.out.printf("\n%s (%d) R$ %s", item1.nome(), item1.id(), item1.preco());

        database.alterarPrecoItemCardapio(1L, new BigDecimal("2.99")); // 3.99 -> 2.99
        database.alterarPrecoItemCardapio(1L, new BigDecimal("4.99")); // 2.99 -> 4.99

        ItemCardapio item1 = new ItemCardapio(1L, "Refresco","", ItemCardapio.CategoriaCardapio.BEBIDAS, new BigDecimal(2.99), null);
        ItemCardapio item2 = new ItemCardapio(1L, "Refresco","", ItemCardapio.CategoriaCardapio.BEBIDAS, new BigDecimal(3.99), null);
        ItemCardapio item3 = new ItemCardapio(1L, "Refresco","", ItemCardapio.CategoriaCardapio.BEBIDAS, new BigDecimal(2.99), null);

        // IDENTITY
        System.out.println("item1 == item2 " + (item1 == item2));
        System.out.println("item1 == item3 " + (item1 == item3));
        System.out.println();
        System.out.println("item1.hashCode() == item2.hashCode() " + (item1.hashCode() == item2.hashCode()));
        System.out.println("item1.hashCode() == item3.hashCode() " + (item1.hashCode() == item3.hashCode()));
        System.out.println();
        System.out.println("(item1.equals(item2)) " + (item1.equals(item2)));
        System.out.println("(item1.equals(item3)) " + (item1.equals(item3)));

        // PRECISO AUDITAR AS MUDANCAS DE PRECO DOS ITENS DO CARDAPIO
        database.imprimirRastroAuditoriaPrecos();
    }
}