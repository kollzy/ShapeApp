

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class TestShape {
	public static void main(String args[]) {

		Rectangle rectangle1 = new Rectangle(5,19,17,8, Color.RED,false);
		Rectangle rectangle2 = new Rectangle(21,22,5,-5, Color.ORANGE,true);
		Rectangle rectangle3 = new Rectangle(45,20,64,10, Color.GREEN,false);

		Oval oval1 = new Oval(27,12,43,-2, Color.BLACK,true);
		Oval oval2 = new Oval(32,65,12,33, Color.PINK,false);
		Oval oval3 = new Oval(8,30,22,20, Color.MAGENTA,true);

		ArrayList<AbstractShape> allShapes = new ArrayList<>(Arrays.asList(rectangle1,rectangle2,rectangle3,oval1,oval2,oval3));

		int i=0;

		System.out.println("Displaying the state of all the shape objects within the array-list\n\n");

		for (AbstractShape shape: allShapes) {
			System.out.println("Shape " + (i+1) + " Details\n\n" + shape + "\n\n");
			i++;
		}

		System.out.println("Now removing all the shape objects within the array-list whose width exceeds 17\n\n");

		Iterator<AbstractShape> iterator = allShapes.iterator();

		while(iterator.hasNext()) {
			AbstractShape shape = iterator.next();
			if(shape.getWidth()>17)
				iterator.remove();
		}

		System.out.println("Displaying the updated state of all the shape objects within the array-list\n\n");

		i=0;

		for (AbstractShape shape: allShapes) {
			System.out.println("Shape " + (i+1) + " Details\n\n" + shape + "\n\n");
			i++;
		}

	}
}