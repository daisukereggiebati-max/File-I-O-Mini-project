import java.io.*;
import java.util.Scanner;

public class JournalApp {

    static final String FILE_NAME = "journal.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== DAILY JOURNAL MENU =====");
            System.out.println("1. Write Journal Entry");
            System.out.println("2. Read Journal Entries");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    writeEntry(scanner);
                    break;

                case 2:
                    readEntries();
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        scanner.close();
    }

    public static void writeEntry(Scanner scanner) {

        try {
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter(FILE_NAME, true));

            System.out.print("Enter your journal entry: ");
            String entry = scanner.nextLine();

            writer.write(entry);
            writer.newLine();

            writer.close();

            System.out.println("Journal entry saved!");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    public static void readEntries() {

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(FILE_NAME));

            String line;

            System.out.println("\n===== PAST JOURNAL ENTRIES =====");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}