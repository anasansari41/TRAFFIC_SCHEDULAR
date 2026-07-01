public class AdaptiveScheduler implements Scheduler {
    @Override
    public void schedule(TrafficLight[] lights, int[] trafficDensity) {
        int maxIndex = 0;
        for (int i = 1; i < trafficDensity.length; i++) {
            if (trafficDensity[i] > trafficDensity[maxIndex]) {
                maxIndex = i;
            }
        }
        for (int i = 0; i < lights.length; i++) {
            lights[i].setState(i == maxIndex ? TrafficLight.State.GREEN : TrafficLight.State.RED);
        }
    }
}