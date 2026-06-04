public class BytecodeDemo {
    
    // A simple method to demonstrate basic JVM stack operations
    public int calculate(int a, int b) {
        int sum = a + b;
        int product = sum * 2;
        return product;
    }

    public static void main(String[] args) {
        BytecodeDemo demo = new BytecodeDemo();
        int result = demo.calculate(10, 20);
        System.out.println("Calculation Result: " + result);
    }
}
