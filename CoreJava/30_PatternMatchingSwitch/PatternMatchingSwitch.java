public class PatternMatchingSwitch {

    // Method checking the object type using switch pattern matching
    public static void checkType(Object obj) {
        if (obj == null) {
            System.out.println("Object is null");
            return;
        }

        // In Java 17 (preview) and Java 21 (final), switch supports pattern matching
        switch (obj) {
            case Integer i -> System.out.println("Object is an Integer: " + i + " (squared: " + (i * i) + ")");
            case String s  -> System.out.println("Object is a String: \"" + s + "\" (length: " + s.length() + ")");
            case Double d  -> System.out.println("Object is a Double: " + d);
            case Boolean b -> System.out.println("Object is a Boolean: " + b);
            default        -> System.out.println("Object is of unknown type: " + obj.getClass().getSimpleName() + " (toString: " + obj + ")");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Pattern Matching for switch ===");
        
        checkType(100);
        checkType("Hello Java!");
        checkType(45.67);
        checkType(true);
        checkType(new java.util.ArrayList<String>());
    }
}
