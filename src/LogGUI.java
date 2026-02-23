import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class LogGUI extends JFrame {
    private JTextArea logArea;
    private JLabel countLabel;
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

        // ===== Count logs label =====
        countLabel = new JLabel("Total Logs: 0");
        countLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        countLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        countLabel.setBorder(new EmptyBorder(5, 5, 5, 10)); // set padding

        add(scrollPane, BorderLayout.CENTER);
        add(countLabel, BorderLayout.SOUTH);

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
}
