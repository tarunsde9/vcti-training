package Facade;

public class HomeAutomationFacade {
    private Lighting lighting;
    private Heating heating;
    private Security security;

    public HomeAutomationFacade() {
        lighting = new Lighting();
        heating = new Heating();
        security = new Security();
    }

    public void turnOnSystem() {
        security.accessCCTV();
        lighting.lightsOn();
        heating.increaseTemperature();
    }

    public void turnOffSystem() {
        heating.decreaseTemperature();
        lighting.lightsOff();
        security.turnOffSurveillance();
    }
}
