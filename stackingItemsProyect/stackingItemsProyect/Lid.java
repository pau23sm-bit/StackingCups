
/**
 * Write a description of class Lid here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Lid
{
    // instance variables - replace the example below with your own
    private String color;
    private Rectangle top;
    private final int HEIGHT = 1;
    private int xPosition;
    private int yPosition;

    public Lid (String color){
        this. color = color;

        top = new Rectangle();
        top.changeSize(HEIGHT , 30);
        top.changeColor(color);
    }

    public void makeVisible(){
        top.makeVisible();
    }

    public void makeInvisible(){
        top.makeInvisible();
    }

    public void moveTo(int newX, int newY){
        int dx = newX - xPosition;
        int dy = newY - yPosition;

        top.moveHorizontal(dx);
        top.moveVertical(dy);

        xPosition = newX;
        yPosition = newY;
    }

}
