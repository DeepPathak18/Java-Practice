import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ExpTrackApp {

    private static final String LOG_F = "expenses_log.txt";
    private static final DateTimeFormatter DT_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void addExp(LocalDate dt, String cat, double amt, String nt) {
        try (FileWriter wr = new FileWriter(LOG_F, true)) {
            String ent = dt.format(DT_FMT) + " | " + cat + " | " + amt + " | " + nt + "\n";
            wr.write(ent);
            System.out.println("✅ Expense added successfully!");
        } catch (IOException e) {
            System.out.println("Error writing expense: " + e.getMessage());
        }
    }

    public static void genSumm() {
        Map<String, Double> monTots = new HashMap<>();

        try (BufferedReader rdr = new BufferedReader(new FileReader(LOG_F))) {
            String ln;
            while ((ln = rdr.readLine()) != null) {
                String[] pts = ln.split("\\|");
                if (pts.length >= 3) {
                    String dtStr = pts[0].trim();
                    double amt = Double.parseDouble(pts[2].trim());
                    String mon = dtStr.substring(0, 7);
                    monTots.put(mon, monTots.getOrDefault(mon, 0.0) + amt);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        }

        try (FileWriter wr = new FileWriter("monthly_summary.txt")) {
            wr.write("📊 Monthly Expense Summary\n");
            for (String mon : monTots.keySet()) {
                wr.write(mon + " : " + monTots.get(mon) + "\n");
            }
            System.out.println("✅ Monthly summary generated: monthly_summary.txt");
        } catch (IOException e) {
            System.out.println("Error writing summary: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Daily Expense");
            System.out.println("2. Generate Monthly Summary");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int ch = scn.nextInt();
            scn.nextLine(); 

            if (ch == 1) {
                System.out.print("Enter date (yyyy-MM-dd): ");
                String dtStr = scn.nextLine();
                LocalDate dt = LocalDate.parse(dtStr, DT_FMT);

                System.out.print("Enter category (Food/Travel/etc.): ");
                String cat = scn.nextLine();

                System.out.print("Enter amount: ");
                double amt = scn.nextDouble();
                scn.nextLine();

                System.out.print("Enter note: ");
                String nt = scn.nextLine();

                addExp(dt, cat, amt, nt);

            } else if (ch == 2) {
                genSumm();
            } else if (ch == 3) {
                System.out.println("Goodbye!👋");
                break;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }

        scn.close();
        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
