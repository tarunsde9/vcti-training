package State;

public class RedState implements TrafficState {
    @Override
    public void redSignal(TrafficSignal ts) {
        System.out.println("Red Signal Behaviour.");
        ts.setState(new YellowState());
    }

    @Override
    public void yellowSignal(TrafficSignal ts) {
        System.out.println("This is not red state.");
    }

    @Override
    public void greenSignal(TrafficSignal ts) {
        System.out.println("This is not red state.");
    }
}
