package fig2;

public class Transport {
    private Engine engine;
    private Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        System.out.println("\nPreparing to deliver '" + cargo + "' to '" + destination + "'.");
        driver.navigate();
        engine.move();
        System.out.println("Delivery in progress.");
    }
}
