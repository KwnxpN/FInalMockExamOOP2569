import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.border.EmptyBorder;

public class ClockGUI extends JFrame implements Runnable, ActionListener {

    private JLabel dateLabel;
    private JLabel timeLabel;
    private JTextField inputField;
    private JButton saveButton;

    private JPanel datetimePanel;
    private JPanel actionsPanel;
    private LogGUI logGUI;

    public ClockGUI() {
        initializeUI();
    }

    public ClockGUI(LogGUI logGUI) {
        this.logGUI = logGUI;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Clock");
        setSize(500, 300);
        setLocation(800, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // ===== Date Label =====
        dateLabel = new JLabel();
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 28));
        dateLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // ===== Time Label =====
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Arial", Font.BOLD, 60));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // ===== DateTime Panel =====
        datetimePanel = new JPanel(new GridLayout(2, 1, 0, 10));
        datetimePanel.setBorder(new EmptyBorder(20, 20, 10, 20));
        datetimePanel.setBackground(Color.WHITE);

        datetimePanel.add(dateLabel);
        datetimePanel.add(timeLabel);

        // ===== Actions Panel =====
        actionsPanel = new JPanel(new BorderLayout(10, 0));
        actionsPanel.setBorder(new EmptyBorder(10, 20, 20, 20));
        actionsPanel.setBackground(Color.WHITE);

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 18));

        saveButton = new JButton("Save");
        saveButton.setFont(new Font("Arial", Font.BOLD, 16));

        saveButton.addActionListener(this);

        actionsPanel.add(inputField, BorderLayout.CENTER);
        actionsPanel.add(saveButton, BorderLayout.EAST);

        add(datetimePanel, BorderLayout.CENTER);
        add(actionsPanel, BorderLayout.SOUTH);

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
    }

    public void setDateTime(String date, String time) {
        // method to set date and time to JLabel
        dateLabel.setText(date);
        timeLabel.setText(time);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource().equals(saveButton)) {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                String datetime =
                        dateLabel.getText() + " " + timeLabel.getText();

                String message = datetime + ": " + text;

                this.logGUI.addLog(message);
                inputField.setText("");
            }
        }
    }

    @Override
    public void run() {
        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("yyyy/MM/dd");

        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern("HH:mm:ss");

        while (true) {

            LocalDateTime now = LocalDateTime.now();

            String date = now.format(dateFormatter);
            String time = now.format(timeFormatter);

            setDateTime(date, time);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}