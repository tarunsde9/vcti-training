package State;

public class GreenState implements TrafficState {
    @Override
    public void redSignal(TrafficSignal ts) {
        System.out.println("This is not green state.");
    }

    @Override
    public void yellowSignal(TrafficSignal ts) {
        System.out.println("This is not green state.");
    }

    @Override
    public void greenSignal(TrafficSignal ts) {
        System.out.println("Green state behaviour.");
        ts.setState(new RedState());
    }
}
