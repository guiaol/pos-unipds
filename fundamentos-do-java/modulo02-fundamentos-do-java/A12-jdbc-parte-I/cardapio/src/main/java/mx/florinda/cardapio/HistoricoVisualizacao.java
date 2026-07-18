package mx.florinda.cardapio;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;

public class HistoricoVisualizacao {

    private final Database database;

    // ItemCardapio => Data e hora

    // WeakHashMap - ao "chamar" o gc, coleta o objeto removido
    private final Map<ItemCardapio, LocalDateTime> visualizacoes = new WeakHashMap<>();

    public HistoricoVisualizacao(Database database) {
        this.database = database;
    }

    public void registrarVisualizacao(Long itemId) {
        Optional<ItemCardapio> optionalItemCardapio = database.itemCardapioPorId(itemId);

        if (optionalItemCardapio.isEmpty()) {
            System.out.println("Item nao encontrado: " + itemId);
            return;
        }

        ItemCardapio itemCardapio = optionalItemCardapio.get();
        LocalDateTime agora = LocalDateTime.now();
        visualizacoes.put(itemCardapio, agora);
        System.out.printf("'%s' visualizado em '%s'\n", itemCardapio.nome(), agora);
    }

    public void mostrarTotalItensVisualizados() {
        System.out.println("\n\nTotal de itens visualizados: " + visualizacoes.size());
    }

    public void listarVisualizacoes() {
        if (visualizacoes.isEmpty()) {
            System.out.println("Nenhum item foi visualizado ainda.");
            return;
        }

        System.out.println("\nHistórico de Visualizações");
        visualizacoes.forEach((item, hora) ->
                System.out.printf("- %s %s\n", item.nome(), hora));
        System.out.println();
    }
}
