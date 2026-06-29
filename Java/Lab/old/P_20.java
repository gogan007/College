import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class P_20 extends Application {
    private double xPosition = 100;
    private final String message = "Hello, GTU!";

    @Override
    public void start(Stage primaryStage) {
        // Create the text message
        Text text = new Text(xPosition, 80, message);
        text.setFill(Color.BLACK);

        // Buttons to move the message
        Button leftButton = new Button("Move Left");
        Button rightButton = new Button("Move Right");

        leftButton.setOnAction(e -> {
            xPosition -= 10;
            text.setX(xPosition);
        });

        rightButton.setOnAction(e -> {
            xPosition += 10;
            text.setX(xPosition);
        });

        // Radio buttons for color
        RadioButton blackButton = new RadioButton("Black");
        RadioButton redButton = new RadioButton("Red");
        RadioButton blueButton = new RadioButton("Blue");

        ToggleGroup group = new ToggleGroup();
        blackButton.setToggleGroup(group);
        redButton.setToggleGroup(group);
        blueButton.setToggleGroup(group);
        blackButton.setSelected(true);

        blackButton.setOnAction(e -> text.setFill(Color.BLACK));
        redButton.setOnAction(e -> text.setFill(Color.RED));
        blueButton.setOnAction(e -> text.setFill(Color.BLUE));

        // Layout for buttons
        HBox controls = new HBox(10, leftButton, rightButton, blackButton, redButton, blueButton);
        controls.setLayoutX(50);
        controls.setLayoutY(150);

        // Root pane where we can control layout freely
        Pane root = new Pane();
        root.getChildren().addAll(text, controls);

        // Set scene and stage
        Scene scene = new Scene(root, 500, 250);
        primaryStage.setTitle("Move Message and Change Color");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}