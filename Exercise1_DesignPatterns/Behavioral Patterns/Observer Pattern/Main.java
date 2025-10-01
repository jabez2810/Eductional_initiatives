// Main.java
public class Main {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        Observer phone = new PhoneDisplay("Living Room");
        Observer web = new WebDisplay("Office");
        Observer led = new LEDDisplay("Factory");

        station.attach(phone);
        station.attach(web);
        station.attach(led);

        System.out.println("== Setting temperature to 22.5°C ==");
        station.setTemperature(22.5f);

        System.out.println("\n== Removing Web Dashboard ==");
        station.detach(web);

        System.out.println("\n== Setting temperature to 25.0°C ==");
        station.setTemperature(25.0f);
    }
}
