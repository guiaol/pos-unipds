package mx.florinda.cardapio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public static Connection getConnection() throws SQLException {
        System.out.println("Conectando ao Bando de Dados!!!!");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/cardapio", "root", "senha123");
    }
}
