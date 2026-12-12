package com.darknesstcg;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProductQueryDemo {
    public static void main(String[] args) throws SQLException {
        String sql = "SELECT id_producto FROM producto WHERE id_producto = 2";

        try (Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/darkness_tcg",
                    System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
             Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(sql)) {

            if (rows.next()) {
                System.out.println("Producto encontrado: " + rows.getLong("id_producto"));
            } else {
                System.out.println("No se encontró el producto.");
            }
        }
    }
}