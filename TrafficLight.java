/*
 * Name: Joshua Barrett
 * Class: CISC 191
 * Assignment: UI Control - Traffic Light
 * Description: Simulates a traffic light using radio buttons.
 */

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class TrafficLight extends Application {

    @Override
    public void start(Stage stage) {

        // Create the three traffic lights
        Circle red = new Circle(20, Color.WHITE);
        Circle yellow = new Circle(20, Color.WHITE);
        Circle green = new Circle(20, Color.WHITE);

        // Add black outlines to each light
        red.setStroke(Color.BLACK);
        yellow.setStroke(Color.BLACK);
        green.setStroke(Color.BLACK);

        // Arrange the lights vertically
        VBox lights = new VBox(10, red, yellow, green);
        lights.setAlignment(Pos.CENTER);
        lights.setStyle("-fx-border-color: black; -fx-padding: 10;");
        lights.setMaxWidth(62);

        // Create the radio buttons
        RadioButton rbRed = new RadioButton("Red");
        RadioButton rbYellow = new RadioButton("Yellow");
        RadioButton rbGreen = new RadioButton("Green");

        // Allow only one button to be selected at a time
        ToggleGroup group = new ToggleGroup();

        rbRed.setToggleGroup(group);
        rbYellow.setToggleGroup(group);
        rbGreen.setToggleGroup(group);

        // Change the light based on the selected button
        group.selectedToggleProperty().addListener(
            (observable, oldValue, newValue) -> {

                red.setFill(rbRed.isSelected()
                    ? Color.RED : Color.WHITE);

                yellow.setFill(rbYellow.isSelected()
                    ? Color.YELLOW : Color.WHITE);

                green.setFill(rbGreen.isSelected()
                    ? Color.GREEN : Color.WHITE);
            }
        );

        // Arrange the radio buttons horizontally
        HBox buttons = new HBox(10, rbRed, rbYellow, rbGreen);
        buttons.setAlignment(Pos.CENTER);

        // Combine the lights and radio buttons
        VBox root = new VBox(15, lights, buttons);
        root.setAlignment(Pos.CENTER);

        // Create and display the window
        Scene scene = new Scene(root, 260, 240);

        stage.setTitle("Traffic Light");
        stage.setScene(scene);
        stage.show();
    }

    // Launch the application
    public static void main(String[] args) {
        launch(args);
    }
}
