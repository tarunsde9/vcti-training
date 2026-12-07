package Facade;

public class Application {
    public static void main(String[] args) {
        HomeAutomationFacade app = new HomeAutomationFacade();
        app.turnOnSystem();
        app.turnOffSystem();
    }
}
