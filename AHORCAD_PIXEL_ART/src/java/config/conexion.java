package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {
    Connection conexion;
    public Connection Conexion() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/DB_juego?useSSL=false&allowPublicKeyRetrieval=true";
            String user = "Quinto";
            String password = "admin";
            conexion = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException error) {
            System.out.println("Error de clase: " + error.getMessage());
        } catch (SQLException error) {
            System.out.println("Error de SQL: " + error.getMessage());
        }
        return conexion;
    }
}