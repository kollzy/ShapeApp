

import java.awt.*;

public interface Drawable {

    public  void setColour(Color colour);
    public Color getColour();
    public void setFilled(boolean filled);
    public boolean isFilled();
    public void draw(Graphics g);

}
