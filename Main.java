import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application 

{
    @Override
    public void start(Stage primaryStage) 
    
    {
        // Create the DigitalClock object
        DigitalClock clock = new DigitalClock(12,0,0,false); // Set to 12:00:00 AM initially

        // Create a Scene with the clock and set it to the stage
        Scene scene = new Scene(clock, 800, 400); // Adjust the size as needed
        primaryStage.setTitle("Hanna's Clock ");
        primaryStage.setScene(scene);

        // Show the stage
        primaryStage.show();
    }

    public static void main(String[] args) 
    
    {
        launch(args); // Launch the JavaFX application
    }
}
