package State;

public class Main {
    public static void main(String[] args) {

        TrafficSignal trafficSignal = new TrafficSignal();

        // Initial state: Green
        trafficSignal.greenState();

        // Current state: Red
        trafficSignal.redState();

        // Current state: Yellow
        trafficSignal.yellowState();

        // Current state: Green
        trafficSignal.greenState();

        // Try calling an incorrect state method
        trafficSignal.yellowState();
    }
}
