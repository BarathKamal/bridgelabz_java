package com.bridgelabz.dsa_stack_and_queue;

/**
 * Evaluate an expression written in postfix notation.
 * Support integer operands and the operators +, -, *, and /.
 */
public class EvaluatePostfixExpression {
    // Evaluate an expression written in postfix notation.
    public static int evaluate(String expression) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
                for (String token : expression.trim().split("\\s+")) { if (token.matches("-?[0-9]+")) stack.push(Integer.parseInt(token)); else { if (stack.size() < 2) throw new IllegalArgumentException("Invalid postfix expression"); int right = stack.pop(), left = stack.pop(); switch (token) { case "+" -> stack.push(left + right); case "-" -> stack.push(left - right); case "*" -> stack.push(left * right); case "/" -> stack.push(left / right); default -> throw new IllegalArgumentException("Unknown operator"); } } }
                if (stack.size() != 1) throw new IllegalArgumentException("Invalid postfix expression"); return stack.pop();
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(evaluate("5 1 2 + 4 * + 3 -"));
    }
}
