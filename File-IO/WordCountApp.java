import java.util.*;

public class WordCountApp {

    public static void main(String[] args) {
        String para = "Java is powerful and Java is versatile. Java is everywhere.";

        para = para.toLowerCase().replaceAll("[^a-z0-9 ]", " ");
        String[] wds = para.split("\\s+");

        Map<String, Integer> hMap = new HashMap<>();
        for (String wd : wds) {
            if (!wd.isEmpty()) {
                hMap.put(wd, hMap.getOrDefault(wd, 0) + 1);
            }
        }

        Map<String, Integer> lhMap = new LinkedHashMap<>();
        for (String wd : wds) {
            if (!lhMap.containsKey(wd) && !wd.isEmpty()) {
                lhMap.put(wd, hMap.get(wd));
            }
        }

        Map<String, Integer> tMap = new TreeMap<>(hMap);

        System.out.println("🔹 Word Frequency using HashMap (unordered):");
        System.out.println(hMap);

        System.out.println("\n🔹 Word Frequency using LinkedHashMap (insertion order):");
        System.out.println(lhMap);

        System.out.println("\n🔹 Word Frequency using TreeMap (sorted by word):");
        System.out.println(tMap);
        
        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
