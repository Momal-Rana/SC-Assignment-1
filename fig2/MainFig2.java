package fig2;

public class MainFig2 {
    public static void main(String[] args) {
        Transport car = new Transport(new CombustionEngine(), new Human());
        car.deliver("City Center", "Packages");

        Transport autonomousTruck = new Transport(new ElectricEngine(), new Robot());
        autonomousTruck.deliver("Warehouse B", "Electronics");
    }
}