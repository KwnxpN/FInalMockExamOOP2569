import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

public class LogGUI extends JFrame implements ActionListener {
    private JTextArea logArea;
    private JLabel countLabel;
    private JButton clearButton;
    private ArrayList<String> logsList;
    private static final String FILE_NAME = "logs.txt";

    public LogGUI() {
        setTitle("Logs Window");
        setSize(600, 300);
        setLocation(200, 300); // place beside clock
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        logsList = new ArrayList<String>();

        // ===== Logs showing area =====
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Arial", Font.PLAIN, 16));
        logArea.setBorder(new EmptyBorder(5, 5, 5, 5)); // set padding

        JScrollPane scrollPane = new JScrollPane(logArea);

        // ===== Bottom Panel (Count + Clear Button) =====
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(new EmptyBorder(5, 5, 5, 10));

        countLabel = new JLabel("Total Logs: 0");
        countLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        countLabel.setHorizontalAlignment(SwingConstants.LEFT);

        clearButton = new JButton("Clear Logs");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));

        clearButton.addActionListener(this);

        bottomPanel.add(countLabel, BorderLayout.WEST);
        bottomPanel.add(clearButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loadLogsFromFile(); // init logs from existing file
        updateCountLabel();

        setVisible(true);
    }

    public void addLog(String text) {
        // add log to List, Log area, File
        logsList.add(text);
        logArea.append(text + "\n");

        updateCountLabel();

        writeToFile(text);
    }

    private void updateCountLabel() {
        countLabel.setText("Total Logs: " + logsList.size());
    }

    private void clearLogs() {
        logsList.clear();
        logArea.setText("");
        updateCountLabel();

        // Clear file content
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(""); // overwrite with empty content
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to clear log file."
            );
        }
    }

    private void writeToFile(String text) {
        // Write 1 text line to file
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            writer.write(text);
            writer.newLine();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Something went wrong while writing file, Try again later.");
        }
    }

    private void loadLogsFromFile() {
        // load exist log file and append to log area
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return; // no file yet
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = reader.readLine()) != null) {
                logsList.add(line);
                logArea.append(line + "\n");
            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "We not found your logs file.");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Something went wrong while loading file, Try again later.");

        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource().equals(clearButton)) {
            clearLogs();
        }
    }
}
