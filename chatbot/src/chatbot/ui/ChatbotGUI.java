package chatbot.ui;

import chatbot.service.ChatbotEngine;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ChatbotGUI extends JFrame {
    private final ChatbotEngine engine = new ChatbotEngine();
    private final JTextPane chatPane = new JTextPane();
    private final JTextField inputField = new JTextField();
    private final StyledDocument doc;

    public ChatbotGUI() {
        setTitle("🤖 AI Chatbot - Nova");
        setSize(750, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(30, 30, 60));
        JLabel title = new JLabel("🤖 Nova - Your AI Assistant");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Chat area (styled text)
        chatPane.setEditable(false);
        chatPane.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        chatPane.setBackground(new Color(245, 245, 245));
        doc = chatPane.getStyledDocument();

        JScrollPane scroll = new JScrollPane(chatPane);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scroll, BorderLayout.CENTER);

        // Input panel
        JPanel bottom = new JPanel(new BorderLayout(8,8));
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 200), 2, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));

        JButton sendBtn = new JButton("Send");
        JButton helpBtn = new JButton("Help");

        styleButton(sendBtn, new Color(70, 130, 180));
        styleButton(helpBtn, new Color(100, 149, 237));

        bottom.add(inputField, BorderLayout.CENTER);

        JPanel rightBtns = new JPanel(new GridLayout(1,2,8,8));
        rightBtns.add(helpBtn);
        rightBtns.add(sendBtn);
        bottom.add(rightBtns, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        // Welcome message
        appendBot("Hello! 👋 I’m Nova, your AI chatbot. Ask me about AI, NLP, or Java projects!");

        // Actions
        sendBtn.addActionListener(e -> sendMessage());
        helpBtn.addActionListener(e -> appendBot(engine.respond("help")));

        inputField.addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) sendMessage();
            }
        });
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8,15,8,15));
    }

    private void sendMessage() {
        String user = inputField.getText().trim();
        if (user.isEmpty()) return;
        appendUser(user);
        inputField.setText("");

        String reply = engine.respond(user);
        appendBot(reply);
    }

    private void appendUser(String text) {
        appendMessage("You: " + text + "\n", new Color(0, 102, 204), Font.BOLD);
    }

    private void appendBot(String text) {
        appendMessage("Nova 🤖: " + text + "\n\n", new Color(34, 139, 34), Font.PLAIN);
    }

    private void appendMessage(String msg, Color color, int style) {
        SimpleAttributeSet attr = new SimpleAttributeSet();
        StyleConstants.setForeground(attr, color);
        StyleConstants.setBold(attr, style == Font.BOLD);
        try {
            doc.insertString(doc.getLength(), msg, attr);
            chatPane.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatbotGUI().setVisible(true));
    }
}
