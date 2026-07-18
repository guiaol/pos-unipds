package mx.florinda.cardapio;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ClienteItensCardapio {

    static void main() throws Exception {
//        URL url = new URL("https://viacep.com.br/ws/01001000/json/");
//        URLConnection urlConnection = url.openConnection();
//        InputStream inputStream = urlConnection.getInputStream();
//        Scanner scanner = new Scanner(inputStream);
//        while(scanner.hasNextLine()) {
//            String line = scanner.nextLine();
//            System.out.println(line);
//        }

        // outra forma com try

//        URL url = new URL("https://viacep.com.br/ws/01001000/json/");
//
//        try(Scanner scanner = new Scanner(url.openStream())) {
//            while(scanner.hasNextLine()) {
//                String line = scanner.nextLine();
//                System.out.println(line);
//            }
//        }

        // outra forma

        URI uri = URI.create("http://localhost:8000/itensCardapio.json");

        try (HttpClient httpClient = HttpClient.newHttpClient()) {
            HttpRequest httpRequest = HttpRequest.newBuilder(uri).build();

            HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            int statusCode = httpResponse.statusCode();
            String body = httpResponse.body();
            System.out.println(statusCode);
            System.out.println(body);
        }
    }
}