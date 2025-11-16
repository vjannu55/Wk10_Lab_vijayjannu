package application;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class CustomHorizontalTop extends HBox {

    public CustomHorizontalTop() {
        // Set a fixed preferred height for the top banner area
        setPrefHeight(50);

        // Center alignment (keeps image centered inside HBox)
        setAlignment(Pos.CENTER);

        // Remove borders and padding so image fits neatly
        setStyle("-fx-border-color: transparent; -fx-padding: 0;");

        // Image URL
        String imageUrl = "https://tse1.mm.bing.net/th/id/OIP.XoiquGKEBIshNu2CIm-lpAHaEK?pid=Api&P=0&h=180";
        Image image = new Image(imageUrl, true);

        // Create ImageView
        ImageView imageView = new ImageView(image);

        // Stretch image to fill the top section exactly
        imageView.setFitWidth(900);   // Width matches your scene
        imageView.setFitHeight(50);  // Matches the prefHeight of HBox
        imageView.setPreserveRatio(false); // No borders — full fit

        // Add the image to the center of the HBox
        getChildren().add(imageView);
    }
}
