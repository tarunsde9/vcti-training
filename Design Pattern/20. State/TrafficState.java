package State;

public interface TrafficState {
    void redSignal(TrafficSignal ts);
    void yellowSignal(TrafficSignal ts);
    void greenSignal(TrafficSignal ts);
}
