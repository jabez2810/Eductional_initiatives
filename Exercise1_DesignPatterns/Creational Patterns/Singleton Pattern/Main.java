// Main.java
public class Main {
    public static void main(String[] args) {
        LoggerInterface logger = Logger.getInstance();

        ServiceA serviceA = new ServiceA(logger);
        ServiceB serviceB = new ServiceB(logger);

        serviceA.process();
        serviceB.process();

        // Demonstrate singleton instance
        System.out.println("Logger instance A: " + logger.hashCode());
        System.out.println("Logger instance B: " + Logger.getInstance().hashCode());
    }
}
