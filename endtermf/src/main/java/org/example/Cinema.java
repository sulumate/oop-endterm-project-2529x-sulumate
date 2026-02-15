package org.example;
import java.sql.*;

public class Cinema {
    private static final String CONNECTION_PATH = "jdbc:postgresql://localhost:5433/tasks";
    private static final String USERNAME = "postgres";
    private static final String PASS_KEY = "17867176";

    public static Connection openConnection() throws SQLException {
        return DriverManager.getConnection(CONNECTION_PATH, USERNAME, PASS_KEY);
    }
    public static void setupSchema() {
        String actorsTable = "CREATE TABLE IF NOT EXISTS ScreenStars (" +
                "star_id SERIAL PRIMARY KEY, " +
                "first_name VARCHAR(100), " +
                "last_name VARCHAR(100))";
        String moviesTable = "CREATE TABLE IF NOT EXISTS FilmRecords (" +
                "film_id SERIAL PRIMARY KEY, " +
                "title VARCHAR(255), " +
                "release_year INTEGER)";
        String castTable = "CREATE TABLE IF NOT EXISTS MovieCast (" +
                "star_id INTEGER REFERENCES ScreenStars(star_id) ON DELETE CASCADE, " +
                "film_id INTEGER REFERENCES FilmRecords(film_id) ON DELETE CASCADE, " +
                "PRIMARY KEY (star_id, film_id))";
        try (Connection conn = openConnection(); Statement s = conn.createStatement()) {
            s.execute(actorsTable);
            s.execute(moviesTable);
            s.execute(castTable);
            System.out.println("Connected");
        } catch (SQLException e) {
            System.err.println("Failed in creating tables: " + e.getMessage());
        }
    }
}