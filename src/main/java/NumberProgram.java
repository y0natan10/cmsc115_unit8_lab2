// iteration 3
public class NumberProgram {

    public static int findLargest(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }
        if (values.length == 0) {
            return Integer.MIN_VALUE;
        }

        int largest = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > largest) {
                largest = values[i];
            }
        }
        return largest;
    }

    public static int findResult(int[] values) {
        return findLargest(values);
    }

    public static void main(String[] args) {
        int[] empty = {};
        int[] sample = {-12, -4, -29, -1};
        System.out.println(findLargest(empty));  // Outputs: -2147483648 (Integer.MIN_VALUE)
        System.out.println(findLargest(sample)); // Outputs: -1
    }
}

// iteration 2
//public class NumberProgram {
//
//    public static int findLargest(int[] values) {
//        if (values == null || values.length == 0) {
//            throw new IllegalArgumentException("Array must not be null or empty.");
//        }
//
//        int largest = values[0];
//        for (int i = 1; i < values.length; i++) {
//            if (values[i] > largest) {
//                largest = values[i];
//            }
//        }
//        return largest;
//    }
//
//    public static int findResult(int[] values) {
//        return findLargest(values);
//    }
//
//    public static void main(String[] args) {
//        int[] sample = {-12, -4, -29, -1};
//        System.out.println(findLargest(sample)); // Outputs: -1
//    }
//}


// iteration 1
//public class NumberProgram {
//
//    public static int findResult(int[] values) {
//        if (values == null || values.length == 0) {
//            throw new IllegalArgumentException("Array must not be null or empty.");
//        }
//
//        // Replace this logic with your desired calculation
//        int result = values[0];
//        for (int value : values) {
//            if (value > result) {
//                result = value;
//            }
//        }
//        return result;
//    }
//
//    public static void main(String[] args) {
//        int[] sample = {4, 15, 8, 23, 2};
//        System.out.println(findResult(sample));
//    }
//}