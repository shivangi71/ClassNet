
package student;

import network.Client;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
public class Student {

    Client client;

    public void showWindow() {

        JFrame frame = new JFrame("ClassNet - Student Dashboard");
        URL iconURL = Student.class.getResource("/logo.png");

if (iconURL != null) {
    frame.setIconImage(new ImageIcon(iconURL).getImage());
}
        frame.setSize(700, 450);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel(
            "Student Dashboard",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(40, 65, 100));

        frame.add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));

        panel.setBorder(
            BorderFactory.createEmptyBorder(60, 60, 60, 60)
        );

        JButton joinClass = new JButton("Join Class");
        JButton announcements = new JButton("Receive Announcements");
        JButton answerMCQ = new JButton("Answer Questions");
        JButton downloadNotes = new JButton("Download Notes");

        panel.add(joinClass);
        panel.add(announcements);
        panel.add(answerMCQ);
        panel.add(downloadNotes);

        frame.add(panel, BorderLayout.CENTER);

        // Join Class
        joinClass.addActionListener(e -> {

            String ip = JOptionPane.showInputDialog(
                frame, "Enter Teacher IP Address:"
            );

            if (ip == null || ip.trim().isEmpty()) return;

            String name = JOptionPane.showInputDialog(
                frame, "Enter Your Name:"
            );

            if (name == null || name.trim().isEmpty()) return;

            client = new Client();

            String message = client.joinClass(ip, name);

            JOptionPane.showMessageDialog(frame, message);
        });

        // Receive Announcements
        announcements.addActionListener(e -> {

            if (client == null) {
                JOptionPane.showMessageDialog(frame, "Please join the class first.");
            } else {
                JOptionPane.showMessageDialog(
                    frame, "Connected. Announcements will appear automatically."
                );
            }
        });

        // Answer Questions
        answerMCQ.addActionListener(e -> {

            if (client == null) {
                JOptionPane.showMessageDialog(frame, "Please join the class first.");
            } else {
                JOptionPane.showMessageDialog(
                    frame, "Wait for the teacher to send an MCQ."
                );
            }
        });

        // Download Notes
        downloadNotes.addActionListener(e -> {

            if (client == null) {
                JOptionPane.showMessageDialog(frame, "Please join the class first.");
            } else {
                client.selectDownloadFolder();

                JOptionPane.showMessageDialog(
                    frame, "Selected folder for downloaded notes."
                );
            }
        });

        frame.setVisible(true);
    }
}
