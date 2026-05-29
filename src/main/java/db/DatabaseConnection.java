package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // 1. Declaramos la única instancia de la conexión (objeto estático)
    private static Connection connection;

    // Configuración de la URL de conexión para SQL Server local
    // Nota: 'trustServerCertificate=true' evita problemas con los certificados SSL locales
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=CafeteriaDB;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "sa";

    // ¡PILAS AQUÍ! Coloca exactamente la clave que le pusiste al usuario 'sa'
    private static final String PASSWORD = "123";

    // 2. El constructor es privado para evitar que usen un 'new DatabaseConnection()' desde fuera
    private DatabaseConnection() {}

    // 3. Método público y estático para obtener la conexión
    public static Connection getConnection() throws SQLException {
        // Si no existe una conexión o si se cerró, la volvemos a abrir
        if (connection == null || connection.isClosed()) {
            try {
                // Registramos el driver oficial de Microsoft SQL Server
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("Error: No se encontró el driver JDBC de SQL Server. Revisa tu pom.xml.", e);
            }
        }
        return connection;
    }

    // =====================================================================
    // MÉTODO DE PRUEBA RÁPIDO PARA EJECUTAR EN INTELLIJ
    // =====================================================================
    public static void main(String[] args) {
        try {
            System.out.println("Llamando al motor de SQL Server...");
            Connection testCon = DatabaseConnection.getConnection();

            if (testCon != null) {
                System.out.println("¡CORONAMOS MIJO! La base CafeteriaDB está conectada y lista para el parcial. 🚀");
            }
        } catch (SQLException e) {
            System.out.println("Chuta, algo falló. Revisa el error aquí abajo:");
            e.printStackTrace();
        }
    }
}