import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class TrafficGUI extends JFrame {
    private final TrafficLight[] lights = new TrafficLight[4];
    private final JPanel[] lightPanels = new JPanel[4];
    private final int[] trafficDensity = new int[4];
    private Scheduler scheduler;
    private final JLabel[] densityLabels = new JLabel[4];
    private final Timer timer;

    public TrafficGUI() {
        setTitle("Traffic Scheduler");
        setLayout(new BorderLayout());
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel lightsPanel = new JPanel(new GridLayout(2, 2));
        for (int i = 0; i < 4; i++) {
            lights[i] = new TrafficLight();
            lightPanels[i] = new JPanel();
            densityLabels[i] = new JLabel();
            lightPanels[i].setPreferredSize(new Dimension(100, 100));
            lightPanels[i].setBackground(Color.RED);
            lightPanels[i].add(densityLabels[i]);
            lightsPanel.add(lightPanels[i]);
        }

        JPanel controlPanel = new JPanel();
        String[] options = { "Fixed Timer", "Adaptive", "AI Based" };
        JComboBox<String> algoSelector = new JComboBox<>(options);
        controlPanel.add(new JLabel("Select Scheduler:"));
        controlPanel.add(algoSelector);
        scheduler = new FixedTimerScheduler();

        algoSelector.addActionListener(e -> {
            String selected = (String) algoSelector.getSelectedItem();
            switch (selected) {
                case "Fixed Timer": scheduler = new FixedTimerScheduler(); break;
                case "Adaptive": scheduler = new AdaptiveScheduler(); break;
                case "AI Based": scheduler = new AIScheduler(); break;
            }
        });

        add(lightsPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        setVisible(true);

        timer = new Timer(2000, e -> updateTraffic());
        timer.start();
    }

    private void updateTraffic() {
        Random random = new Random();
        for (int i = 0; i < 4; i++) {
            trafficDensity[i] = random.nextInt(100);
            densityLabels[i].setText("Density: " + trafficDensity[i]);
        }

        scheduler.schedule(lights, trafficDensity);

        for (int i = 0; i < lights.length; i++) {
            lightPanels[i].setBackground(lights[i].getState() == TrafficLight.State.GREEN ? Color.GREEN : Color.RED);
        }
    }
}