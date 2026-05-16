package task5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

/**
 * Interface for functions that can be evaluated.
 */
interface Evaluatable {
    double evalf(double x);
}

/**
 * Function: exp(-|a|*x) * sin(x)
 */
class ExpSinFunction implements Evaluatable {
    private final double a;

    public ExpSinFunction(double a) {
        this.a = a;
    }

    @Override
    public double evalf(double x) {
        return Math.exp(-Math.abs(a) * x) * Math.sin(x);
    }

    @Override
    public String toString() {
        return "Exp(-|" + a + "| * x) * sin(x)";
    }
}

/**
 * Function: x * x
 */
class SquareFunction implements Evaluatable {
    @Override
    public double evalf(double x) {
        return x * x;
    }

    @Override
    public String toString() {
        return "x * x";
    }
}

/**
 * Profiling handler: measures execution time of methods.
 */
class ProfilingHandler implements InvocationHandler {
    private final Object target;

    public ProfilingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        long startTime = System.nanoTime();
        Object result = method.invoke(target, args);
        long endTime = System.nanoTime();

        if (method.getName().equals("evalf")) {
            System.out.println("[" + target + "]." + method.getName() +
                    " took " + (endTime - startTime) + " ns");
        }
        return result;
    }
}

/**
 * Tracing handler: logs method name, arguments, and return value.
 */
class TracingHandler implements InvocationHandler {
    private final Object target;

    public TracingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Object result = method.invoke(target, args);

        if (method.getName().equals("evalf")) {
            System.out.println("[" + target + "]." + method.getName() +
                    "(" + (args != null ? Arrays.toString(args) : "") +
                    ") = " + result);
        }
        return result;
    }
}

public class ProxyDemo {

    @SuppressWarnings("unchecked")
    private static <T> T createProxy(Class<T> iface, InvocationHandler handler) {
        return (T) Proxy.newProxyInstance(
                iface.getClassLoader(),
                new Class<?>[]{iface},
                handler
        );
    }

    public static void main(String[] args) {
        Evaluatable f1 = new ExpSinFunction(2.5);
        Evaluatable f2 = new SquareFunction();
        double x = 1.0;

        // Direct calls
        System.out.println("F1: " + f1.evalf(x));
        System.out.println("F2: " + f2.evalf(x));
        System.out.println();

        // Profiling proxy
        Evaluatable profilingF1 = createProxy(Evaluatable.class, new ProfilingHandler(f1));
        System.out.println("F1: " + profilingF1.evalf(x));

        // Tracing proxy
        Evaluatable tracingF1 = createProxy(Evaluatable.class, new TracingHandler(f1));
        System.out.println("F1: " + tracingF1.evalf(x));
        System.out.println();

        // Profiling proxy for f2
        Evaluatable profilingF2 = createProxy(Evaluatable.class, new ProfilingHandler(f2));
        System.out.println("F2: " + profilingF2.evalf(x));

        // Tracing proxy for f2
        Evaluatable tracingF2 = createProxy(Evaluatable.class, new TracingHandler(f2));
        System.out.println("F2: " + tracingF2.evalf(x));
    }
}
