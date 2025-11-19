package structuralpatterns;

public class Circle implements Shape {

    private String color;     // Intrinsic (shared)
    private int x, y, radius; // Extrinsic (unique)

    public Circle(String color) {
        this.color = color;
    }

    public void setDetails(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Circle: Color=" + color +
                ", x=" + x + ", y=" + y + ", radius=" + radius);
    }
}
