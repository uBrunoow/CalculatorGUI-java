public class CalculatorLogic {
    private String currentInput = "0";
    private int firstOperand = 0;
    private char operator = ' ';
    private boolean newNumberStarted = true;
    private boolean calculated = false;
    public String handleDigit(String digit) {
        if (newNumberStarted || currentInput.equals("0")) {
            currentInput = digit;
            newNumberStarted = false;
            calculated = false;
        } else if (currentInput.length() < 3) {
            currentInput += digit;
        }
        return currentInput;
    }
    public void handleOperator(char op) {
        if (!calculated) {
            if (operator != ' ') {
                calculateResult();
            }
            firstOperand = Integer.parseInt(currentInput);
        }
        operator = op;
        newNumberStarted = true;
        calculated = false;
    }
    public String calculateResult() {
        if (operator == ' ' || newNumberStarted) {
            return currentInput; // No operation or second operand not entered yet
        }
        int secondOperand = Integer.parseInt(currentInput);
        int result = 0;
        switch (operator) {
            case '+':
                result = firstOperand + secondOperand;
                break;
            case '-':
                result = firstOperand - secondOperand;
                break;
            case '*':
                result = firstOperand * secondOperand;
                break;
            case '/':
                if (secondOperand != 0) {
                    result = firstOperand / secondOperand; // Divisão inteira
                } else {
                    resetCalculator();
                    return "Erro";
                }
                break;
        }
        currentInput = String.valueOf(result);
        System.out.println("Resultado: " + result);
        firstOperand = result; // Resultado se torna o primeiro operando para a próxima operação
        operator = ' ';
        newNumberStarted = true;
        calculated = true;
        return currentInput;
    }
    public String resetCalculator() {
        currentInput = "0";
        firstOperand = 0;
        operator = ' ';
        newNumberStarted = true;
        calculated = false;
        System.out.println("Calculadora resetada.");
        return currentInput;
    }
    public String getCurrentInput() {
        return currentInput;
    }
}
