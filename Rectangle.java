

import java.awt.Color;
import java.awt.Graphics;

public class Rectangle extends AbstractShape implements Drawable {

	private Color colour;
	private boolean filled;

	public Rectangle(int topLeftX, int topLeftY, int bottomRightX, int bottomRightY, Color color, boolean filled) {
		super(topLeftX, topLeftY, bottomRightX, bottomRightY);
		setColour(color);
		setFilled(filled);
	}


    public void setColour(Color colour)
    {
    	this.colour = colour;
    }

    public void setFilled(boolean filled)
    {
    	this.filled = filled;
    }

	@Override
	public Color getColour() {
		return colour;
	}

	@Override
	public boolean isFilled() {
		return filled;
	}

	public void draw(Graphics g) {
		g.setColor(colour);

		if(!filled)
		     g.drawRect(getTopLeftX(), getTopLeftY(), getWidth(), getHeight());
		else
			 g.fillRect(getTopLeftX(), getTopLeftY(),getWidth(), getHeight());
	}

	public String getType() {
		return "Rectangle";
	}

	public String toString() {
		String output = super.toString() + "\nColour: " + getColour() + "\n" + "Filled: ";

		if(isFilled())
			output += "yes";
		else
			output += "no";

		return output;
	}
}











