package com.example;

public class Hotel implements Comparable<Hotel> {

    private int hotelId;
    private String name;
    private int starRating;
    private double pricePerNight;

    public Hotel(int hotelId, String name, int starRating, double pricePerNight) {
        this.hotelId = hotelId;
        this.name = name;
        this.starRating = starRating;
        this.pricePerNight = pricePerNight;
    }
    public int getHotelId() {
        return hotelId;
    }
    public String getName() {
        return name;
    }
    public int getStarRating() {
        return starRating;
    }
    public double getPricePerNight() {
        return pricePerNight;
    }
    public double getPricePerStar() {
        return pricePerNight / (double) starRating;
    }

    @Override
    public int compareTo(Hotel h) {

        if (this.starRating != h.starRating) {
            return Integer.compare(h.starRating, this.starRating);
        }
        return this.name.compareTo(h.name);
    }

    @Override
    public String toString() {
        return String.format("%s | %d stars | $%.2f per night", name, starRating, pricePerNight);
    }
}