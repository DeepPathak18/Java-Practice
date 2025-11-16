import java.util.*;

public class ID_Mgr {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        Set<Integer> hs = new HashSet<>();
        Set<Integer> lhs = new LinkedHashSet<>();
        Set<Integer> ts = new TreeSet<>();

        while (true) {
            System.out.println("\n--- Student ID Manager ---");
            System.out.println("1. Add Student ID");
            System.out.println("2. Display HashSet (Unique IDs, Unordered)");
            System.out.println("3. Display LinkedHashSet (Insertion Order)");
            System.out.println("4. Display TreeSet (Sorted Order)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int ch = s.nextInt();

            if (ch == 1) {
                System.out.print("Enter Student ID (integer): ");
                int val = s.nextInt();
                boolean isAdded = hs.add(val);

                if (isAdded) {
                    lhs.add(val);
                    ts.add(val);
                    System.out.println("✅ Student ID " + val + " added successfully.");
                } else {
                    System.out.println("⚠️ Duplicate ID! " + val + " already exists.");
                }
            } else if (ch == 2) {
                System.out.println("HashSet (Unique, Unordered): " + hs);
            } else if (ch == 3) {
                System.out.println("LinkedHashSet (Insertion Order): " + lhs);
            } else if (ch == 4) {
                System.out.println("TreeSet (Sorted Order): " + ts);
            } else if (ch == 5) {
                System.out.println("Goodbye!👋");
                break;
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }

        s.close();
        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
