package lab12;



import javax.swing.*;
import java.awt.*;

public class Stopwatch {

    static int seconds = 0;
    static int recordCount = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Stopwatch");
        frame.setLayout(new BorderLayout(20, 10));

        JPanel timePanel = new JPanel(new BorderLayout());
        JLabel timeTitle = new JLabel("Elapsed time");
        JLabel timeLabel = new JLabel("00:00");
        timeLabel.setFont(new Font("Arial", Font.BOLD, 40));
        timePanel.add(timeTitle, BorderLayout.NORTH);
        timePanel.add(timeLabel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new BorderLayout());
        JLabel controlTitle = new JLabel("Controls");
        JPanel buttons = new JPanel(new GridLayout(2, 2, 5, 5));
        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JButton record = new JButton("Record");
        JButton restart = new JButton("Restart");
        buttons.add(start);
        buttons.add(stop);
        buttons.add(record);
        buttons.add(restart);
        controlPanel.add(controlTitle, BorderLayout.NORTH);
        controlPanel.add(buttons, BorderLayout.CENTER);

        JPanel recordPanel = new JPanel(new BorderLayout());
        JLabel recordTitle = new JLabel("Recorded times");
        JTextArea area = new JTextArea(5, 10);
        area.setEditable(false);
        recordPanel.add(recordTitle, BorderLayout.NORTH);
        recordPanel.add(new JScrollPane(area), BorderLayout.CENTER);

        Timer timer = new Timer(1000, e -> {
            seconds++;
            timeLabel.setText(String.format("%02d:%02d", seconds / 60, seconds % 60));
        });

        start.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        stop.addActionListener(e -> timer.stop());

        record.addActionListener(e -> {
            recordCount++;
            area.append(recordCount + " " + timeLabel.getText() + "\n");
        });

        restart.addActionListener(e -> {
            seconds = 0;
            recordCount = 0;
            timeLabel.setText("00:00");
            area.setText("");
            timer.restart();
        });

        frame.add(timePanel, BorderLayout.WEST);
        frame.add(controlPanel, BorderLayout.CENTER);
        frame.add(recordPanel, BorderLayout.EAST);
        frame.setSize(600, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}