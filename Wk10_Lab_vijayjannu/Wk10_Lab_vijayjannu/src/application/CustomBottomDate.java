package application;

import java.time.LocalDate;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class CustomBottomDate extends HBox {

    public CustomBottomDate() {
        setPadding(new Insets(10));
        setSpacing(10);
        setStyle("-fx-border-color: red");
        setAlignment(Pos.CENTER);

        Label dateLabel = new Label("Today's Date: " + LocalDate.now());
        dateLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: black;");

        getChildren().add(dateLabel);
    }
}
