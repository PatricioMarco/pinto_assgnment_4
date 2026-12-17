package com.example;

import java.util.Comparator;

public class HotelComparator {
    public static Comparator<Hotel> PRICE = new Comparator<Hotel>() {

        @Override
        public int compare(Hotel h1, Hotel h2) {

            if (h1.getPricePerNight() != h2.getPricePerNight()) {
                return Double.compare(h1.getPricePerNight(), h2.getPricePerNight());
            }
            if (h1.getStarRating() != h2.getStarRating()) {
                return Integer.compare(h2.getStarRating(), h1.getStarRating());
            }
            return h1.getName().compareTo(h2.getName());
        }
    };
    public static Comparator<Hotel> BEST_VALUE = new Comparator<Hotel>() {

        @Override
        public int compare(Hotel h1, Hotel h2) {

            if (h1.getPricePerStar() != h2.getPricePerStar()) {
                return Double.compare(h1.getPricePerStar(), h2.getPricePerStar());
            }
            if (h1.getStarRating() != h2.getStarRating()) {
                return Integer.compare(h2.getStarRating(), h1.getStarRating());
            }
            return h1.getName().compareTo(h2.getName());
        }
    };
}