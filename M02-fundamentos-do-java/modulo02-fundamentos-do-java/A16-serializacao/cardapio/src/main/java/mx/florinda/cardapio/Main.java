package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    static void main() throws InterruptedException {

        SQLDataBase dataBase = new SQLDataBase();
        List<ItemCardapio> listaItensCardapios = dataBase.listaDeItensCardapio();
        listaItensCardapios.forEach(System.out::println);

        int total = dataBase.totalItensCardapio();
        System.out.println(total);

//        ItemCardapio notovItemCardapio = new ItemCardapio(10L, "Tacos de Carnitas", "Tacos recheados com carna tenra", ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal("25.9"), null);
//        dataBase.adicionarItemCardapio(notovItemCardapio);
    }
}