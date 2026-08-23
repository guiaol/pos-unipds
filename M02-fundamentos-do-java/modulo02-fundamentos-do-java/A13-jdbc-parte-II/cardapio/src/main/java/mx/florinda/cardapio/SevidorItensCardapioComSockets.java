package mx.florinda.cardapio;

import com.google.gson.Gson;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// TODO - GET /itens-cardapio - lista todos os itens do cardapio
// TODO - GET /itens-cardapio/total - retorna a quantidade de itens do cardapio
// TODO - POST /itens-cardapio - adiciona um item do cardapio recebido em um JSON

public class SevidorItensCardapioComSockets {

    private static final Database database = new SQLDataBase();

    static void main() throws Exception {

        try (ExecutorService executorService = Executors.newFixedThreadPool(50)) {
            try (ServerSocket serverSocket = new ServerSocket(8000)) {
                System.out.println("Subiu servidor!!!");

                while (true) {
                    Socket clientSocket = serverSocket.accept();
                    executorService.execute(() -> tratarRequisicao(clientSocket));
                }
            }
        }
    }

    private static void tratarRequisicao(Socket clientSocket) {
        try (clientSocket) {
            InputStream clientIS = clientSocket.getInputStream();

            StringBuilder requestBuilder = new StringBuilder();
            int data;
            do {
                data = clientIS.read();
                requestBuilder.append((char) data);
            } while (clientIS.available() > 0);

            String request = requestBuilder.toString();
            System.out.println("-----------------------------------------");
            System.out.println(request);
            System.out.println("\n\nChegou um novo request");

            Thread.sleep(250);
            // separa o request-line e o cabecalho do corpo da requisicao
            String[] requestChunks = request.split("\r\n\r\n");
            // request-line e headers
            String requestLineAndHeaders = requestChunks[0];
            // separa o request-line dos cabecalhos
            String[] requestLineAndHeadersChunks = requestLineAndHeaders.split("\r\n");
            // recupera o request-line
            String requestLine = requestLineAndHeadersChunks[0];
            // separa os elementos do request-line por espaco
            String[] requestLineChunks = requestLine.split(" ");
            // method (GET/POST)
            String method = requestLineChunks[0];
            // uri
            String requestURI = requestLineChunks[1];

            System.out.println(method);
            System.out.println(requestURI);

            OutputStream clientOS = clientSocket.getOutputStream();
            PrintStream clientOut = new PrintStream(clientOS);
            if ("GET".equals(method) && requestURI.equals("/itensCardapio.json")) {
                System.out.println("Chamou arquivo JSON");

                Path path = Path.of("itensCardapio.json");
                String json = Files.readString(path);

                clientOut.println("HTTP/1.1 200 OK");
                clientOut.println("Content-type: application/json; charset=UTF-8");
                clientOut.println();
                clientOut.println(json);

            } else if ("GET".equals(method) && requestURI.equals("/itens-cardapio")) {
                System.out.println("Chamou listagem de itens de cardapio");

                List<ItemCardapio> listaItensCardapio = database.listaDeItensCardapio();

                Gson gson = new Gson();
                String json = gson.toJson(listaItensCardapio);

                clientOut.println("HTTP/1.1 200 OK");
                clientOut.println("Content-type: application/json; charset=UTF-8");
                clientOut.println();
                clientOut.println(json);

            } else if ("GET".equals(method) && requestURI.equals("/itens-cardapio/total")) {
                System.out.println("Chamou total de itens de cardapio");

                List<ItemCardapio> listaItensCardapio = database.listaDeItensCardapio();
                int total = listaItensCardapio.size();

                clientOut.println("HTTP/1.1 200 OK");
                clientOut.println("Content-type: application/json; charset=UTF-8");
                clientOut.println();

                clientOut.println(total);

            } else if ("POST".equals(method) && requestURI.equals("/itens-cardapio")) {
                System.out.println("Adição de item de cardápio");

                if (requestLineAndHeadersChunks.length == 1) {
                    clientOut.println("HTTP/1.1 400 Bad Request");
                    return;
                }

                String body = requestChunks[1];
                Gson gson = new Gson();
                ItemCardapio novoItemCardapio = gson.fromJson(body, ItemCardapio.class);

                System.out.println(novoItemCardapio);

                database.adicionarItemCardapio(novoItemCardapio);

                clientOut.println("HTTP/1.1 201 Created");

            } else if ("GET".equals(method) && requestURI.contains("/itens-cardapio/")) {
                String[] requestURIChuncks = requestURI.split("/");
                System.out.println("Chamou pesquisa por id " + requestURIChuncks[2]);

                Optional<ItemCardapio> itemCardapio = database.itemCardapioPorId(Long.parseLong(requestURIChuncks[2]));

               if (itemCardapio.isPresent()) {
                   clientOut.println("HTTP/1.1 200 OK");
                   clientOut.println("Content-type: application/json; charset=UTF-8");
                   clientOut.println();
                   clientOut.println(itemCardapio.get().toString());
               } else {
                   System.out.println("Item Cardárpio não encontrada: " + requestURI);
                   clientOut.println("HTTP/1.1 404 OK");
               }
            } else if ("DELETE".equals(method) && requestURI.contains("/itens-cardapio/")) {
                String[] requestURIChuncks = requestURI.split("/");
                System.out.println("Chamou exclusao por id " + requestURIChuncks[2]);

                boolean isRemovido = database.removerItemCardapio(Long.parseLong(requestURIChuncks[2]));

                if (isRemovido) {
                    clientOut.println("HTTP/1.1 200 OK");
                    clientOut.println("Content-type: application/json; charset=UTF-8");
                    clientOut.println();
                    clientOut.println("Item Cardapio removido de id: " + requestURIChuncks[2]);
                } else {
                    System.out.println("Item Cardárpio não encontrada: " + requestURI);
                    clientOut.println("HTTP/1.1 404 OK");
                }

            } else if ("PATCH".equals(method) && requestURI.contains("/itens-cardapio/")) {
                String[] requestURIChuncks = requestURI.split("/");
                System.out.println("Chamou atualizacao para o id " + requestURIChuncks[2]);

                String body = requestChunks[1];
                Gson gson = new Gson();
                ItemCardapio novoPrecoItemCardapio = gson.fromJson(body, ItemCardapio.class);

                boolean isUpdated = database.alterarPrecoItemCardapio(Long.parseLong(requestURIChuncks[2]), novoPrecoItemCardapio.preco());

                if (isUpdated) {
                    clientOut.println("HTTP/1.1 200 OK");
                    clientOut.println("Content-type: application/json; charset=UTF-8");
                    clientOut.println();
                    clientOut.println("Item Cardapio atualizado de id: " + requestURIChuncks[2]);
                } else {
                    System.out.println("Item Cardárpio não encontrada: " + requestURI);
                    clientOut.println("HTTP/1.1 404 OK");
                }
            } else {
                System.out.println("URI não encontrada: " + requestURI);
                clientOut.println("HTTP/1.1 404 OK");
            }

        } catch (Exception e) {
            throw new RuntimeException();
        }
    }
}
