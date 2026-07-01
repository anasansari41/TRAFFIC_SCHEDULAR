public class TrafficLight {
    public enum State { RED, GREEN }
    private State state;

    public TrafficLight() {
        this.state = State.RED;
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }
}