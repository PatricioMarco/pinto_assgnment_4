package com.example;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/hotels_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";

    public static List<Hotel> loadHotels() throws SQLException {

        List<Hotel> hotels = new ArrayList<>();
        String query = "SELECT * FROM hotels";

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("hotel_id");
                String name = rs.getString("name");
                int stars = rs.getInt("star_rating");
                double price = rs.getDouble("price_per_night");

                Hotel hotel = new Hotel(id, name, stars, price);
                hotels.add(hotel);
            }
        }
        return hotels;
    }

    public static void saveReport(String sortType, String top5Hotels)
            throws SQLException {
        String query = "INSERT INTO sort_history "
                + "(sort_type, sort_date, top_5_hotels) "
                + "VALUES (?, CURRENT_TIMESTAMP, ?)";

        try (Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setString(1, sortType);
            stmt.setString(2, top5Hotels);

            stmt.executeUpdate();
        }
    }
}