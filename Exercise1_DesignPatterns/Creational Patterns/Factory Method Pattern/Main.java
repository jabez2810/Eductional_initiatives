// Main.java
public class Main {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();

        Shape circle = factory.createShape("circle");
        Shape square = factory.createShape("square");
        Shape triangle = factory.createShape("triangle");
        Shape hexagon = factory.createShape("hexagon"); // New shape addition

        circle.draw();
        square.draw();
        triangle.draw();
        hexagon.draw();
    }
}
