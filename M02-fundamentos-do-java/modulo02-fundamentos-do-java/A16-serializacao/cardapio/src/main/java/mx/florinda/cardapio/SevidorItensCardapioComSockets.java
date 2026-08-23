package mx.florinda.cardapio;

import com.google.gson.Gson;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;

// TODO - GET /itens-cardapio - lista todos os itens do cardapio
// TODO - GET /itens-cardapio/total - retorna a quantidade de itens do cardapio
// TODO - POST /itens-cardapio - adiciona um item do cardapio recebido em um JSON

public class SevidorItensCardapioComSockets {

    private static final Logger logger = Logger.getLogger(SevidorItensCardapioComSockets.class.getName());

    private static final Database database = new SQLDataBase();

    static void main() throws Exception {

        try (ExecutorService executorService = Executors.newFixedThreadPool(50)) {
            try (ServerSocket serverSocket = new ServerSocket(8000)) {
                logger.info("Subiu servidor!!!");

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
//            System.out.println("-----------------------------------------");
            logger.finest(request);
            logger.fine("\n\nChegou um novo request");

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
            // http version
            String httpVersion = requestLineChunks[2];

            logger.finer(() -> "Method: " + method);
            logger.finer(() -> "Request URI: " + requestURI);
            logger.finer(() -> "HTTP Version: " + httpVersion);

            OutputStream clientOS = clientSocket.getOutputStream();
            PrintStream clientOut = new PrintStream(clientOS);

            try {
                if ("GET".equals(method) && requestURI.equals("/itensCardapio.json")) {
                    logger.fine("Chamou arquivo JSON");

                    Path path = Path.of("itensCardapio.json");
                    String json = Files.readString(path);

                    clientOut.println("HTTP/1.1 200 OK");
                    clientOut.println("Content-type: application/json; charset=UTF-8");
                    clientOut.println();
                    clientOut.println(json);

                } else if ("GET".equals(method) && requestURI.equals("/itens-cardapio")) {
                    logger.fine("Chamou listagem de itens de cardapio");

                    List<ItemCardapio> listaItensCardapio = database.listaDeItensCardapio();

                    String mediaType = "application/json";
                    for (int i = 1; i < requestLineAndHeadersChunks.length; i++) {
                        String header = requestLineAndHeadersChunks[i];
                        logger.fine(header);

                        if (header.contains("Accept")) {
                            mediaType = header.replace("Accept: ", "");
                            logger.info(mediaType);
                        }
                    }

                    byte[] body;

                    if ("application/x-java-serialized-object".equals(mediaType)) {
                        var bos = new ByteArrayOutputStream();
                        var oos = new ObjectOutputStream(bos);
                        oos.writeObject(listaItensCardapio);

                        body = bos.toByteArray();

                    } else {
                        Gson gson = new Gson();
                        String json = gson.toJson(listaItensCardapio);
                        body = json.getBytes(StandardCharsets.UTF_8);
                    }

                    clientOS.write("HTTP/1.1 200 OK\r\n".getBytes(StandardCharsets.UTF_8));
                    clientOS.write(("Content-type: " + mediaType + "; charset=UTF-8\r\n\r\n").getBytes(StandardCharsets.UTF_8));
                    clientOS.write(body);

                } else if ("GET".equals(method) && requestURI.equals("/itens-cardapio/total")) {
                    logger.fine("Chamou total de itens de cardapio");

                    List<ItemCardapio> listaItensCardapio = database.listaDeItensCardapio();
                    int total = listaItensCardapio.size();

                    clientOut.println("HTTP/1.1 200 OK");
                    clientOut.println("Content-type: application/json; charset=UTF-8");
                    clientOut.println();

                    clientOut.println(total);

                } else if ("POST".equals(method) && requestURI.equals("/itens-cardapio")) {
                    logger.fine("Adição de item de cardápio");

                    if (requestLineAndHeadersChunks.length == 1) {
                        clientOut.println("HTTP/1.1 400 Bad Request");
                        return;
                    }

                    String body = requestChunks[1];
                    Gson gson = new Gson();
                    ItemCardapio novoItemCardapio = gson.fromJson(body, ItemCardapio.class);

//                System.out.println(novoItemCardapio);

                    database.adicionarItemCardapio(novoItemCardapio);

                    clientOut.println("HTTP/1.1 201 Created");

                } else if ("GET".equals(method) && requestURI.contains("/itens-cardapio/")) {
                    String[] requestURIChuncks = requestURI.split("/");
                    logger.fine("Chamou pesquisa por id " + requestURIChuncks[2]);

                    Optional<ItemCardapio> itemCardapio = database.itemCardapioPorId(Long.parseLong(requestURIChuncks[2]));

                    if (itemCardapio.isPresent()) {
                        clientOut.println("HTTP/1.1 200 OK");
                        clientOut.println("Content-type: application/json; charset=UTF-8");
                        clientOut.println();
                        clientOut.println(itemCardapio.get().toString());
                    } else {
                        logger.fine(() -> "Item Cardárpio não encontrada: " + requestURI);
                        clientOut.println("HTTP/1.1 404 OK");
                    }
                } else if ("DELETE".equals(method) && requestURI.contains("/itens-cardapio/")) {
                    String[] requestURIChuncks = requestURI.split("/");
                    logger.fine("Chamou exclusao por id " + requestURIChuncks[2]);

                    boolean isRemovido = database.removerItemCardapio(Long.parseLong(requestURIChuncks[2]));

                    if (isRemovido) {
                        clientOut.println("HTTP/1.1 200 OK");
                        clientOut.println("Content-type: application/json; charset=UTF-8");
                        clientOut.println();
                        clientOut.println("Item Cardapio removido de id: " + requestURIChuncks[2]);
                    } else {
                        logger.fine(() -> "Item Cardárpio não encontrada: " + requestURI);
                        clientOut.println("HTTP/1.1 404 OK");
                    }

                } else if ("PATCH".equals(method) && requestURI.contains("/itens-cardapio/")) {
                    String[] requestURIChuncks = requestURI.split("/");
                    logger.fine("Chamou atualizacao para o id " + requestURIChuncks[2]);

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
                        logger.fine(() -> "Item Cardárpio não encontrada: " + requestURI);
                        clientOut.println("HTTP/1.1 404 OK");
                    }
                } else {
                    logger.warning(() -> "URI não encontrada: " + requestURI);
                    clientOut.println("HTTP/1.1 404 OK");
                }
            } catch (Exception ex) {
                logger.log(Level.SEVERE, ex, () -> "Erro ao tratar " + method + " " + requestURI);
                clientOut.println("HTTP/1.1 500 Internal Server Error");
                clientOut.println();
                clientOut.println(ex.getMessage());
            }
        } catch (Exception ex) {
//            logger.severe("Erro no servidor");
            logger.log(Level.SEVERE, "Erro no servidor", ex);
            throw new RuntimeException();
        }
    }
}
