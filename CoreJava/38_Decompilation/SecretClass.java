public class SecretClass {
    public static void main(String[] args) {
        String greeting = "Hello";
        String target = "World";
        
        // Compiler will optimize string concatenation using StringBuilder or invokedynamic
        String combined = greeting + ", " + target + "!";
        System.out.println(combined);
        
        // Compiler compiles this foreach loop into an iterator or indexed loop
        String[] fruits = {"Apple", "Banana", "Cherry"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }
    }
}
