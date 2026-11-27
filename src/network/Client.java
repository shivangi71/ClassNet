
package network;

import java.net.*;
import java.io.*;
import javax.swing.*;
import java.awt.*;

public class Client {

    DataOutputStream output;

    File downloadFolder = new File(
        System.getProperty("user.home"), "Downloads"
    );

    public String joinClass(String ip, String name) {

        try {

            Socket socket = new Socket(ip, 5000);

            output = new DataOutputStream(socket.getOutputStream());

            DataInputStream input =
                new DataInputStream(socket.getInputStream());

            output.writeUTF(name);
            output.flush();

            String type = input.readUTF();
            String message = input.readUTF();

            System.out.println("Connected to classroom.");
            System.out.println(message);

            Thread receiveThread = new Thread(() -> {

                try {

                    while (true) {

                        String received = input.readUTF();

                        if (received.equals("ANNOUNCEMENT")) {

                            String announcement = input.readUTF();

                            System.out.println(
                                "Announcement received: " + announcement
                            );

                            JOptionPane.showMessageDialog(
                                null, announcement,
                                "Teacher Announcement",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        else if (received.equals("MCQ")) {

                            String question = input.readUTF();

                            String[] options = {
                                input.readUTF(),
                                input.readUTF(),
                                input.readUTF(),
                                input.readUTF()
                            };

                            System.out.println("MCQ received: " + question);

                            int answer = JOptionPane.showOptionDialog(
                                null,
                                question,
                                "Answer MCQ",
                                JOptionPane.DEFAULT_OPTION,
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                options,
                                options[0]
                            );

                            if (answer != -1) {

                                sendAnswer(answer);

                                System.out.println(
                                    "MCQ answer sent: " + (answer + 1)
                                );
                            }
                        }

                        else if (received.equals("COUNTDOWN")) {

                            int seconds = Integer.parseInt(input.readUTF());

                            System.out.println(
                                "Countdown received: " + seconds + " seconds"
                            );

                            showCountdown(seconds);
                        }

                        else if (received.equals("FILE")) {

                            String fileName = input.readUTF();
                            long fileSize = input.readLong();

                            File file = new File(downloadFolder, fileName);

                            FileOutputStream fileOutput =
                                new FileOutputStream(file);

                            byte[] buffer = new byte[4096];
                            long remaining = fileSize;

                            while (remaining > 0) {

                                int count = input.read(
                                    buffer, 0,
                                    (int) Math.min(buffer.length, remaining)
                                );

                                if (count == -1) {
                                    throw new IOException(
                                        "File transfer interrupted."
                                    );
                                }

                                fileOutput.write(buffer, 0, count);
                                remaining -= count;
                            }

                            fileOutput.close();

                            System.out.println(
                                "Notes downloaded: " + file.getName()
                            );

                            JOptionPane.showMessageDialog(
                                null,
                                "Notes downloaded:\n" + file.getAbsolutePath()
                            );
                        }
                    }

                } catch (IOException e) {

                    System.out.println("Disconnected from classroom.");
                }
            });

            receiveThread.start();

            return message;

        } catch (IOException e) {

            return "Unable to connect to classroom. Check IP and server.";
        }
    }

    public void sendAnswer(int answer) {

        try {

            output.writeUTF("ANSWER");
            output.writeInt(answer);
            output.flush();

        } catch (IOException e) {

            System.out.println("Unable to send answer.");
        }
    }

    public void selectDownloadFolder() {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        chooser.setDialogTitle("Select Notes Download Folder");

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {

            downloadFolder = chooser.getSelectedFile();

            System.out.println(
                "Download folder selected: " + downloadFolder.getAbsolutePath()
            );
        }
    }

    public void showCountdown(int seconds) {

        SwingUtilities.invokeLater(() -> {

            JDialog dialog = new JDialog();

            JLabel label = new JLabel("", SwingConstants.CENTER);

            label.setFont(new Font("Arial", Font.BOLD, 25));

            dialog.add(label);
            dialog.setSize(300, 150);
            dialog.setLocationRelativeTo(null);
            dialog.setTitle("Class Countdown");
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

            Timer timer = new Timer(1000, null);

            final int[] time = {seconds};

            label.setText("Time: " + time[0] + " seconds");

            timer.addActionListener(e -> {

                time[0]--;

                if (time[0] <= 0) {

                    timer.stop();
                    label.setText("Time's Up!");

                } else {

                    label.setText("Time: " + time[0] + " seconds");
                }
            });

            dialog.setVisible(true);
            timer.start();
        });
    }
}
