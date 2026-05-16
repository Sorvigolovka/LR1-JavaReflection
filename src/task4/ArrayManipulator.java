package task4;

import java.lang.reflect.Array;

public class ArrayManipulator {

    /**
     * Creates a 1D array of specified type and length.
     */
    public static Object createArray(Class<?> componentType, int length) {
        return Array.newInstance(componentType, length);
    }

    /**
     * Creates a 2D matrix of specified type and dimensions.
     */
    public static Object createMatrix(Class<?> componentType, int rows, int cols) {
        return Array.newInstance(componentType, rows, cols);
    }

    /**
     * Resizes a 1D array, preserving existing values.
     */
    public static Object resizeArray(Object array, int newLength) {
        Class<?> componentType = array.getClass().getComponentType();
        int oldLength = Array.getLength(array);
        Object newArray = Array.newInstance(componentType, newLength);
        int copyLen = Math.min(oldLength, newLength);
        System.arraycopy(array, 0, newArray, 0, copyLen);
        return newArray;
    }

    /**
     * Resizes a 2D matrix, preserving existing values.
     */
    public static Object resizeMatrix(Object matrix, int newRows, int newCols) {
        int oldRows = Array.getLength(matrix);
        Class<?> componentType = matrix.getClass().getComponentType().getComponentType();
        Object newMatrix = Array.newInstance(componentType, newRows, newCols);

        int copyRows = Math.min(oldRows, newRows);
        for (int i = 0; i < copyRows; i++) {
            Object oldRow = Array.get(matrix, i);
            Object newRow = Array.get(newMatrix, i);
            int oldCols = Array.getLength(oldRow);
            int copyCols = Math.min(oldCols, newCols);
            System.arraycopy(oldRow, 0, newRow, 0, copyCols);
        }
        return newMatrix;
    }

    /**
     * Converts any array or matrix to a readable string.
     */
    public static String arrayToString(Object array) {
        if (array == null) return "null";
        if (!array.getClass().isArray()) return array.toString();

        int length = Array.getLength(array);
        StringBuilder sb = new StringBuilder();

        // Get type name
        Class<?> type = array.getClass();
        String typeName = getTypeName(type);
        sb.append(typeName).append(" = ");

        sb.append("{");
        for (int i = 0; i < length; i++) {
            if (i > 0) sb.append(", ");
            Object elem = Array.get(array, i);
            if (elem != null && elem.getClass().isArray()) {
                // Nested array - recurse for content only
                sb.append(arrayContentToString(elem));
            } else {
                sb.append(elem);
            }
        }
        sb.append("}");
        return sb.toString();
    }

    private static String arrayContentToString(Object array) {
        int length = Array.getLength(array);
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < length; i++) {
            if (i > 0) sb.append(", ");
            Object elem = Array.get(array, i);
            if (elem != null && elem.getClass().isArray()) {
                sb.append(arrayContentToString(elem));
            } else {
                sb.append(elem);
            }
        }
        sb.append("}");
        return sb.toString();
    }

    private static String getTypeName(Class<?> type) {
        if (type.isArray()) {
            Class<?> comp = type.getComponentType();
            if (comp.isArray()) {
                // 2D matrix
                Class<?> innerComp = comp.getComponentType();
                return innerComp.getSimpleName() +
                       "[" + "][" + "]";
            }
            return comp.getSimpleName() + "[]";
        }
        return type.getSimpleName();
    }

    public static void main(String[] args) {
        // 1D arrays
        Object intArr = createArray(int.class, 2);
        System.out.println(arrayToString(intArr));

        Object strArr = createArray(String.class, 3);
        System.out.println(arrayToString(strArr));

        Object dblArr = createArray(Double.class, 5);
        System.out.println(arrayToString(dblArr));

        // 2D matrix
        Object matrix = createMatrix(int.class, 3, 5);
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 5; j++)
                Array.setInt(Array.get(matrix, i), j, i * 10 + j);
        System.out.println("\n" + arrayToString(matrix));

        // Resize to larger
        matrix = resizeMatrix(matrix, 4, 6);
        System.out.println(arrayToString(matrix));

        // Resize rows only
        matrix = resizeMatrix(matrix, 3, 7);
        System.out.println(arrayToString(matrix));

        // Resize to smaller
        matrix = resizeMatrix(matrix, 2, 2);
        System.out.println(arrayToString(matrix));
    }
}
