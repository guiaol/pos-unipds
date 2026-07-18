package mx.florinda.cardapio;

import com.google.gson.Gson;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GeradorItensCardapioJson {

    static void main() throws IOException {
        Database database = new InMemoryDatabase();
        List<ItemCardapio> listaItensCardapios = database.listaDeItensCardapio();

        Gson gson = new Gson();
        String json = gson.toJson(listaItensCardapios);
//        System.out.println(json);

        Path path = Path.of("cardapio.json");
        Files.writeString(path, json);
    }
}
