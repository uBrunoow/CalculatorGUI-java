import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorGUI extends JFrame implements ActionListener {

    final JTextField display;
    final CalculatorLogic logic;

    public CalculatorGUI() {
        setTitle("Calculadora Java");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null); // Centraliza a janela
        setLayout(new BorderLayout());

        logic = new CalculatorLogic();

        // Display
        display = new JTextField(logic.getCurrentInput());
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        // Painel de botões
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5)); // 5 linhas, 4 colunas, espaçamento

        String[] buttonLabels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(this);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]")) {
            display.setText(logic.handleDigit(command));
        } else if (command.matches("[+\\-*/]")) {
            logic.handleOperator(command.charAt(0));
            display.setText(logic.getCurrentInput()); // Clear display or show current result
        } else if (command.equals("=")) {
            String result = logic.calculateResult();
            display.setText(result);
        } else if (command.equals("C")) {
            display.setText(logic.resetCalculator());
        }
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            new CalculatorGUI().setVisible(true);
        });
    }
}

