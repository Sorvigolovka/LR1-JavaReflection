package task1;

import javax.swing.*;
import java.awt.*;

public class ClassAnalyzerGUI extends JFrame {

    private JTextField inputField;
    private JTextArea outputArea;

    public ClassAnalyzerGUI() {
        setTitle("Class Analyzer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        topPanel.add(new JLabel("Class name: "), BorderLayout.WEST);
        inputField = new JTextField("java.lang.String");
        topPanel.add(inputField, BorderLayout.CENTER);
        JButton analyzeBtn = new JButton("Analyze");
        topPanel.add(analyzeBtn, BorderLayout.EAST);

        outputArea = new JTextArea();
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        analyzeBtn.addActionListener(e -> {
            String name = inputField.getText().trim();
            outputArea.setText(ClassAnalyzer.analyze(name));
        });

        inputField.addActionListener(e -> analyzeBtn.doClick());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClassAnalyzerGUI().setVisible(true));
    }
}
