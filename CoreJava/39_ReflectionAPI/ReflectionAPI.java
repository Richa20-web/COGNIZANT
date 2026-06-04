import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

class TargetClass {
    public void greet(String name) {
        System.out.println("Hello, " + name + "! (Invoked dynamically via reflection)");
    }
    
    public int calculateSum(int a, int b) {
        return a + b;
    }
}

public class ReflectionAPI {
    public static void main(String[] args) {
        System.out.println("=== Java Reflection API ===");
        
        try {
            // 1. Load class dynamically by name
            Class<?> clazz = Class.forName("TargetClass");
            System.out.println("Successfully loaded class: " + clazz.getName());
            
            // 2. Inspect and print methods and parameters
            System.out.println("\n--- Inspecting Methods ---");
            Method[] methods = clazz.getDeclaredMethods();
            for (Method method : methods) {
                System.out.print("Method Name: " + method.getName() + " | Return Type: " + method.getReturnType().getSimpleName());
                System.out.print(" | Parameters: ");
                Parameter[] parameters = method.getParameters();
                if (parameters.length == 0) {
                    System.out.print("None");
                } else {
                    for (int i = 0; i < parameters.length; i++) {
                        System.out.print(parameters[i].getType().getSimpleName() + " " + parameters[i].getName());
                        if (i < parameters.length - 1) System.out.print(", ");
                    }
                }
                System.out.println();
            }
            
            // 3. Create instance and invoke methods dynamically
            System.out.println("\n--- Dynamic Method Invocation ---");
            Constructor<?> constructor = clazz.getConstructor();
            Object instance = constructor.newInstance();
            
            // Invoke greet(String)
            Method greetMethod = clazz.getMethod("greet", String.class);
            greetMethod.invoke(instance, "Antigravity");
            
            // Invoke calculateSum(int, int)
            Method sumMethod = clazz.getMethod("calculateSum", int.class, int.class);
            Object sumResult = sumMethod.invoke(instance, 100, 250);
            System.out.println("Dynamic Invocation 'calculateSum(100, 250)' returned: " + sumResult);
            
        } catch (Exception e) {
            System.out.println("Reflection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
