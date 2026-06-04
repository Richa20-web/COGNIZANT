public class MethodOverloading {
    
    // Method to add two integers
    public static int add(int a, int b) {
        return a + b;
    }
    
    // Method to add two doubles
    public static double add(double a, double b) {
        return a + b;
    }
    
    // Method to add three integers
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println("=== Method Overloading Demonstration ===");
        
        int sumInts2 = add(5, 10);
        double sumDoubles2 = add(5.5, 10.5);
        int sumInts3 = add(5, 10, 15);
        
        System.out.println("add(5, 10) [Two Integers] = " + sumInts2);
        System.out.println("add(5.5, 10.5) [Two Doubles] = " + sumDoubles2);
        System.out.println("add(5, 10, 15) [Three Integers] = " + sumInts3);
    }
}
