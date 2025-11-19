package structuralpatterns;

public class MainDemo {

    public static void main(String[] args) {

    	System.out.println("\n=== Flyweight Pattern Output ===");

    	Circle c1 = ShapeFactory.getCircle("Red");
    	c1.setDetails(10, 20, 5);
    	c1.draw();

    	Circle c2 = ShapeFactory.getCircle("Red"); // Same shared object
    	c2.setDetails(60, 80, 15);
    	c2.draw();

    }
}
