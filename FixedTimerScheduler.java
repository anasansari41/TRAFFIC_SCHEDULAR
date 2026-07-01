public class FixedTimerScheduler implements Scheduler {
    private int index = 0;

    @Override
    public void schedule(TrafficLight[] lights, int[] trafficDensity) {
        for (int i = 0; i < lights.length; i++) {
            lights[i].setState(i == index ? TrafficLight.State.GREEN : TrafficLight.State.RED);
        }
        index = (index + 1) % lights.length;
    }
}