import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
 
 
/*********************************************************************
* This program displays a JavaFX object to represent a single line 
* @author - Hanna Susan Jossy 
* @date - 26.01.25
* @version - Assignment 2 
***********************************************************************/
 
 
public class SingleLine extends Rectangle
 
{   
    private boolean isOn;// this is the instance data
 
    // Constructor 
    public SingleLine(double x, double y, double width, double height, boolean isOn) 
    {
        super(x, y, width, height);
        this.isOn = isOn;//turns it on 
        updateColor(); //calls the update color method 
    }
    
    
    /*********************************************************************
     * Method: setIsOn
     * This method  Sets the state of the line (on/off) and updates its color.
     **********************************************************************/
 
    // Method to turn the line on 
    public void setIsOn(boolean isOn) 
    
    {
        this.isOn = isOn;  
        updateColor();     
    }
    /*********************************************************************
     * Method: updateColor
     * This method updates the line’s color based on its current state
     **********************************************************************/
 
    // This method updates the color depending upon the state(ON/OFF)
    private void updateColor() 
    
    {
        if (isOn) 
        
        {
            this.setFill(Color.RED); //red when its turned on 
        } 
        
        else 
        {
            this.setFill(Color.rgb(30, 30, 30));
        }
    }
    
    /*********************************************************************
     * Method: isOn
     * This method returns the current state of the line.
     **********************************************************************/
 
    
    public boolean isOn() 
    
    {
        return isOn;
    }
}
 