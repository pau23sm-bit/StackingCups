import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Tower — clase principal del simulador
 */
public class Tower
{
    // Mini ciclo 2 atributos y constructor 
    private int width;
    private int height;
    private ArrayList<Cup> cups;
    private ArrayList<Lid> lids;
    private Rectangle body;
    private boolean isVisible;
    private boolean lastOk;
    private int xPosition;
    private int yPosition;
    private int cupTop;

    /**
     * constructor dada la altura y el ancho 
     */
    public Tower(int width, int height){
        this.width = width;
        this.height = height;

        cups = new ArrayList<>();
        lids = new ArrayList<>();

        body = new Rectangle();
        body.changeSize(height, width);
        body.changeColor("black");

        isVisible = false;
        lastOk = true;
        cupTop = 0;
    }

    // Mini ciclo 3 visibilad 
    /**
     * Hace visible la torre 
     * establece su posición base para centrarla
     * horizontalmente y apoyarla desde la parte inferior.
     */
    public void makeVisible()
    {
        if(!isVisible)
        {
            int canvasWidth = 150;
            int canvasHeight = 300;
            xPosition = (canvasWidth - width) / 2;
            yPosition = canvasHeight - height;
            body.makeVisible();
            body.moveHorizontal(xPosition);
            body.moveVertical(yPosition);
            isVisible = true;
        }
    }

    /**
     * Oculta la representación gráfica de la torre 
     * No modifica nada mas 
     */
    public void makeInvisible(){
        body.makeInvisible();
        isVisible = false;
    }

    //Mini ciclo 4 relacionado a tazas 
    /** 
     * Crea y apila una nueva taza en la torre usando su identificador i.
     * El identificador determina la altura de la taza y su color se asigna
     * automáticamente para cumplir el requisito de usabilidad.
     * @param i identificador de la taza (define su altura)
     */
    public void pushCup(int i){
        int cupHeight = i;                 
        String cupColor = pickColor(i);    
        // validar que quepa en la torre
        if (cupTop + cupHeight > height) {
            if(isVisible){
                JOptionPane.showMessageDialog(null,"No cabe la taza");
            }
            lastOk = false;
            return;
        }
        Cup cup = new Cup(cupHeight, cupColor);
        cups.add(cup);
        int cupX = xPosition + (width - cup.getWidth()) / 2;
        int cupY = yPosition + height - cupTop - cupHeight;
        if(isVisible){
            cup.makeVisible();
            cup.moveTo(cupX, cupY);
        }
        // actualizar altura 
        cupTop += cupHeight;
        lastOk = true;
    }

    /**
     * Remueve la taza ubicada en la parte superior de la torre.
     * Si no hay tazas apiladas no realiza cambios y marca la
     * operación como no exitosa.
     */
    public void popCup(){
        if(cups.isEmpty()){
            lastOk = false;
            return;
        }

        Cup c = cups.remove(cups.size()-1);
        cupTop -= c.getHeight();
        lastOk = true;
    }

    /**
     * Elimina de la torre la primera taza cuya altura sea igual a i.
     * Después de removerla, recalcula la posición de las tazas restantes
     * para mantener el apilamiento correcto.
     * @param i altura de la taza a remover
     */
    public void removeCup(int i){
        Cup target = null;
        int index = -1;        
        for(int k = 0; k < cups.size(); k++){// buscar taza por altura
            if(cups.get(k).getHeight() == i){
                target = cups.get(k);
                index = k;
                break;
            }
        }
        if(target == null){ // no encontrada
            if(isVisible){
                JOptionPane.showMessageDialog(null,"No existe esa taza");
            }
            lastOk = false;
            return;
        }
        cups.remove(index);
        cupTop = 0;
        for(Cup c : cups){
            int cupHeight = c.getHeight();
            int cupX = xPosition + (width - c.getWidth()) / 2;
            int cupY = yPosition + height - cupTop - cupHeight;
            if(isVisible){
                c.moveTo(cupX, cupY);
            }
            cupTop += cupHeight;
        }
        lastOk = true;
    }

    // metodos get 
    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    /**
     * Indica si la última operación ejecutada fue exitosa.
     *
     * @return true si la última operación se realizó correctamente,
     *         false en caso contrario
     */
    public boolean ok(){
        return lastOk;
    }
    // metodos auxiliares
    /**
     * Selecciona un color de forma cíclica a partir de un índice
     * para asignar colores variados a las tazas.
     * @param i índice de referencia
     * @return nombre del color asignado
     */
    private String pickColor(int i){
        String[] colors = {"red","blue","green","yellow","magenta","orange"};
        return colors[i % colors.length];
    }

}

