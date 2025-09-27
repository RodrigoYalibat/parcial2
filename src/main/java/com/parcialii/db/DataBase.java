package com.parcialii.db;
/**
 *
 * @author RAYDC
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBase {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=Registro_Medico;encrypt=true";
    private static final String USER = "sa";
    private static final String PASS = "1234567890";

    public static Connection getConexion() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar: " + e.getMessage());
        }
    }
}