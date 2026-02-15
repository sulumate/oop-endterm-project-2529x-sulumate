package org.example;
import java.sql.*;

public class Screening {
    public void enrollStar(String fName, String lName) {
        String query = "INSERT INTO ScreenStars (first_name, last_name) VALUES (?, ?)";
        try (Connection conn = Cinema.openConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, fName);
            ps.setString(2, lName);
            ps.executeUpdate();
            System.out.println("Actor " + fName + " " + lName + " added to the database.");
        } catch (SQLException e) {
            System.out.println("Failed to add actor.");
        }
    }

    public void removeStar(int id) {
        String query = "DELETE FROM ScreenStars WHERE star_id = ?";
        try (Connection conn = Cinema.openConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            int deleted = ps.executeUpdate();
            if (deleted > 0) System.out.println("Actor is removed.");
            else System.out.println("There is no actor with this ID");
        } catch (SQLException e) {
            System.out.println("Removind actor failed.");
        }
    }

    public void removeFilm(int id) {
        String query = "DELETE FROM FilmRecords WHERE film_id = ?";
        try (Connection conn = Cinema.openConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Movie has been removed");
        } catch (SQLException e) {
            System.out.println("Removing movie failed");
        }
    }

    public void enrollFilm(String title, int year) {
        String query = "INSERT INTO FilmRecords (title, release_year) VALUES (?, ?)";
        try (Connection conn = Cinema.openConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, title);
            ps.setInt(2, year);
            ps.executeUpdate();
            System.out.println("Movie '" + title + "' added.");
        } catch (SQLException e) {
            System.out.println("Error in movie addition");
        }
    }
    public void assignRole(int starId, int filmId) {
        String query = "INSERT INTO MovieCast (star_id, film_id) VALUES (?, ?)";
        try (Connection conn = Cinema.openConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, starId);
            ps.setInt(2, filmId);
            ps.executeUpdate();
            System.out.println("Connected (ID actor: " + starId + ", movie ID: " + filmId + ").");
        } catch (SQLException e) {
            System.out.println("incorrect IDs");
        }
    }
}