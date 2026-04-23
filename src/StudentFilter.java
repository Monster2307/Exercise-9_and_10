import java.io.*;

public class StudentFilter {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("studentsEN.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("top_students.txt"))) {
            String line;
            int count = 0;
            System.out.println("Searching for students with grade 5...");
            System.out.println("--------------------------------------");
            while ((line = reader.readLine()) != null) {
                if (line.contains("5")) {
                    writer.write(line);
                    writer.newLine();
                    System.out.println("Found: " + line);
                    count++;
                }
            }

            System.out.println("--------------------------------------");
            System.out.println("Task Complete! " + count + " students saved to top_students.txt.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}