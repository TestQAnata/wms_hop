package database;

import java.sql.*;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:warehouse.db";

    // Метод для получения соединения с БД
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    // Метод для создания таблиц при первом запуске
    public static void createTables() {
        // SQL для создания таблиц
        String createProductsTable = """
            CREATE TABLE IF NOT EXISTS products (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                category TEXT NOT NULL,
                gender TEXT,
                supplier TEXT,
                model TEXT
            )
        """;

        String createSizesTable = """
            CREATE TABLE IF NOT EXISTS sizes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                size_value TEXT NOT NULL,
                size_type TEXT NOT NULL
            )
        """;

        String createStockTable = """
            CREATE TABLE IF NOT EXISTS stock (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                product_id INTEGER NOT NULL,
                size_id INTEGER NOT NULL,
                height TEXT,
                quantity INTEGER DEFAULT 0,
                FOREIGN KEY (product_id) REFERENCES products(id),
                FOREIGN KEY (size_id) REFERENCES sizes(id)
            )
        """;

        String createEmployeesTable = """
            CREATE TABLE IF NOT EXISTS employees (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                full_name TEXT NOT NULL,
                department TEXT,
                position TEXT
            )
        """;

        // Создать остальные таблицы самостоятельно
        // (issues, issue_items - по желанию)


        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createProductsTable);
            stmt.execute(createSizesTable);
            stmt.execute(createStockTable);
            stmt.execute(createEmployeesTable);

            System.out.println("Таблицы успешно созданы или уже существуют");

        } catch (SQLException e) {
            System.err.println("Ошибка при создании таблиц: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Метод для проверки соединения
    public static void testConnection() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✅ Подключение к SQLite успешно!");
                DatabaseMetaData meta = conn.getMetaData();
                System.out.println("Драйвер: " + meta.getDriverName());
            }
        } catch (SQLException e) {
            System.err.println("❌ Ошибка подключения: " + e.getMessage());
        }
    }
}