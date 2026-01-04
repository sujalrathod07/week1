import java.awt.*;
import java.awt.event.*;

public class AWTAdvancedCalculator extends Frame implements ActionListener {

    TextField tf1, tf2, tfResult;
    Button bAdd, bSub, bMul, bDiv, bPow, bClear;

    public AWTAdvancedCalculator() {

        setTitle("AWT Advanced Calculator");
        setSize(900, 600);
        setBackground(new Color(25, 25, 25));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font titleFont = new Font("Arial", Font.BOLD, 32);
        Font labelFont = new Font("Arial", Font.BOLD, 18);
        Font textFont = new Font("Arial", Font.PLAIN, 18);
        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        // ---------------------- TITLE ---------------------
        Label title = new Label("AWT Advanced Calculator", Label.CENTER);
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        add(title, gbc);

        // ---------------------- VALUE 1 ---------------------
        gbc.gridwidth = 1;
        Label l1 = new Label("value 1:");
        l1.setForeground(Color.WHITE);
        l1.setFont(labelFont);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(l1, gbc);

        tf1 = new TextField(20);
        tf1.setFont(textFont);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        add(tf1, gbc);

        // ---------------------- VALUE 2 ---------------------
        gbc.gridwidth = 1;
        Label l2 = new Label("value 2:");
        l2.setForeground(Color.WHITE);
        l2.setFont(labelFont);
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(l2, gbc);

        tf2 = new TextField(20);
        tf2.setFont(textFont);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;
        add(tf2, gbc);

        // ---------------------- BUTTON ROW (ADD SUB * /) ---------------------
        bAdd = new Button("ADD");
        bSub = new Button("SUB");
        bMul = new Button("*");
        bDiv = new Button("/");

        Button[] row1 = { bAdd, bSub, bMul, bDiv };

        gbc.gridy = 5;
        gbc.gridwidth = 1;

        for (int i = 0; i < row1.length; i++) {
            row1[i].setFont(buttonFont);
            gbc.gridx = i;
            add(row1[i], gbc);
        }

        // ---------------------- POWER BUTTON ---------------------
        bPow = new Button("^");
        bPow.setFont(buttonFont);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        add(bPow, gbc);

        // ---------------------- CLEAR BUTTON ---------------------
        bClear = new Button("CLEAR");
        bClear.setFont(buttonFont);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 4;
        add(bClear, gbc);

        // ---------------------- RESULT LABEL ---------------------
        gbc.gridwidth = 1;
        Label l3 = new Label("Result:");
        l3.setForeground(Color.WHITE);
        l3.setFont(labelFont);
        gbc.gridx = 0;
        gbc.gridy = 8;
        add(l3, gbc);

        // ---------------------- RESULT FIELD ---------------------
        tfResult = new TextField(20);
        tfResult.setFont(textFont);
        tfResult.setEditable(false);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 4;
        add(tfResult, gbc);

        // LISTENERS
        bAdd.addActionListener(this);
        bSub.addActionListener(this);
        bMul.addActionListener(this);
        bDiv.addActionListener(this);
        bPow.addActionListener(this);
        bClear.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(tf1.getText());
            double b = Double.parseDouble(tf2.getText());
            double r = 0;

            if (e.getSource() == bAdd)
                r = a + b;
            else if (e.getSource() == bSub)
                r = a - b;
            else if (e.getSource() == bMul)
                r = a * b;
            else if (e.getSource() == bDiv) {
                if (b == 0)
                    throw new ArithmeticException("Cannot divide by zero!");
                r = a / b;
            } else if (e.getSource() == bPow)
                r = Math.pow(a, b);
            else if (e.getSource() == bClear) {
                tf1.setText("");
                tf2.setText("");
                tfResult.setText("");
                return;
            }

            tfResult.setText(String.valueOf(r));

        } catch (NumberFormatException ex) {
            tfResult.setText("Invalid input!");
        } catch (ArithmeticException ex) {
            tfResult.setText(ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new AWTAdvancedCalculator();
    }
}
