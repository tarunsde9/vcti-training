package Observer;

import java.util.ArrayList;

import java.util.List;

public class StatisticsDisplay implements Observer {
    int temperature;
    int humidity;

    @Override
    public void update(int temperature, int humidity) {
        this.temperature = temperature;
        this.humidity = humidity;

        System.out.println("Statistics Display Updated: ");
        System.out.println("Temperature : " + temperature);
        System.out.println("Humidity : " + humidity);
        System.out.println();
    }
}
