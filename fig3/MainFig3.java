package fig3;

public class MainFig3 {
    public static void main(String[] args) {
        System.out.println("GameDev Company is creating software");
        Company gameDev = new GameDevCompany();
        gameDev.createSoftware();
        System.out.println("Outsourcing Company is creating software");
        Company outsourcing = new OutsourcingCompany();
        outsourcing.createSoftware();
    }
}