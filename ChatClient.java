import java.io.*;
import java.net.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatClient extends JFrame {
    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private JTextArea textArea;
    private JTextField inputField;
    private String userName;

    public ChatClient(String serverAddress, int port) {
        try {
            socket = new Socket(serverAddress, port);
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

            setTitle("TCP Chat Client");
            setSize(400, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            textArea = new JTextArea();
            textArea.setEditable(false);
            inputField = new JTextField();

            add(new JScrollPane(textArea), BorderLayout.CENTER);
            add(inputField, BorderLayout.SOUTH);

            inputField.addActionListener(e -> sendMessage());

            // Start thread to listen for messages
            new Thread(this::receiveMessages).start();

            // Get username
            String prompt = reader.readLine();
            userName = JOptionPane.showInputDialog(prompt);
            writer.println(userName);

            setTitle("Chat - " + userName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void sendMessage() {
    String message = inputField.getText().trim();
    if (!message.isEmpty()) {
        writer.println(message); // send to server

        // Show message in your own chat window
        if (message.equalsIgnoreCase("exit")) {
            textArea.append("You left the chat.\n");
            inputField.setEditable(false);
        } else {
            textArea.append("You: " + message + "\n"); // add "You:" before your message
        }

        inputField.setText("");
    }
}


    private void receiveMessages() {
        try {
            String message;
            while ((message = reader.readLine()) != null) {
                textArea.append(message + "\n");
            }
        } catch (IOException e) {
            textArea.append("Disconnected from server.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatClient client = new ChatClient("10.45.46.185", 12345); // change IP if needed
            client.setVisible(true);
        });
    }
}