public class TypeCastingExample {
    public static void main(String[] args) {
        System.out.println("=== Type Casting Demonstration ===");

        // Narrowing Casting (Manual Casting): double to int
        double doubleVal = 9.78;
        int intVal = (int) doubleVal; // Explicit casting
        
        System.out.println("Original double value: " + doubleVal);
        System.out.println("Casted int value (fractional part truncated): " + intVal);

        System.out.println();

        // Widening Casting (Automatic Casting): int to double
        int originalInt = 100;
        double castedDouble = originalInt; // Implicit casting
        
        System.out.println("Original int value: " + originalInt);
        System.out.println("Casted double value: " + castedDouble);
    }
}
