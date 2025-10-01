// ServiceB.java
public class ServiceB {
    private final LoggerInterface logger;

    public ServiceB(LoggerInterface logger) {
        this.logger = logger;
    }

    public void process() {
        logger.log("ServiceB executed task.", LogLevel.INFO);
        logger.log("ServiceB query debug data.", LogLevel.DEBUG);
        logger.log("ServiceB failed to connect!", LogLevel.ERROR);
    }
}
