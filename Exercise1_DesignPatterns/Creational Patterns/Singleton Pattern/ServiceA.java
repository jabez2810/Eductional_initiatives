// ServiceA.java
public class ServiceA {
    private final LoggerInterface logger;

    public ServiceA(LoggerInterface logger) {
        this.logger = logger;
    }

    public void process() {
        logger.log("ServiceA started processing.", LogLevel.INFO);
        logger.log("ServiceA running debug routine.", LogLevel.DEBUG);
        logger.log("ServiceA encountered an error!", LogLevel.ERROR);
    }
}
