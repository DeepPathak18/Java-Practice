import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class LibLogApp {

    private static final String LOG_F = "library_log.txt";

    public static void logAct(String stdNm, String bkTitle, String act) {
        try (FileWriter wr = new FileWriter(LOG_F, true)) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String ts = LocalDateTime.now().format(fmt);

            String logStr = ts + " | " + act + " | Student: " + stdNm 
                          + " | Book: " + bkTitle + "\n";

            wr.write(logStr);
            System.out.println("✅ Logged: " + logStr);
        } catch (IOException e) {
            System.out.println("Error writing to log file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Logging System ---");
            System.out.println("1. Issue a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int ch = scn.nextInt();
            scn.nextLine(); // consume newline

            if (ch == 1) {
                System.out.print("Enter student name: ");
                String stdNm = scn.nextLine();
                System.out.print("Enter book title: ");
                String bkTitle = scn.nextLine();
                logAct(stdNm, bkTitle, "ISSUE");
            } else if (ch == 2) {
                System.out.print("Enter student name: ");
                String stdNm = scn.nextLine();
                System.out.print("Enter book title: ");
                String bkTitle = scn.nextLine();
                logAct(stdNm, bkTitle, "RETURN");
            } else if (ch == 3) {
                System.out.println("Exiting system. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        scn.close();
        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
