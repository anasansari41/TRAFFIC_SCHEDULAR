public class AIScheduler implements Scheduler {
    private int[] history = {2, 1, 3, 0}; // example of past peak times
    private int time = 0;

    @Override
    public void schedule(TrafficLight[] lights, int[] trafficDensity) {
        int predicted = history[time % history.length];
        for (int i = 0; i < lights.length; i++) {
            lights[i].setState(i == predicted ? TrafficLight.State.GREEN : TrafficLight.State.RED);
        }
        time++;
    }
}