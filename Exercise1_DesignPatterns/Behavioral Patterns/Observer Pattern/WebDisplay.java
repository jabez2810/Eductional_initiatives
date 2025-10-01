// WebDisplay.java
public class WebDisplay implements Observer {
    private String name;

    public WebDisplay(String name) {
        this.name = name;
    }

    @Override
    public void update(float temperature) {
        System.out.println(name + " - Web Dashboard: Temperature updated to " + temperature + "°C");
    }
}
