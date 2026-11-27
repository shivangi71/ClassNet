
package network;

import java.net.*;
import java.io.*;
import java.util.Vector;

public class Server {

    Vector<ClientHandler> clients = new Vector<>();

    int totalAnswers = 0;
    int correctAnswers = 0;
    int correctOption = -1;

    public void startServer() {

        Thread thread = new Thread(() -> {

            try {
                ServerSocket serverSocket = new ServerSocket(5000);

                System.out.println("Server started on port 5000");

                while (true) {
                    Socket socket = serverSocket.accept();
                    new Thread(new ClientHandler(socket)).start();
                }

            } catch (IOException e) {
                System.out.println("Server Error: " + e.getMessage());
            }
        });

        thread.start();
    }

    public void sendAnnouncement(String message) {
        for (ClientHandler client : clients) {
            client.sendMessage("ANNOUNCEMENT", message);
        }
    }

    public void sendMCQ(String question, String a, String b,
                        String c, String d, int answer) {

        correctOption = answer;
        totalAnswers = 0;
        correctAnswers = 0;

        for (ClientHandler client : clients) {
            client.sendMCQ(question, a, b, c, d);
        }
    }

    public void startCountdown(int seconds) {
        for (ClientHandler client : clients) {
            client.sendMessage("COUNTDOWN", String.valueOf(seconds));
        }
    }

    public void sendFile(File file) {

        for (ClientHandler client : clients) {
            client.sendFile(file);
        }
    }

    public synchronized void receiveAnswer(int answer) {

        totalAnswers++;

        if (answer == correctOption) {
            correctAnswers++;
        }

        System.out.println("Answer received: " + answer);
    }

    public synchronized String showResults() {

        return "Total Answers: " + totalAnswers
                + "\nCorrect Answers: " + correctAnswers
                + "\nIncorrect Answers: " + (totalAnswers - correctAnswers);
    }

    class ClientHandler implements Runnable {

        Socket socket;
        DataInputStream input;
        DataOutputStream output;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {

            try {

                input = new DataInputStream(socket.getInputStream());
                output = new DataOutputStream(socket.getOutputStream());

                String name = input.readUTF();

                synchronized (clients) {
                    clients.add(this);
                }

                System.out.println(name + " joined the classroom.");

                sendMessage("WELCOME",
                        "Welcome " + name + "! You joined the class.");

                while (true) {

                    String type = input.readUTF();

                    if (type.equals("ANSWER")) {
                        int answer = input.readInt();
                        receiveAnswer(answer);
                    }
                }

            } catch (IOException e) {

                synchronized (clients) {
                    clients.remove(this);
                }

                System.out.println("Student disconnected.");
            }
        }

        synchronized void sendMessage(String type, String message) {

            try {
                output.writeUTF(type);
                output.writeUTF(message);
                output.flush();

            } catch (IOException e) {
                System.out.println("Unable to send message.");
            }
        }

        synchronized void sendMCQ(String question, String a,
                                  String b, String c, String d) {

            try {
                output.writeUTF("MCQ");
                output.writeUTF(question);
                output.writeUTF(a);
                output.writeUTF(b);
                output.writeUTF(c);
                output.writeUTF(d);
                output.flush();

            } catch (IOException e) {
                System.out.println("Unable to send MCQ.");
            }
        }

        synchronized void sendFile(File file) {

            try {

                FileInputStream fileInput = new FileInputStream(file);

                output.writeUTF("FILE");
                output.writeUTF(file.getName());
                output.writeLong(file.length());

                byte[] buffer = new byte[4096];
                int count;

                while ((count = fileInput.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }

                output.flush();
                fileInput.close();

                System.out.println("File sent: " + file.getName());

            } catch (IOException e) {
                System.out.println("File sending failed.");
            }
        }
    }
}
