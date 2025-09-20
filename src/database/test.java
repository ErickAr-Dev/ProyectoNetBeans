package database;

import database.conexion;
import java.sql.Connection;

public class test {
    public static void main(String[] args) {
        Connection con = conexion.getConexion();
        if (con != null) {
            System.out.println("✅ Conexión establecida correctamente con la base de datos.");
        } else {
            System.out.println("❌ No se pudo establecer la conexión.");
        }
    }
}
