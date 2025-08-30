import java.util.*;

public class Main {
    public static void main(String[] args) {
    	
    	  Shape circle = new Circle(4);
          Shape rectangle = new Rectangle(2, 3);
          Shape triangle = new Triangle(3, 4);

        ArrayList<Shape> shapes = new ArrayList<Shape>();
        
        shapes.add(triangle);
        shapes.add(rectangle);
        shapes.add(circle);
        
        AreaCalculator a = new AreaCalculator();
        
       System.out.println("el area total de las figuras es:" + a.sum(shapes));
    }
}