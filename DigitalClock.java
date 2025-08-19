import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;
 
public class DigitalClock extends Pane 

{
    //variables 
    private final DigitalNumber[] digits; // Array for 6 digits of the clock
    private final Text colon1, colon2;
    private final VBox amPmBox; // VBox for stacking AM/PM
    private boolean isPM;
    private int hour, minute, second;
 
    private final Timeline timeline; // Timeline for automatic clock updates
 
    // Default Constructor: Sets time to 12:00:00 AM
    public DigitalClock() 
    
    {
        this(12, 0, 0, false); // Default time is 12:00:00 AM
    }
 
    // Parameterized Constructor: Set a custom time
    public DigitalClock(int hour, int minute, int second, boolean isPM) 
    
    {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
        this.isPM = isPM;
 
        // Create six DigitalNumber objects for the digits
        digits = new DigitalNumber[6];
        for (int i = 0; i < 6; i++) 
        {
            digits[i] = new DigitalNumber();
        }
 
        // Create colons
        colon1 = new Text(":");
        colon2 = new Text(":");
        colon1.setFill(Color.RED);
        colon2.setFill(Color.RED);
        colon1.setStyle("-fx-font-size: 48; -fx-font-weight: bold;"); // Bigger colons
        colon2.setStyle("-fx-font-size: 48; -fx-font-weight: bold;");
 
        // AM/PM indicator using VBox
        Text amText = new Text("AM");
        Text pmText = new Text("PM");
        amText.setFill(Color.RED);
        pmText.setFill(Color.RED);
        amText.setStyle("-fx-font-size: 24;");
        pmText.setStyle("-fx-font-size: 24;");
        amPmBox = new VBox(2, amText, pmText); // Stack AM/PM
        amPmBox.setLayoutX(460); // Adjust position
        amPmBox.setLayoutY(20);
 
        // Create HBoxes for grouping digits
        HBox hoursBox = new HBox(10, digits[0], digits[1]); // Hour digits
        HBox minutesBox = new HBox(10, digits[2], digits[3]); // Minute digits
        HBox secondsBox = new HBox(10, digits[4], digits[5]); // Second digits
 
        // Increase spacing between hours and minutes
        HBox mainBox = new HBox(25, hoursBox, colon1, minutesBox, colon2, secondsBox, amPmBox);
        mainBox.setLayoutX(20);
        mainBox.setLayoutY(20);
 
        // Add all elements to the pane
        this.getChildren().addAll(mainBox);
 
        // Set background color
        this.setStyle("-fx-background-color: black;");
 
        // Set the initial time
        setTime(hour, minute, second, isPM);
 
        // Create the Timeline to increment the clock every second
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> incrementTime()));
        timeline.setCycleCount(Timeline.INDEFINITE); // Run forever
        timeline.play(); // Start the timeline
    }
 
    // Set the time on the clock
    public void setTime(int hour, int minute, int second, boolean isPM) 
    {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
        this.isPM = isPM;
 
        // Format the time as a string (HHMMSS)
        String time = String.format("%02d%02d%02d", hour, minute, second);
 
        // Set each digit on the DigitalNumber objects
        for (int i = 0; i < time.length(); i++) 
        {
            int digit = Character.getNumericValue(time.charAt(i));
            digits[i].setNumber(digit);
        }
 
        // Highlight AM or PM based on time
        ((Text) amPmBox.getChildren().get(0)).setFill(isPM ? Color.DARKGRAY : Color.RED);
        ((Text) amPmBox.getChildren().get(1)).setFill(isPM ? Color.RED : Color.DARKGRAY);
    }
 
    // Increment the time by 1 second
    private void incrementTime() 
    {
        second++; // Increment seconds
 
        if (second >= 60) 
        {  // Reset seconds to 0 at 60
            second = 0;
            minute++; // Increment minutes
        }
 
        if (minute >= 60) 
        {  // Reset minutes to 0 at 60
            minute = 0;
            hour++; // Increment hours
        }
 
        // Ensure the hour wraps around in a 12-hour format
        if (hour > 12) 
        {
            hour = 1;
        }
 
        // Toggle AM/PM at 12:00:00
        if (hour == 12 && minute == 0 && second == 0) 
        {
            isPM = !isPM; // Toggle AM/PM at noon or midnight
        }
 
        // Update the clock display
        setTime(hour, minute, second, isPM);
    }
}
 
 