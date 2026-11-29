
package ArtificialIntelligenceChatbot;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;


    public ChatbotGUI() {

        setTitle("AI Chatbot");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));


        JLabel heading = new JLabel(
                "AI CHATBOT",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(
                new EmptyBorder(15, 10, 15, 10)
        );

        add(heading, BorderLayout.NORTH);


        chatArea = new JTextArea();

        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        scrollPane.setBorder(
                new EmptyBorder(0, 10, 0, 10)
        );

        add(scrollPane, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(
                new BorderLayout(8, 8)
        );

        bottomPanel.setBorder(
                new EmptyBorder(10, 10, 10, 10)
        );

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));

        sendButton = new JButton("Send");

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);


        sendButton.addActionListener(e -> sendMessage());


        inputField.addActionListener(e -> sendMessage());


        appendMessage(
                "Bot",
                "Hello! I am your AI chatbot. Ask me any question."
        );

        setVisible(true);
    }


    private void sendMessage() {

        String userMessage = inputField.getText().trim();

        if (userMessage.isEmpty()) {
            return;
        }

        appendMessage("You", userMessage);

        String botReply = Chatbot.getResponse(userMessage);

        appendMessage("Bot", botReply);

        inputField.setText("");
    }


    private void appendMessage(String sender, String message) {

        chatArea.append(sender + ": " + message + "\n\n");

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength()
        );
    }


    public static void main(String[] args) {

        Chatbot.initializeFAQ();

        SwingUtilities.invokeLater(() -> {
            new ChatbotGUI();
        });
    }
}
