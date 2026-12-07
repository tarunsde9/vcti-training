package Observer;

import java.util.ArrayList;

import java.util.List;

public class WeatherStation implements Subject {
    int temperature;
    int humidity;
    List<Observer> subscribers;

    public WeatherStation() {
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void register(Observer unit) {
        subscribers.add(unit);
    }

    @Override
    public void deRegister(Observer unit) {
        subscribers.remove(unit);
    }

    @Override
    public void notification() {
        for(Observer ob: subscribers) {
            ob.update(this.temperature, this.humidity);
        }
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        this.notification();
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
        this.notification();
    }
}
