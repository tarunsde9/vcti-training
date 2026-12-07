package State;

public class TrafficSignal {
    TrafficState state;

    void TrafficSignal() {
        this.state = new GreenState();
    }

    void setState(TrafficState state) {
        this.state = state;
    }

    void redState() {
        state.redSignal(this);
    }

    void yellowState() {
        state.yellowSignal(this);
    }

    void greenState() {
        state.greenSignal(this);
    }
}
