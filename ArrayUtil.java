import java.util.Arrays;

public class ArrayUtil {
    //1 Prints all positive elements of array.
    public static void printPositiveElements(int[] n) {
        if (n == null) {
            return;
        }
        for (int num : n) {
            if (num > 0) {
                System.out.println(num);
            }
        }
    }
    //2 Prints the elements of the short array in reverse order.
    public static void printReverse(short[] s) {
        if (s == null) {
            return;
        }
        for (int i = s.length -1; i >= 0; i--) {
            System.out.println(s[i]);
        }
    }
    //3 Finds and prints the max element of long array.
    public static void printMaxElement(long[] l) {
        if (l == null || l.length == 0) {
            System.out.println("Array is empty");
            return;
        }
        long max = l[0];
        for (int i = 1; i < l.length; i++) {
            if (l[i] > max) {
                max = l[i];
            }
        }
        System.out.println(max);
    }
    //4 Finds and prints the min element of float array.
    public static void printMinElement(float[] f) {
        if (f == null || f.length == 0) {
            System.out.println("Array is empty");
            return;
        }
        float min = f[0];
        for (int i = 1; i < f.length; i++) {
            if (f[i] < min) {
                min = f[i];
            }
        }
        System.out.println(min);
    }
    //5 Copies elements from source array (n) into destination (m).
    public static int[] copyArray(int[] n, int[] m) {
        if (n == null || m == null) {
            return m;
        }
        int length = Math.min(n.length, m.length);
        for (int i = 0; i < length; i++) {
            m[i] = n[i];
        }
        return m;
    }
    //6 Sums elements of 2 arrays with the same size into a 3rd array.
    public static int[] sumArrays(int[] array1, int[] array2) {
        if (array1 == null || array2 == null || array1.length != array2.length) {
            throw new IllegalArgumentException("Arrays can't be 0 and must have the same length");
        }
        int[] array3 = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            array3[i] = array1[i] + array2[i];
        }
        return array3;
    }
    //7 Counts how many times the number k appears in the array.
    public static int countMatches(int[] array, int k) {
        if (array == null) {
            return 0;
        }
        int count = 0;
        for (int num : array) {
            if (num == k) {
                count++;
            }
        }
        return count;
    }
    //8 Prints all unique triplets from the array.
    public static void printUniqueTriplets(int[] array) {
        if (array == null || array.length < 3) {
            return;
        }
        int[] unique = Arrays.stream(array).distinct().toArray();
        for (int i = 0; i < unique.length - 2; i++) {
            for (int j = i + 1; j < unique.length - 1; j++) {
                for (int k = j + 1; k < unique.length; k++) {
                    System.out.println("{" + unique[i] + "," + unique[j] + "," + unique[k] + "}");
                }
            }
        }
    }
    //9 Sorts the elements of the given int array in descending order.
    public static int[] sortDescending(int[] array) {
        if (array == null) {
            return null;
        }
        int[] result = Arrays.copyOf(array, array.length);
        for (int i = 0; i < result.length - 1; i++) {
            for (int j = 0; j < result.length - 1 - i; j++) {
                if (result[j] < result[j + 1]) {
                    int temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }
        return result;
    }
    //10 Rearranges int array so that all odd numbers are placed at the end.
    public static int[] moveOddsToEnd(int[] array) {
        if (array == null) {
            return null;
        }
        int[] result = new int[array.length];
        int index = 0;
        for (int num : array) {
            if (num % 2 == 0) {
                result[index++] = num;
            }
        }
        for (int num : array) {
            if (num % 2 != 0) {
                result[index++] = num;
            }
        }
        return result;
    }
    //11 Removes all zeros from array.
    public static double[] removeZeros(double[] array) {
        if (array == null) {
            return null;
        }
        int nonZeroCount = 0;
        for (double num : array) {
            if (num != 0.0) {
                nonZeroCount++;
            }
        }
        double[] result = new double[nonZeroCount];
        int index = 0;
        for (double num : array) {
            if (num != 0.0) {
                result[index++] = num;
            }
        }
        return result;
    }
    //12 (chi stacvel).
    //13 Converts a binary representation stored in an array of 0s and 1s into a decimal int.
    public static int binaryArrayToDecimal(int[] binaryArray) {
        if (binaryArray == null) {
            return 0;
        }
        int decimal = 0;
        for (int bit : binaryArray) {
            if (bit != 0 && bit != 1) {
                throw new IllegalArgumentException("Array must contain only 0 and 1");
            }
            decimal = decimal * 2 + bit;
        }
        return decimal;
    }
    //14 Prints all elements above the main diagonal.
    public static void printAboveMainDiagonal(int[][] matrix) {
        if (matrix == null) {
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                System.out.println(matrix[i][j]);
            }
        }
    }
    //15 Flips the square in matrix (main diagonali shurj).
    public static int[][] transposeMatrix(int[][] matrix) {
        if (matrix == null) {
            return null;
        }
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        return matrix;
    }
    //16 Prints "YES" if the sum of elements in every row is even, otherwise "NO".
    public static void checkEvenSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            System.out.println("NO");
            return;
        }
        for (int[] row : matrix) {
            int sum = 0;
            for (int val : row) {
                sum += val;
            }
            if (sum % 2 != 0) {

                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
    public static void main(String[] args) {
        System.out.print("1. Positive elements: ");
        printPositiveElements(new int[]{-3, 5, 0, 12, -1, 7});
        System.out.print("2. Reverse short array: ");
        printReverse(new short[]{2, 5, 7});
        System.out.print("3. Max long element: ");
        printMaxElement(new long[]{10L, 45L, 2L, 99L, 23L});
        System.out.print("4. Min float element: ");
        printMinElement(new float[]{4.5f, 1.2f, 9.8f, 0.5f});
        int[] a = new int[4];
        System.out.println("5. Copy array: " + Arrays.toString(copyArray(new int[]{1, 2, 3, 4}, a)));
        System.out.println("6. Sum 2 arrays: " + Arrays.toString(sumArrays(new int[]{1, 5, 6, 4, 7}, new int[]{7, 4, 2, 3, 5})));
        System.out.println("7. Count matches: " + countMatches(new int[]{1, 5, 6, 4, 5}, 5));
        System.out.println("8.Unique triplets: ");
        printUniqueTriplets(new int[]{1, 5, 6, 4});
        System.out.println("9. Sort descending: " + Arrays.toString(sortDescending(new int[]{1, 5, 6, 4, 7})));
        System.out.println("10. Odds at the end: " + Arrays.toString(moveOddsToEnd(new int[]{1, 5, 6, 4, 9, 7, 1})));
        System.out.println("11. Remove zeros: " + Arrays.toString(removeZeros(new double[]{1, 0, 6, 4, 9, 0, 0})));
        System.out.println("13. Binary array to decimal: " + binaryArrayToDecimal(new int[]{1, 1, 0, 0, 1, 1}));
    int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
    };
    System.out.print("14. Above main diagonal: ");
    printAboveMainDiagonal(matrix);
    System.out.println("15. Transpose matrix: " + Arrays.deepToString(transposeMatrix(matrix)));
    System.out.print("16. Check even sum (1): ");
    checkEvenSum(new int[][]{
            {1, -1, 0, 0},
            {2, -2, 1, -1},
            {9, 7, 1, -17}
    });
    System.out.print("16. Check even sum (2): ");
    checkEvenSum(new int[][]{
            {1, 2, 0, 0},
            {2, -2, 1, -1},
            {9, 7, 1, -17}
    });
    }
}
