import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BMICalculatorV4 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BMI Calculator - Version 4.8 (Modern UI)");

        // 🎨 Gradient background using a custom JPanel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(200, 230, 255),
                        0, getHeight(), new Color(255, 255, 255)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(null);

        // 🏷 Title
        JLabel titleLabel = new JLabel("BMI Calculator");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setBounds(110, 15, 200, 30);
        titleLabel.setForeground(new Color(0, 102, 153));
        backgroundPanel.add(titleLabel);

        // Height Label & Field
        JLabel heightLabel = new JLabel("Height:");
        heightLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        heightLabel.setBounds(40, 60, 100, 25);
        backgroundPanel.add(heightLabel);

        JTextField heightField = new JTextField();
        heightField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        heightField.setBounds(150, 60, 160, 28);
        heightField.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 153), 1, true));
        backgroundPanel.add(heightField);

        // Weight Label & Field
        JLabel weightLabel = new JLabel("Weight:");
        weightLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        weightLabel.setBounds(40, 100, 100, 25);
        backgroundPanel.add(weightLabel);

        JTextField weightField = new JTextField();
        weightField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        weightField.setBounds(150, 100, 160, 28);
        weightField.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 153), 1, true));
        backgroundPanel.add(weightField);

        // Unit Selection
        JRadioButton metricBtn = new JRadioButton("Metric (cm/kg)", true);
        metricBtn.setOpaque(false); // ✅ Fix overlap bug
        metricBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        metricBtn.setBounds(40, 140, 140, 25);

        JRadioButton imperialBtn = new JRadioButton("Imperial (in/lb)");
        imperialBtn.setOpaque(false); // ✅ Fix overlap bug
        imperialBtn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        imperialBtn.setBounds(190, 140, 140, 25);

        ButtonGroup unitGroup = new ButtonGroup();
        unitGroup.add(metricBtn);
        unitGroup.add(imperialBtn);

        backgroundPanel.add(metricBtn);
        backgroundPanel.add(imperialBtn);

        // Calculate Button
        JButton calcButton = new JButton("Calculate");
        calcButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        calcButton.setBackground(new Color(0, 153, 76));
        calcButton.setForeground(Color.WHITE);
        calcButton.setFocusPainted(false);
        calcButton.setBounds(40, 190, 130, 35);
        backgroundPanel.add(calcButton);

        // Reset Button
        JButton resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        resetButton.setBackground(new Color(204, 0, 0));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        resetButton.setBounds(180, 190, 130, 35);
        backgroundPanel.add(resetButton);

        // Result Label
        JLabel resultLabel = new JLabel("Your BMI will appear here.");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        resultLabel.setBounds(40, 240, 300, 25);
        backgroundPanel.add(resultLabel);

        // Category Label
        JLabel categoryLabel = new JLabel("");
        categoryLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        categoryLabel.setBounds(40, 270, 300, 25);
        backgroundPanel.add(categoryLabel);

        // Calculate Button Action
        calcButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double height = Double.parseDouble(heightField.getText());
                    double weight = Double.parseDouble(weightField.getText());
                    double bmi;

                    if (metricBtn.isSelected()) {
                        double heightM = height / 100;
                        bmi = weight / (heightM * heightM);
                    } else {
                        bmi = (weight / (height * height)) * 703;
                    }

                    resultLabel.setText("Your BMI is: " + String.format("%.2f", bmi));

                    String category;
                    Color catColor;
                    if (bmi < 18.5) {
                        category = "Underweight";
                        catColor = Color.BLUE;
                    } else if (bmi < 25) {
                        category = "Normal";
                        catColor = new Color(0, 153, 0);
                    } else if (bmi < 30) {
                        category = "Overweight";
                        catColor = Color.ORANGE;
                    } else {
                        category = "Obese";
                        catColor = Color.RED;
                    }
                    categoryLabel.setText("Category: " + category);
                    categoryLabel.setForeground(catColor);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "Please enter valid numbers for height and weight.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        // Reset Button Action
        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                heightField.setText("");
                weightField.setText("");
                resultLabel.setText("Your BMI will appear here.");
                categoryLabel.setText("");
                metricBtn.setSelected(true);
            }
        });

        // Frame setup
        frame.setSize(370, 360);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Center
        frame.setResizable(false);
        frame.add(backgroundPanel);
        frame.setVisible(true);
    }
}
