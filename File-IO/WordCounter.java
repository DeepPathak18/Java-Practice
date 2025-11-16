import java.util.*;

public class WordCounter {
    public static void main(String[] args) {
        String paragraph = "Java is simple. Java is powerful. Java is platform-independent.";

        // Step 1: Clean and split paragraph into words
        String[] words = paragraph.toLowerCase().replaceAll("[^a-z\\s]", "").split("\\s+");

        // Step 2: Count frequency using HashMap
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("---- Word Frequency using HashMap ----");
        System.out.println(wordCount);

        // Step 3: Maintain order of insertion using LinkedHashMap
        Map<String, Integer> linkedWordCount = new LinkedHashMap<>();
        for (String word : words) {
            linkedWordCount.put(word, linkedWordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("\n---- Word Frequency using LinkedHashMap (Insertion Order) ----");
        System.out.println(linkedWordCount);

        // Step 4: Sort words alphabetically using TreeMap
        Map<String, Integer> treeWordCount = new TreeMap<>(wordCount);

        System.out.println("\n---- Word Frequency using TreeMap (Sorted Order) ----");
        System.out.println(treeWordCount);
        System.out.println("\n\n24CE095_Deep Pathak");

    }
}

