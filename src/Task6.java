import java.io.*;
import java.net.URL;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first 3 digits of the bank account: ");
        String searchDigits = scanner.nextLine();
        String webPath = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";
        try {
            URL url = new URL(webPath);
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
                String line;
                boolean found = false;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith(searchDigits)) {
                        String[] data = line.split("\t");
                        if (data.length >= 2) {
                            System.out.println("\n--- Bank Information Found ---");
                            System.out.println("Abbreviated Number: " + data[0].trim());
                            System.out.println("Bank Name: " + data[1].trim());
                            found = true;
                            break;
                        }
                    }
                }

                if (!found) {
                    System.out.println("No bank found starting with " + searchDigits);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: Could not connect to the bank database.");
        } finally {
            scanner.close();
        }
    }
}