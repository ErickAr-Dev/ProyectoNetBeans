package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    
    private static final String URL = "jdbc:mysql://localhost:3306/basesisinfo?useSSL=false&serverTimezone=UTC"; 
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection getConexion() {
        Connection con = null;
        try { 
            Class.forName("com.mysql.jdbc.Driver");     
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("❌ Error en la conexión: " + e.getMessage());
        }
        return con;
    }
}
