package com.example;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * JavaFX App
 */
public class App extends Application {

    private List<Hotel> hotels = new ArrayList<>();
    private ListView<Hotel> listView;
    private Label status;
    private String activeSort = "";

    @Override
    public void start(Stage stage) {

        listView = new ListView<>();
        status = new Label("Select a sorting option.");
        status.setWrapText(true);

        Button starButton = new Button("Sort by Star Rating");
        Button priceButton = new Button("Sort by Lowest Price");
        Button valueButton = new Button("Sort by Best Value");
        Button saveButton = new Button("Save Top 5 to Database");

        try {
            hotels = Database.loadHotels();
            listView.getItems().addAll(hotels);
            printSortedLists();
        } catch (Exception e) {
            status.setText("Database error: " + e.getMessage());
        }

        starButton.setOnAction(e -> {
            Collections.sort(hotels);
            updateList("Star Rating & Name");
        });
        priceButton.setOnAction(e -> {
            Collections.sort(hotels, HotelComparator.PRICE);
            updateList("Lowest Price");
        });
        valueButton.setOnAction(e -> {
            Collections.sort(hotels, HotelComparator.BEST_VALUE);
            updateList("Best Value");
        });
        saveButton.setOnAction(e -> saveTop5());

        HBox buttons = new HBox(10, starButton, priceButton, valueButton);
        VBox layout = new VBox(10, buttons, listView, saveButton, status);
        layout.setPadding(new Insets(15));

        Scene scene = new Scene(layout, 750, 500);

        stage.setTitle("Hotel Recommendations");
        stage.setScene(scene);
        stage.show();
    }
    private void updateList(String sortType) {
        if (hotels.isEmpty()) {
            status.setText("No hotels available.");
            return;
        }
        activeSort = sortType;

        listView.getItems().clear();
        listView.getItems().addAll(hotels);
        status.setText("Sorted by: " + sortType);
    }

    private void printSortedLists() {
        List<Hotel> sortedHotels = new ArrayList<>(hotels);

        Collections.sort(sortedHotels);
        printHotels(sortedHotels, "Sorted by Star Rating & Name");

        Collections.sort(sortedHotels, HotelComparator.PRICE);
        printHotels(sortedHotels, "Sorted by Lowest Price");

        Collections.sort(sortedHotels, HotelComparator.BEST_VALUE);
        printHotels(sortedHotels, "Sorted by Best Value");
    }
    private void printHotels(List<Hotel> list, String title) {
        System.out.println("\n" + title);

        for (Hotel hotel : list) {
            System.out.println(hotel);
        }
    }
    private void saveTop5() {

        if (hotels.isEmpty()) {
            status.setText("No hotels available.");
            return;
        }
        if (activeSort.equals("")) {
            status.setText("Select a sorting option first.");
            return;
        }
        String report = "";

        for (int i = 0; i < 5 && i < hotels.size(); i++) {
            report += (i + 1) + ". " + hotels.get(i) + "\n";
        }
        try {
            Database.saveReport(activeSort, report);
            status.setText("Report saved successfully.");

        } catch (Exception e) {
            status.setText("Error saving report: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        launch(args);
    }
}