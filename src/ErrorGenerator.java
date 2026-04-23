public class ErrorGenerator {
    public static void testException(int value) {
        if (value == 1) {
            int result = 10 / 0;
        } else if (value == 2) {
            int[] numbers = {1, 2};
            System.out.println(numbers[10]);
        } else {
            System.out.println("Everything is fine with value: " + value);
        }
    }
}
