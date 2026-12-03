// iteration 1
public class NumberProgram {

    public static int findResult(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty.");
        }

        // Replace this logic with your desired calculation
        int result = values[0];
        for (int value : values) {
            if (value > result) {
                result = value;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] sample = {4, 15, 8, 23, 2};
        System.out.println(findResult(sample));
    }
}