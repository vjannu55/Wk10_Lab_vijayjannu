package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
    	 DatabaseInitializer.initialize();
        BorderPane pane = new BorderPane();

        // Top: Favorite book/sport image (HBox)
        pane.setTop(new CustomHorizontalTop());

        // Bottom: Today's date (HBox)
        pane.setBottom(new CustomBottomDate());

        // Left/Right optional placeholders - keep them narrow so center gets space
        CustomPane left = new CustomPane("Left");
        left.setPrefWidth(70);   // give small fixed width
        pane.setLeft(left);

        CustomPane right = new CustomPane("Right");
        right.setPrefWidth(70);  // give small fixed width
        pane.setRight(right);

        // Center: Employment Application form (GridPane)
        EmploymentForm form = new EmploymentForm();

        // Allow the form to be resized by its container (so it fits center)
        form.setMaxWidth(Double.MAX_VALUE);

        // Wrap form in a BorderPane so center region forces it to resize
        BorderPane centerWrap = new BorderPane();
        centerWrap.setPadding(new Insets(10));
        centerWrap.setCenter(form);

        pane.setCenter(centerWrap);

        Scene scene = new Scene(pane, 1100, 800); // slightly larger default window
        primaryStage.setTitle("ShowBorderPane");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
