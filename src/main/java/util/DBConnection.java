package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Cette classe ouvre la connexion vers MySQL
public class DBConnection {

    // Les valeurs viennent de docker-compose.yml (variables d'environnement)
    private static final String URL  = System.getenv().getOrDefault("DB_URL",  "jdbc:mysql://mysql:3306/studentdb?useSSL=false&serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "etudiant");
    private static final String PASS = System.getenv().getOrDefault("DB_PASS", "etudiant123");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Charger le driver MySQL
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("Driver MySQL introuvable !");
        }
    }

    private DBConnection() {}

    // Retourne une connexion à MySQL
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
