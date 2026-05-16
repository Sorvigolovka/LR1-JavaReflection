package task2;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ObjectInspector {

    public static void inspect(Object obj) {
        if (obj == null) {
            System.out.println("Object is null");
            return;
        }

        Class<?> cls = obj.getClass();
        System.out.println("Real type: " + cls.getName());
        System.out.println("\nObject state:");

        // Show all declared fields with values
        Field[] fields = cls.getDeclaredFields();
        for (Field f : fields) {
            f.setAccessible(true);
            try {
                System.out.println("  " + f.getType().getSimpleName() + " " +
                        f.getName() + " = " + f.get(obj));
            } catch (IllegalAccessException e) {
                System.out.println("  " + f.getName() + " = [inaccessible]");
            }
        }

        // Collect public methods without parameters
        List<Method> callableMethods = new ArrayList<>();
        Method[] methods = cls.getDeclaredMethods();
        for (Method m : methods) {
            if (Modifier.isPublic(m.getModifiers()) && m.getParameterCount() == 0) {
                callableMethods.add(m);
            }
        }

        System.out.println("\nPublic methods (no parameters):");
        for (int i = 0; i < callableMethods.size(); i++) {
            Method m = callableMethods.get(i);
            System.out.println("  " + (i + 1) + ") " +
                    m.getReturnType().getSimpleName() + " " + m.getName() + "()");
        }

        // Let user choose and invoke
        Scanner in = new Scanner(System.in);
        System.out.print("\nEnter method number to invoke [1.." +
                callableMethods.size() + "]: ");
        int choice = in.nextInt();
        if (choice >= 1 && choice <= callableMethods.size()) {
            Method selected = callableMethods.get(choice - 1);
            try {
                Object result = selected.invoke(obj);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.out.println("Error invoking method: " + e.getMessage());
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void main(String[] args) {
        MyTestClass testObj = new MyTestClass(7, "Demo");
        System.out.println("--- Object Inspector ---\n");
        inspect(testObj);
    }
}
