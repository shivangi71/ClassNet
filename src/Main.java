
import teacher.Teacher;
import student.Student;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame(
                "ClassNet - LAN Classroom Interaction System"
            );

            // Application Icon
            URL iconURL = Main.class.getResource("/logo.png");

            if (iconURL != null) {
                frame.setIconImage(
                    new ImageIcon(iconURL).getImage()
                );
            }

            frame.setSize(750, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

            frame.getContentPane().setBackground(
                new Color(240, 245, 250)
            );

            frame.setLayout(new BorderLayout());

            // Full ClassNet Logo
            URL logoURL = Main.class.getResource("/ClassNet_logo.png");

            if (logoURL != null) {

                ImageIcon originalLogo = new ImageIcon(logoURL);

                Image scaledLogo = originalLogo.getImage()
                    .getScaledInstance(
                        300, 190, Image.SCALE_SMOOTH
                    );

                JLabel logoLabel = new JLabel(
                    new ImageIcon(scaledLogo),
                    SwingConstants.CENTER
                );

                logoLabel.setAlignmentX(
                    Component.CENTER_ALIGNMENT
                );

                // Heading
                JLabel title = new JLabel(
                    "ClassNet",
                    SwingConstants.CENTER
                );

                title.setFont(
                    new Font("Arial", Font.BOLD, 27)
                );

                title.setForeground(
                    new Color(40, 65, 100)
                );

                title.setAlignmentX(
                    Component.CENTER_ALIGNMENT
                );

                // Subtitle
                JLabel subtitle = new JLabel(
                    "LAN-Based Classroom Interaction System",
                    SwingConstants.CENTER
                );

                subtitle.setFont(
                    new Font("Arial", Font.PLAIN, 17)
                );

                subtitle.setForeground(Color.DARK_GRAY);

                subtitle.setAlignmentX(
                    Component.CENTER_ALIGNMENT
                );

                // Heading Panel
                JPanel headingPanel = new JPanel();

                headingPanel.setLayout(
                    new BoxLayout(
                        headingPanel, BoxLayout.Y_AXIS
                    )
                );

                headingPanel.setBackground(
                    new Color(240, 245, 250)
                );

                headingPanel.add(logoLabel);
                headingPanel.add(
                    Box.createVerticalStrut(5)
                );

                headingPanel.add(title);
                headingPanel.add(
                    Box.createVerticalStrut(5)
                );

                headingPanel.add(subtitle);

                frame.add(
                    headingPanel, BorderLayout.NORTH
                );

            } else {
                System.out.println(
                    "ClassNet logo not found."
                );
            }

            // Buttons
            JButton teacherButton = new JButton("TEACHER");
            JButton studentButton = new JButton("STUDENT");

            Font buttonFont = new Font(
                "Arial", Font.BOLD, 20
            );

            teacherButton.setFont(buttonFont);
            studentButton.setFont(buttonFont);

            teacherButton.setBackground(
                new Color(82, 111, 145)
            );

            teacherButton.setForeground(Color.WHITE);

            studentButton.setBackground(
                new Color(233, 161, 107)
            );

            studentButton.setForeground(Color.WHITE);

            teacherButton.setFocusPainted(false);
            studentButton.setFocusPainted(false);

            teacherButton.setPreferredSize(
                new Dimension(220, 85)
            );

            studentButton.setPreferredSize(
                new Dimension(220, 85)
            );

            // Button Panel
            JPanel buttonPanel = new JPanel(
                new FlowLayout(
                    FlowLayout.CENTER, 50, 35
                )
            );

            buttonPanel.setBackground(
                new Color(240, 245, 250)
            );

            buttonPanel.add(teacherButton);
            buttonPanel.add(studentButton);

            frame.add(
                buttonPanel, BorderLayout.CENTER
            );

            // Footer
            JLabel footer = new JLabel(
                "Connect • Communicate • Collaborate",
                SwingConstants.CENTER
            );

            footer.setFont(
                new Font("Arial", Font.ITALIC, 14)
            );

            footer.setBorder(
                BorderFactory.createEmptyBorder(
                    10, 10, 20, 10
                )
            );

            frame.add(footer, BorderLayout.SOUTH);

            // Teacher Button
            teacherButton.addActionListener(e -> {
                Teacher teacher = new Teacher();
                teacher.showWindow();
            });

            // Student Button
            studentButton.addActionListener(e -> {
                Student student = new Student();
                student.showWindow();
            });

            frame.setVisible(true);
        });
    }
}
