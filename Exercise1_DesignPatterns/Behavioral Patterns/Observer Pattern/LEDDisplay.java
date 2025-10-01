// LEDDisplay.java
public class LEDDisplay implements Observer {
    private String name;

    public LEDDisplay(String name) {
        this.name = name;
    }

    @Override
    public void update(float temperature) {
        System.out.println(name + " - LED Screen: Temperature updated to " + temperature + "°C");
    }
}
