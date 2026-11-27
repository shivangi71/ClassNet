
package teacher;

import network.Server;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.URL;

public class Teacher {

    Server server;

    public void showWindow() {

        JFrame frame = new JFrame("ClassNet - Teacher Dashboard");
        URL iconURL = Teacher.class.getResource("/logo.png");

if (iconURL != null) {
    frame.setIconImage(new ImageIcon(iconURL).getImage());
}
        frame.setSize(700, 450);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel(
            "Teacher Dashboard",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(40, 65, 100));

        frame.add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(3, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JButton startServer = new JButton("Start Server");
        JButton announcement = new JButton("Send Announcement");
        JButton mcq = new JButton("Ask MCQ");
        JButton countdown = new JButton("Start Countdown");
        JButton results = new JButton("Show Live Results");
        JButton notes = new JButton("Send Files / Notes");

        panel.add(startServer);
        panel.add(announcement);
        panel.add(mcq);
        panel.add(countdown);
        panel.add(results);
        panel.add(notes);

        frame.add(panel, BorderLayout.CENTER);

        // Start Server
        startServer.addActionListener(e -> {

            if (server != null) {
                JOptionPane.showMessageDialog(frame, "Server is already running.");
                return;
            }

            server = new Server();
            server.startServer();

            JOptionPane.showMessageDialog(
                frame, "Classroom Server Started on Port 5000"
            );
        });

        // Send Announcement
        announcement.addActionListener(e -> {

            if (server == null) {
                JOptionPane.showMessageDialog(frame, "Start server first.");
                return;
            }

            String message = JOptionPane.showInputDialog(
                frame, "Enter Announcement:"
            );

            if (message != null && !message.trim().isEmpty()) {
                server.sendAnnouncement(message);
                JOptionPane.showMessageDialog(frame, "Announcement Sent.");
            }
        });

        // Ask MCQ
        mcq.addActionListener(e -> {

            if (server == null) {
                JOptionPane.showMessageDialog(frame, "Start server first.");
                return;
            }

            String question = JOptionPane.showInputDialog(frame, "Enter Question:");
            if (question == null || question.trim().isEmpty()) return;

            String a = JOptionPane.showInputDialog(frame, "Enter Option A:");
            if (a == null || a.trim().isEmpty()) return;

            String b = JOptionPane.showInputDialog(frame, "Enter Option B:");
            if (b == null || b.trim().isEmpty()) return;

            String c = JOptionPane.showInputDialog(frame, "Enter Option C:");
            if (c == null || c.trim().isEmpty()) return;

            String d = JOptionPane.showInputDialog(frame, "Enter Option D:");
            if (d == null || d.trim().isEmpty()) return;

            String[] options = {"A", "B", "C", "D"};

            int answer = JOptionPane.showOptionDialog(
                frame,
                "Select Correct Answer:",
                "Correct Answer",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
            );

            if (answer == -1) return;

            server.sendMCQ(question, a, b, c, d, answer);

            JOptionPane.showMessageDialog(frame, "MCQ Sent Successfully.");
        });

        // Start Countdown
        countdown.addActionListener(e -> {

            if (server == null) {
                JOptionPane.showMessageDialog(frame, "Start server first.");
                return;
            }

            String value = JOptionPane.showInputDialog(
                frame, "Enter Countdown Time in Seconds:"
            );

            if (value == null) return;

            try {

                int seconds = Integer.parseInt(value);

                if (seconds <= 0) {
                    JOptionPane.showMessageDialog(frame, "Enter a positive number.");
                    return;
                }

                server.startCountdown(seconds);

                JOptionPane.showMessageDialog(frame, "Countdown Started.");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid number.");
            }
        });

        // Show Live Results
        results.addActionListener(e -> {

            if (server == null) {
                JOptionPane.showMessageDialog(frame, "Start server first.");
                return;
            }

            JOptionPane.showMessageDialog(
                frame,
                server.showResults(),
                "Live Results",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Send Files / Notes
        notes.addActionListener(e -> {

            if (server == null) {
                JOptionPane.showMessageDialog(frame, "Start server first.");
                return;
            }

            JFileChooser chooser = new JFileChooser();

            chooser.setDialogTitle("Select Notes File");

            if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {

                File file = chooser.getSelectedFile();

                server.sendFile(file);

                JOptionPane.showMessageDialog(
                    frame, "File sent to connected students."
                );
            }
        });

        frame.setVisible(true);
    }
}
