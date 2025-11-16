import java.util.*;

public class StringMatcher {

    public static int[] computeLPS(String pat) {
        int[] lpsArray = new int[pat.length()];
        int length = 0;
        int i = 1;

        while (i < pat.length()) {
            if (pat.charAt(i) == pat.charAt(length)) {
                lpsArray[i++] = ++length;
            } else {
                if (length != 0) {
                    length = lpsArray[length - 1];
                } else {
                    lpsArray[i++] = 0;
                }
            }
        }
        return lpsArray;
    }

    public static List<Integer> findPattern(String txt, String pat) {
        List<Integer> indices = new ArrayList<>();
        int[] lpsArray = computeLPS(pat);
        int i = 0, j = 0;

        while (i < txt.length()) {
            if (pat.charAt(j) == txt.charAt(i)) {
                i++;
                j++;
            }

            if (j == pat.length()) {
                indices.add(i - j);
                j = lpsArray[j - 1];
            } else if (i < txt.length() && pat.charAt(j) != txt.charAt(i)) {
                if (j != 0) {
                    j = lpsArray[j - 1];
                } else {
                    i++;
                }
            }
        }
        return indices;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the main text:");
        String mainText = input.nextLine();

        System.out.println("Enter the pattern to find:");
        String subPattern = input.nextLine();

        if (mainText.contains(subPattern)) {
            System.out.println("Basic check: Pattern found.");
        } else {
            System.out.println("Basic check: Pattern not found.");
        }

        long t1 = System.nanoTime();
        List<Integer> matches = findPattern(mainText, subPattern);
        long t2 = System.nanoTime();

        System.out.println("KMP search found pattern at: " + matches);
        System.out.println("Total matches found: " + matches.size());
        System.out.println("Time for KMP search: " + (t2 - t1) + " nanoseconds");
        System.out.println("\n\n");
        System.out.println("24CE095_Deep Pathak");

        input.close();
    }
}