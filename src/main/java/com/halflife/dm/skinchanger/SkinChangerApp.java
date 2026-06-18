package com.halflife.dm.skinchanger;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class SkinChangerApp {
    private JFrame frame;
    private DefaultListModel<String> listModel;
    private JTextField basePathField;
    private JLabel statusLabel;
    private Timer timer;
    private int currentIndex;
    private JButton startButton;
    private JSpinner intervalSpinner;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SkinChangerApp().createAndShow());
    }

    private void createAndShow() {
        frame = new JFrame("Half-Life DM Skin Changer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));
        basePathField = new JTextField(defaultSkinPath());
        JButton choosePathButton = new JButton("Choose skin folder");
        choosePathButton.addActionListener(e -> chooseBasePath());
        topPanel.add(new JLabel("Skin folder:"), BorderLayout.WEST);
        topPanel.add(basePathField, BorderLayout.CENTER);
        topPanel.add(choosePathButton, BorderLayout.EAST);

        listModel = new DefaultListModel<>();
        JList<String> skinList = new JList<>(listModel);
        skinList.setVisibleRowCount(8);
        JScrollPane listScroll = new JScrollPane(skinList);

        JButton addButton = new JButton("+");
        addButton.setFont(addButton.getFont().deriveFont(Font.BOLD, 18f));
        addButton.addActionListener(this::addSkin);

        intervalSpinner = new JSpinner(new SpinnerNumberModel(8, 1, 120, 1));
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        controlPanel.add(new JLabel("Interval (s):"));
        controlPanel.add(intervalSpinner);
        startButton = new JButton("Start");
        startButton.addActionListener(e -> toggleTimer());
        controlPanel.add(startButton);
        controlPanel.add(addButton);

        statusLabel = new JLabel("Ready.");

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(listScroll, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);
        frame.add(statusLabel, BorderLayout.PAGE_END);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private String defaultSkinPath() {
        String path = "C:\\Program Files (x86)\\Steam\\steamapps\\common\\Half-Life\\valve\\models\\player";
        return path;
    }

    private void chooseBasePath() {
        JFileChooser chooser = new JFileChooser(basePathField.getText());
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            basePathField.setText(chooser.getSelectedFile().getAbsolutePath());
            updateStatus("Skin folder set.");
        }
    }

    private void addSkin(ActionEvent event) {
        JFileChooser chooser = new JFileChooser(basePathField.getText());
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        int result = chooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            listModel.addElement(path);
            updateStatus("Added skin: " + path);
        }
    }

    private void toggleTimer() {
        if (timer == null || !timer.isRunning()) {
            startTimer();
        } else {
            stopTimer();
        }
    }

    private void startTimer() {
        if (listModel.isEmpty()) {
            updateStatus("Add skins first.");
            return;
        }
        int delay = ((Number) intervalSpinner.getValue()).intValue() * 1000;
        timer = new Timer(delay, e -> cycleSkin());
        timer.setInitialDelay(0);
        timer.start();
        startButton.setText("Stop");
        updateStatus("Skin rotation started.");
    }

    private void stopTimer() {
        if (timer != null) {
            timer.stop();
        }
        startButton.setText("Start");
        updateStatus("Stopped.");
    }

    private void cycleSkin() {
        if (listModel.isEmpty()) {
            return;
        }
        String skinPath = listModel.get(currentIndex);
        writeCurrentSkin(skinPath);
        updateStatus("Skin changed to " + skinLabel(skinPath));
        currentIndex = (currentIndex + 1) % listModel.size();
    }

    private String skinLabel(String skinPath) {
        Path path = Paths.get(skinPath);
        return path.getFileName() != null ? path.getFileName().toString() : skinPath;
    }

    private void writeCurrentSkin(String skinPath) {
        Path base = Paths.get(basePathField.getText());
        Path target = base.resolve("current_skin.txt");
        try {
            Files.createDirectories(base);
            Files.write(target, skinPath.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            updateStatus("Unable to write skin file.");
        }
    }

    private void updateStatus(String text) {
        statusLabel.setText(text);
    }
}
