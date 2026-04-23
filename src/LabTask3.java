public class LabTask3 {
    public static void main(String[] args) {
        // Creating an account with only 500 units
        Account myAccount = new Account("Student", 500, "VISTULA-999");

        try {
            System.out.println("Starting Balance: " + myAccount.getBalance());
            myAccount.transfer(1000);
        }
        catch (NotEnoughMoneyException e) {
            System.out.println("Custom Error Caught: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("A different error happened.");
        }
        finally {
            System.out.println("Final Account Balance: " + myAccount.getBalance());
        }
    }
}
