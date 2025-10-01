// ShapeFactory.java
public class ShapeFactory {
    public Shape createShape(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Shape type cannot be null");
        }
        switch(type.trim().toLowerCase()) {
            case "circle":
                return new Circle();
            case "square":
                return new Square();
            case "triangle":
                return new Triangle();
            case "hexagon":
                return new Hexagon();
            default:
                throw new IllegalArgumentException("Unknown shape type: " + type);
        }
    }
}
