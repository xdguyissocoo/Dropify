package com.dropify.desktop;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import java.net.ServerSocket;
import java.net.Socket;

public class DropifyDesktop extends JFrame implements ActionListener {

    private OutputStream outputStream;
    private InputStream inputStream;

    // Color constants for the dark theme
    Color darkBg = new Color(0x0f0f23);
    Color accentPurple = new Color(0x6a0dad);
    Color accentBlue = new Color(0x3b82f6);
    Color accentGreen = new Color(0x10b981);
    Color accentRed = new Color(0xef4444);
    Color textColor = new Color(0xf8fafc);
    
    private JTextField codeField;
    private JTextArea logArea;
    private JLabel statusLabel;
    private JButton generateBtn, connectBtn, sendBtn, receiveBtn;
    private JComboBox<String> platformCombo;
    
    public DropifyDesktop() {
        setTitle("Dropify - Desktop Edition");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        getContentPane().setBackground(darkBg);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(darkBg);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel title = new JLabel("Dropify");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(accentPurple);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(title);
        mainPanel.add(Box.createRigidArea(new Dimension(20, 20)));
        
        JLabel modeLabel = new JLabel("Select Mode:");
        modeLabel.setForeground(textColor);
        modeLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        mainPanel.add(modeLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(20, 10)));
        
        String[] platforms = {"Nearby Sharing", "Sharing Code", "QR Sharing", "Desktop Transfer"};
        platformCombo = new JComboBox<>(platforms);
        platformCombo.setBackground(accentPurple);
        platformCombo.setForeground(Color.WHITE);
        platformCombo.setMaximumSize(new Dimension(180, 30));
        mainPanel.add(platformCombo);
        mainPanel.add(Box.createRigidArea(new Dimension(20, 20)));
        
        codeField = new JTextField();
        codeField.setBackground(Color.WHITE);
        codeField.setForeground(Color.BLACK);
        codeField.setEditable(false);
        codeField.setMaximumSize(new Dimension(200, 30));
        
        generateBtn = new JButton("Generate Code");
        generateBtn.setBackground(accentBlue);
        generateBtn.setForeground(Color.WHITE);
        generateBtn.setFocusPainted(false);
        generateBtn.addActionListener(this);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(darkBg);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        connectBtn = new JButton("Connect");
        connectBtn.setBackground(accentPurple);
        connectBtn.setForeground(Color.WHITE);
        connectBtn.setFocusPainted(false);
        connectBtn.addActionListener(this);
        
        sendBtn = new JButton("Send Files");
        sendBtn.setBackground(accentGreen);
        sendBtn.setForeground(Color.WHITE);
        sendBtn.setFocusPainted(false);
        sendBtn.addActionListener(this);
        
        receiveBtn = new JButton("Receive Files");
        receiveBtn.setBackground(accentRed);
        receiveBtn.setForeground(Color.WHITE);
        receiveBtn.setFocusPainted(false);
        receiveBtn.addActionListener(this);
        
        buttonPanel.add(generateBtn);
        buttonPanel.add(connectBtn);
        buttonPanel.add(sendBtn);
        buttonPanel.add(receiveBtn);
        
        mainPanel.add(codeField);
        mainPanel.add(Box.createRigidArea(new Dimension(20, 10)));
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(20, 20)));
        
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(Color.BLACK);
        logArea.setForeground(new Color(0xa3e635));
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setRows(12);
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setPreferredSize(new Dimension(460, 200));
        scrollPane.getViewport().setBackground(Color.BLACK);
        mainPanel.add(scrollPane);
        
        add(mainPanel);
        
        log("Dropify Desktop started");
        log("Mode: Desktop Transfer - Ready for file sharing");
    }
    
    private void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == generateBtn) {
            generateCode();
        } else if (e.getSource() == connectBtn) {
            connectDevice();
        } else if (e.getSource() == sendBtn) {
            sendFiles();
        } else if (e.getSource() == receiveBtn) {
            receiveFiles();
        }
    }
    
    private void generateCode() {
        Random rand = new Random();
        String code = String.format("%06d", rand.nextInt(900000) + 100000);
        codeField.setText(code);
        log("Generated sharing code: " + code);
        statusLabel.setText("Code generated: " + code);
    }
    
    private void connectDevice() {
        String code = codeField.getText().trim();
        if (code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please generate a code first");
            return;
        }
        log("Connecting with code: " + code);
        statusLabel.setText("Connecting with code: " + code);
    }
    
    private void sendFiles() {
        JFileChooser chooser = new JFileChooser();
        chooser.setMultiSelectionEnabled(true);
        
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File[] files = chooser.getSelectedFiles();
            log("Selected " + files.length + " file(s) to send");
            statusLabel.setText("Sending " + files.length + " file(s)");
        }
    }
    
    private void receiveFiles() {
        log("Waiting for incoming file transfer...");
        statusLabel.setText("Waiting for incoming transfer");
        try {
            ServerSocket server = new ServerSocket(5000);
            log("Server started on port 5000, waiting for connection...");
            Socket client = server.accept();
            log("Device connected!");
            
            outputStream = client.getOutputStream();
            inputStream = client.getInputStream();
            
            new Thread(() -> {
                try {
                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        String data = new String(buffer, 0, bytesRead, "UTF-8");
                        log("Received: " + data);
                    }
                    inputStream.close();
                    outputStream.close();
                    client.close();
                    server.close();
                    log("Transfer complete");
                } catch (IOException ex) {
                    log("Transfer error: " + ex.getMessage());
                }
            }).start();
            
            server.close();
        } catch (IOException ex) {
            log("Server error: " + ex.getMessage());
        }
    }
    
    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> {
            new DropifyDesktop().setVisible(true);
        });
    }
}