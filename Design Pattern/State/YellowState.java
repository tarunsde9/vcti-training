package State;

public class YellowState implements TrafficState {
    @Override
    public void redSignal(TrafficSignal ts) {
        System.out.println("This is not yellow state.");
    }

    @Override
    public void yellowSignal(TrafficSignal ts) {
        System.out.println("Yellow state behaviour.");
        ts.setState(new GreenState());
    }

    @Override
    public void greenSignal(TrafficSignal ts) {
        System.out.println("This is not yellow state.");
    }
}
