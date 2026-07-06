import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Calculate {

    private static final Color BG = new Color(14, 20, 38);
    private static final Color CARD = new Color(26, 36, 61);
    private static final Color ACCENT = new Color(56, 189, 248);
    private static final Color TEXT = new Color(229, 231, 235);
    private static final Color MUTED = new Color(148, 163, 184);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculate::createAndShowUI);
    }

    private static void createAndShowUI() {
        JFrame frame = new JFrame("BMI Calculator");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(520, 560);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel("Body Mass Index (BMI)", SwingConstants.CENTER);
        title.setForeground(TEXT);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel subtitle = new JLabel("Enter details to calculate BMI", SwingConstants.CENTER);
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel header = new JPanel(new GridLayout(2, 1, 2, 2));
        header.setBackground(BG);
        header.add(title);
        header.add(subtitle);

        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
        card.setBackground(CARD);
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JTextField ageField = new JTextField();
        JTextField heightField = new JTextField();
        JTextField weightField = new JTextField();

        JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});

        styleField(ageField);
        styleField(heightField);
        styleField(weightField);
        styleCombo(genderBox);

        JLabel ageLabel = label("Age");
        JLabel genderLabel = label("Gender");
        JLabel heightLabel = label("Height (cm)");
        JLabel weightLabel = label("Weight (kg)");

        JLabel resultTitle = new JLabel("Result", SwingConstants.CENTER);
        resultTitle.setForeground(TEXT);
        resultTitle.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel bmiValue = new JLabel("—", SwingConstants.CENTER);
        bmiValue.setForeground(ACCENT);
        bmiValue.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel bmiCategory = new JLabel("Enter values and click Calculate", SwingConstants.CENTER);
        bmiCategory.setForeground(MUTED);
        bmiCategory.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel resultPanel = new JPanel(new GridLayout(3, 1, 6, 6));
        resultPanel.setBackground(CARD);
        resultPanel.add(resultTitle);
        resultPanel.add(bmiValue);
        resultPanel.add(bmiCategory);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 10, 8, 10);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;

        c.gridy = 0;
        card.add(ageLabel, c);
        c.gridy = 1;
        card.add(ageField, c);

        c.gridy = 2;
        card.add(genderLabel, c);
        c.gridy = 3;
        card.add(genderBox, c);

        c.gridy = 4;
        card.add(heightLabel, c);
        c.gridy = 5;
        card.add(heightField, c);

        c.gridy = 6;
        card.add(weightLabel, c);
        c.gridy = 7;
        card.add(weightField, c);

        c.gridy = 8;
        c.insets = new Insets(14, 10, 10, 10);
        card.add(resultPanel, c);

        JButton calcBtn = new JButton("Calculate");
        JButton resetBtn = new JButton("Reset");

        styleButton(calcBtn, ACCENT);
        styleButton(resetBtn, new Color(148, 163, 184));
        resetBtn.setForeground(TEXT);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setBackground(CARD);
        btnRow.add(calcBtn);
        btnRow.add(resetBtn);

        c.gridy = 9;
        c.insets = new Insets(14, 10, 10, 10);
        card.add(btnRow, c);

        calcBtn.addActionListener(e -> {
            String ageText = ageField.getText().trim();
            String heightText = heightField.getText().trim();
            String weightText = weightField.getText().trim();
            String genderText = (String) genderBox.getSelectedItem();

            try {
                if (ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty()) {
                    throw new IllegalArgumentException("Age, Height, and Weight are required.");
                }

                int age = Integer.parseInt(ageText);
                double heightCm = Double.parseDouble(heightText);
                double weightKg = Double.parseDouble(weightText);

                if (age <= 0) throw new IllegalArgumentException("Age must be a positive number.");
                if (heightCm <= 0) throw new IllegalArgumentException("Height must be a positive number.");
                if (weightKg <= 0) throw new IllegalArgumentException("Weight must be a positive number.");

                double heightM = heightCm / 100.0;
                double bmi = weightKg / (heightM * heightM);

                String category = bmiCategory(bmi);

                bmiValue.setText(String.format("%.2f", bmi));
                bmiCategory.setText(category + " (Gender: " + genderText + ")");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid numeric values for Age/Height/Weight.",
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame,
                        ex.getMessage(),
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        });

        resetBtn.addActionListener(e -> {
            ageField.setText("");
            heightField.setText("");
            weightField.setText("");
            genderBox.setSelectedIndex(0);
            bmiValue.setText("—");
            bmiCategory.setText("Enter values and click Calculate");
        });

        JLabel hint = new JLabel(
                "BMI: Under 18.5 | Normal 18.5–24.9 | Over 25–29.9 | Obese ≥ 30",
                SwingConstants.CENTER
        );
        hint.setForeground(MUTED);
        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(BG);
        bottom.setBorder(new EmptyBorder(10, 6, 0, 6));
        bottom.add(hint, BorderLayout.CENTER);

        root.add(header, BorderLayout.NORTH);
        root.add(card, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);

        frame.setContentPane(root);
        frame.setVisible(true);
    }

    private static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(TEXT);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        return l;
    }

    private static void styleField(JTextField field) {
        field.setBackground(new Color(33, 48, 84));
        field.setForeground(TEXT);
        field.setCaretColor(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(56, 189, 248), 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    private static void styleCombo(JComboBox<String> combo) {
        combo.setBackground(new Color(33, 48, 84));
        combo.setForeground(TEXT);
        combo.setBorder(BorderFactory.createLineBorder(new Color(56, 189, 248), 1));

        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus
            ) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setForeground(TEXT);
                lbl.setBackground(new Color(33, 48, 84));
                lbl.setOpaque(true);
                return lbl;
            }
        });
    }

    private static void styleButton(JButton btn, Color accent) {
        btn.setBackground(accent);
        btn.setForeground(new Color(10, 10, 10));
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private static String bmiCategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 24.9) return "Normal";
        if (bmi < 29.9) return "Overweight";
        return "Obese";
    }
}


