import java.io.*;
import java.util.*;
import java.util.Map.Entry;

public class WordFreqApp {

    public static void main(String[] args) {
        String fName = "input.txt";

        // Create a dummy input file for demonstration
        try (FileWriter writer = new FileWriter(fName)) {
            writer.write("Java is a popular programming language. Java is versatile and java is powerful.\n");
            writer.write("Developers love to code in Java because it is robust.\n");
            writer.write("The language is simple, and the code is easy to write and debug.\n");
        } catch (IOException e) {
            System.out.println("Error creating dummy file: " + e.getMessage());
        }

        Map<String, Integer> wc = new HashMap<>();

        try (BufferedReader rdr = new BufferedReader(new FileReader(fName))) {
            String ln;
            while ((ln = rdr.readLine()) != null) {
                ln = ln.toLowerCase().replaceAll("[^a-z0-9 ]", " ");
                String[] wds = ln.split("\\s+");

                for (String wd : wds) {
                    if (!wd.isEmpty()) {
                        wc.put(wd, wc.getOrDefault(wd, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        List<Entry<String, Integer>> sList = new ArrayList<>(wc.entrySet());
        sList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        System.out.println("🔝 Top 10 Most Frequent Words:");
        for (int i = 0; i < Math.min(10, sList.size()); i++) {
            Entry<String, Integer> ent = sList.get(i);
            System.out.println((i + 1) + ". " + ent.getKey() + " → " + ent.getValue() + " times");
        }

        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
