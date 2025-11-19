package structuralpatterns;

import java.util.HashMap;

public class ShapeFactory {

    private static HashMap<String, Circle> circleMap = new HashMap<>();

    public static Circle getCircle(String color) {

        // Create new object only if not already created
        if (!circleMap.containsKey(color)) {
            circleMap.put(color, new Circle(color));
        }

        return circleMap.get(color);
    }
}

