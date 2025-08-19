import javafx.scene.layout.Pane;
/*********************************************************************
 * This program displays a JavaFX object to represent a digit 
 * @author - Hanna Susan Jossy 
 * @date - 26.01.25
 * @version - Assignment 2 
 ***********************************************************************/


public class DigitalNumber extends Pane 

{
    private final SingleLine a, b, c, d, e, f, g; // instance variables 

    // Constructor 
    public DigitalNumber() 
    
    {
        // These are the positions of the lines 
        a = new SingleLine(10, 0, 50, 10, false);  // Top horizontal
        b = new SingleLine(60, 10, 10, 50, false); // Top-right vertical
        c = new SingleLine(60, 70, 10, 50, false); // Bottom-right vertical
        d = new SingleLine(10, 120, 50, 10,false); // Bottom horizontal
        e = new SingleLine(0, 70, 10, 50, false);  // Bottom-left vertical
        f = new SingleLine(0, 10, 10, 50, false);  // Top-left vertical
        g = new SingleLine(10, 60, 50, 10, false); // Middle horizontal

        // Adding the lines to the pane(holding them together )
        this.getChildren().addAll(a, b, c, d, e, f, g);

        // setting the default number to zero 
        setNumber(0);
    }

    // Method to set the the numbers 
    public void setNumber(int digit) 
    
    {
        // setting all the lines to be set off 
        a.setIsOn(false);
        b.setIsOn(false);
        c.setIsOn(false);
        d.setIsOn(false);
        e.setIsOn(false);
        f.setIsOn(false);
        g.setIsOn(false);

        
        if (digit == 0) 
        
        {
            a.setIsOn(true);
            b.setIsOn(true);
            c.setIsOn(true);
            d.setIsOn(true);
            e.setIsOn(true);
            f.setIsOn(true);
            g.setIsOn(false);  
        } 
        
        else if (digit == 1) 
        
        {
            a.setIsOn(false);
            b.setIsOn(true);
            c.setIsOn(true);
            d.setIsOn(false);
            e.setIsOn(false);
            f.setIsOn(false);
            g.setIsOn(false);
        } 
        
        else if (digit == 2) 
        
        {
            a.setIsOn(true);
            b.setIsOn(true);
            c.setIsOn(false);
            d.setIsOn(true);
            e.setIsOn(true);
            f.setIsOn(false);
            g.setIsOn(true);
        } 
        
        else if (digit == 3) 
        
        {
            a.setIsOn(true);
            b.setIsOn(true);
            c.setIsOn(true);
            d.setIsOn(true);
            e.setIsOn(false);
            f.setIsOn(false);
            g.setIsOn(true);
        } 
        
        else if (digit == 4) 
        
        {
            a.setIsOn(false);
            b.setIsOn(true);
            c.setIsOn(true);
            d.setIsOn(false);
            e.setIsOn(false);
            f.setIsOn(true);
            g.setIsOn(true);
        } 
        
        else if (digit == 5) 
        
        {
            a.setIsOn(true);
            b.setIsOn(false);
            c.setIsOn(true);
            d.setIsOn(true);
            e.setIsOn(false);
            f.setIsOn(true);
            g.setIsOn(true);
        } 
        
        else if (digit == 6) 
        
        {
            a.setIsOn(true);
            b.setIsOn(false);
            c.setIsOn(true);
            d.setIsOn(true);
            e.setIsOn(true);
            f.setIsOn(true);
            g.setIsOn(true);
        } 
        
        else if (digit == 7) 
        
        {
            a.setIsOn(true);
            b.setIsOn(true);
            c.setIsOn(true);
            d.setIsOn(false);
            e.setIsOn(false);
            f.setIsOn(false);
            g.setIsOn(false);
        } 
        
        else if (digit == 8) 
        
        {
            a.setIsOn(true);
            b.setIsOn(true);
            c.setIsOn(true);
            d.setIsOn(true);
            e.setIsOn(true);
            f.setIsOn(true);
            g.setIsOn(true);
        } 
        
        else if (digit == 9) 
        
        {
            a.setIsOn(true);
            b.setIsOn(true);
            c.setIsOn(true);
            d.setIsOn(true);
            e.setIsOn(false);
            f.setIsOn(true);
            g.setIsOn(true);
        }
    }
}
