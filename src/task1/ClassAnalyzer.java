package task1;

import java.lang.reflect.*;

public class ClassAnalyzer {

    public static String analyze(Object input) {
        Class<?> cls;
        if (input instanceof String) {
            try {
                cls = Class.forName((String) input);
            } catch (ClassNotFoundException e) {
                return "Class not found: " + input;
            }
        } else if (input instanceof Class) {
            cls = (Class<?>) input;
        } else {
            return "Invalid input: expected String or Class";
        }
        return buildDescription(cls);
    }

    private static String buildDescription(Class<?> cls) {
        StringBuilder sb = new StringBuilder();

        if (cls.isPrimitive()) {
            sb.append("Primitive type: ").append(cls.getName()).append("\n");
            return sb.toString();
        }

        if (cls.isArray()) {
            sb.append("Array type: ").append(cls.getName()).append("\n");
            sb.append("Component type: ").append(cls.getComponentType().getName()).append("\n");
            return sb.toString();
        }

        // Package
        Package pkg = cls.getPackage();
        if (pkg != null) {
            sb.append("package ").append(pkg.getName()).append(";\n\n");
        }

        // Modifiers, name, superclass, interfaces
        int mod = cls.getModifiers();
        sb.append(Modifier.toString(mod));
        sb.append(cls.isInterface() ? " interface " : " class ");
        sb.append(cls.getSimpleName());

        Class<?> superCls = cls.getSuperclass();
        if (superCls != null && superCls != Object.class) {
            sb.append(" extends ").append(superCls.getSimpleName());
        }

        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            sb.append(cls.isInterface() ? " extends " : " implements ");
            for (int i = 0; i < interfaces.length; i++) {
                if (i > 0) sb.append(", ");
                sb.append(interfaces[i].getSimpleName());
            }
        }
        sb.append(" {\n");

        // Fields
        Field[] fields = cls.getDeclaredFields();
        if (fields.length > 0) {
            sb.append("\n  // Fields\n");
            for (Field f : fields) {
                sb.append("  ").append(Modifier.toString(f.getModifiers()));
                sb.append(" ").append(f.getType().getSimpleName());
                sb.append(" ").append(f.getName()).append(";\n");
            }
        }

        // Constructors
        Constructor<?>[] constructors = cls.getDeclaredConstructors();
        if (constructors.length > 0) {
            sb.append("\n  // Constructors\n");
            for (Constructor<?> c : constructors) {
                sb.append("  ").append(Modifier.toString(c.getModifiers()));
                sb.append(" ").append(cls.getSimpleName()).append("(");
                appendParams(sb, c.getParameterTypes());
                sb.append(");\n");
            }
        }

        // Methods
        Method[] methods = cls.getDeclaredMethods();
        if (methods.length > 0) {
            sb.append("\n  // Methods\n");
            for (Method m : methods) {
                sb.append("  ").append(Modifier.toString(m.getModifiers()));
                sb.append(" ").append(m.getReturnType().getSimpleName());
                sb.append(" ").append(m.getName()).append("(");
                appendParams(sb, m.getParameterTypes());
                sb.append(");\n");
            }
        }

        sb.append("}\n");
        return sb.toString();
    }

    private static void appendParams(StringBuilder sb, Class<?>[] params) {
        for (int i = 0; i < params.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(params[i].getSimpleName()).append(" par").append(i);
        }
    }

    public static void main(String[] args) {
        java.util.Scanner in = new java.util.Scanner(System.in);
        System.out.print("Enter full class name (e.g. java.lang.String): ");
        String className = in.nextLine().trim();
        System.out.println();
        System.out.println(analyze(className));
    }
}
