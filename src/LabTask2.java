public class LabTask2 {
    public static void main(String[] args) {
        try {
            ErrorGenerator.testException(1);
        }
        catch (ArithmeticException e) {
            System.out.println("Caught: You cannot divide by zero!");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: That array index does not exist!");
        }
        finally {
            System.out.println("finally block happened");
        }
    }
}