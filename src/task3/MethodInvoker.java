package task3;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class MethodInvoker {

    private static final Map<Class<?>, Class<?>> WRAPPER_MAP = new HashMap<>();

    static {
        WRAPPER_MAP.put(int.class, Integer.class);
        WRAPPER_MAP.put(double.class, Double.class);
        WRAPPER_MAP.put(float.class, Float.class);
        WRAPPER_MAP.put(long.class, Long.class);
        WRAPPER_MAP.put(boolean.class, Boolean.class);
        WRAPPER_MAP.put(byte.class, Byte.class);
        WRAPPER_MAP.put(short.class, Short.class);
        WRAPPER_MAP.put(char.class, Character.class);
    }

    public static Object invokeMethod(Object obj, String methodName, Object... params)
            throws FunctionNotFoundException {

        Class<?> cls = obj.getClass();
        Method[] methods = cls.getDeclaredMethods();

        for (Method m : methods) {
            if (!m.getName().equals(methodName)) continue;

            Class<?>[] paramTypes = m.getParameterTypes();
            if (paramTypes.length != params.length) continue;

            boolean match = true;
            for (int i = 0; i < paramTypes.length; i++) {
                if (params[i] == null) continue;
                Class<?> expected = paramTypes[i];
                Class<?> actual = params[i].getClass();
                if (!expected.isAssignableFrom(actual)) {
                    Class<?> wrapper = WRAPPER_MAP.get(expected);
                    if (wrapper == null || !wrapper.isAssignableFrom(actual)) {
                        match = false;
                        break;
                    }
                }
            }

            if (match) {
                try {
                    m.setAccessible(true);
                    return m.invoke(obj, params);
                } catch (Exception e) {
                    throw new FunctionNotFoundException(
                            "Error invoking " + methodName + ": " + e.getCause());
                }
            }
        }

        StringBuilder paramDesc = new StringBuilder("[");
        for (int i = 0; i < params.length; i++) {
            if (i > 0) paramDesc.append(", ");
            paramDesc.append(params[i] == null ? "null" : params[i].getClass().getSimpleName());
        }
        paramDesc.append("]");

        throw new FunctionNotFoundException(
                "Method '" + methodName + "' with types " + paramDesc +
                " not found in " + cls.getSimpleName());
    }

    // Test class
    static class TestClass {
        private double a;

        public TestClass(double a) {
            this.a = a;
        }

        public double calculate(double x) {
            return Math.exp(-Math.abs(a) * x) * Math.sin(x);
        }

        public double calculate(double x, int dummy) {
            return calculate(x);
        }

        @Override
        public String toString() {
            return "TestClass [a=" + a + ", exp(-abs(a)*x)*sin(x)]";
        }
    }

    public static void main(String[] args) {
        TestClass obj = new TestClass(1.0);
        System.out.println(obj);

        try {
            // Call calculate(double)
            Object result = invokeMethod(obj, "calculate", 1.0);
            System.out.println("Types: [double], values: [1]");
            System.out.println("Result: " + result);

            // Call calculate(double, int)
            result = invokeMethod(obj, "calculate", 1.0, 1);
            System.out.println("\nTypes: [double, int], values: [1, 1]");
            System.out.println("Result: " + result);

            // Try non-existent method
            invokeMethod(obj, "nonExistent", 1.0);
        } catch (FunctionNotFoundException e) {
            System.out.println("\nFunctionNotFoundException: " + e.getMessage());
        }
    }
}
