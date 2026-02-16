
/**
 * Write a description of class Cup here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Cup
{
    private int height;
    private String color;
    private Rectangle body;
    private Lid lid;
    private int xPosition;
    private int yPosition;

    
    public Cup(int height, String color) {  // parámetros
        this.height = height;
        this.color = color;

        body = new Rectangle();
        body.changeSize(height, height);
        body.changeColor(color);

        xPosition = 0;
        yPosition = 0;

        lid = null;

    }

    public void makeVisible() {
        body.makeVisible();
    }

    public void moveTo(int newX, int newY){

        int dx= newX-xPosition;
        int dy =newY-yPosition;

        body.moveHorizontal(dx);
        body.moveVertical(dy);

        xPosition = newX;
        yPosition = newY;

        //**if (lid != null) {
        //*    lid.moveTo(newX, newY - 1); // la tapa va encima
        //}

    }
    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return height;   
    }

        
    public void addLid(Lid lidColor) {
        this.lid = lidColor;
    }

    public void makeInvisible(){
        body.makeInvisible();
    }

    public boolean hasLid(){
        return lid != null;
    }

    public Lid getLid(){
        return lid;
    }


}
