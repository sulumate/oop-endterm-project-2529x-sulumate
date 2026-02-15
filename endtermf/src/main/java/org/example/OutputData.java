package org.example;
import java.sql.*;

public class OutputData {
    public void displayAllStars() {
        String query = "SELECT * FROM ScreenStars";
        try (Connection conn = Cinema.openConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            System.out.println("\n     ACTOR LIST    ");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("star_id") + " | Name: " + rs.getString("first_name") + " " + rs.getString("last_name"));
            }
        } catch (SQLException e) {
            System.out.println("Error");
        }
    }
    public void displayCast() {
        String query = "SELECT s.first_name, s.last_name, f.title " +
                "FROM MovieCast mc " +
                "JOIN ScreenStars s ON mc.star_id = s.star_id " +
                "JOIN FilmRecords f ON mc.film_id = f.film_id";
        try (Connection conn = Cinema.openConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            System.out.println("\n    THE CAST     ");
            while (rs.next()) {
                System.out.println(rs.getString("first_name") + " " +
                        rs.getString("last_name") + " -> " +
                        rs.getString("title"));
            }
        } catch (SQLException e) {
            System.out.println("Erroooor.");
        }}

    public void displayAllFilms() {
        String query = "SELECT * FROM FilmRecords";
        try (Connection conn = Cinema.openConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            System.out.println("\n     LIST ALL THE MOVIES    ");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("film_id") + " | " + rs.getString("title") + " (" + rs.getInt("release_year") + ")");
            }
        } catch (SQLException e) {
            System.out.println("Error");}
    }
}