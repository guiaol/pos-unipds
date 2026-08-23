package mx.florinda.cardapio;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;

public class ClienteItensCardapioComSocket {

    static void main() throws Exception {

        try (Socket socket = new Socket("localhost", 8000)) {
            OutputStream clientOS = socket.getOutputStream();
            PrintStream clientOUt = new PrintStream(clientOS);
            clientOUt.println("GET /itensCardapio.json HTTP/1.1");
            clientOUt.println();

            InputStream clinetIS = socket.getInputStream();
            Scanner scanner = new Scanner(clinetIS);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }
        }
    }
}