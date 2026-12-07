package Observer;

import java.util.ArrayList;

import java.util.List;

public class Main {
    static void main(String[] args) {
        WeatherStation ws = new WeatherStation();

        StatisticsDisplay sd = new StatisticsDisplay();
        CurrentConditionsDisplay ccd = new CurrentConditionsDisplay();
        ForecastDisplay fd = new ForecastDisplay();

        ws.register(sd);
        ws.register(ccd);
        ws.register(fd);

        ws.setHumidity(22);
        ws.setTemperature(30);

        ws.deRegister(ccd);

        ws.setTemperature(32);
    }
}
