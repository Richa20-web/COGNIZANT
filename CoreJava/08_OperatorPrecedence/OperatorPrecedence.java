public class OperatorPrecedence {
    public static void main(String[] args) {
        System.out.println("=== Operator Precedence Demonstration ===");

        // Expression 1: default precedence of * over +
        int expr1 = 10 + 5 * 2; 
        System.out.println("Expression 1: 10 + 5 * 2 = " + expr1);
        System.out.println("Explanation: '*' has higher precedence than '+'. Thus, 5 * 2 is evaluated first (10), then added to 10.");

        System.out.println();

        // Expression 2: parenthesis overriding default precedence
        int expr2 = (10 + 5) * 2;
        System.out.println("Expression 2: (10 + 5) * 2 = " + expr2);
        System.out.println("Explanation: Parentheses '()' have the highest precedence. Thus, 10 + 5 is evaluated first (15), then multiplied by 2.");

        System.out.println();

        // Expression 3: complex precedence (multiplicative, additive, modulus)
        int expr3 = 100 - 25 * 3 % 4 + 12 / 3;
        System.out.println("Expression 3: 100 - 25 * 3 % 4 + 12 / 3 = " + expr3);
        System.out.println("Explanation: ");
        System.out.println("  1. Evaluate '*', '%', '/' from left to right:");
        System.out.println("     - 25 * 3 = 75");
        System.out.println("     - 75 % 4 = 3 (since 75 = 18 * 4 + 3)");
        System.out.println("     - 12 / 3 = 4");
        System.out.println("  2. Replace in expression: 100 - 3 + 4");
        System.out.println("  3. Evaluate '-' and '+' from left to right:");
        System.out.println("     - 100 - 3 = 97");
        System.out.println("     - 97 + 4 = 101");
    }
}
