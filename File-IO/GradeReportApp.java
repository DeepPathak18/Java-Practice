import java.io.*;
import java.util.*;

class Stud {
    String nm;
    List<Integer> mks;
    double avg;
    String grd;

    Stud(String nm, List<Integer> mks) {
        this.nm = nm;
        this.mks = mks;
        this.avg = calcAvg();
        this.grd = assignGrd();
    }

    private double calcAvg() {
        int sum = 0;
        for (int mk : mks) sum += mk;
        return (double) sum / mks.size();
    }

    private String assignGrd() {
        if (avg >= 85) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 55) return "C";
        else if (avg >= 40) return "D";
        else return "F";
    }

    void printRpt() {
        System.out.println("----------- Grade Report -----------");
        System.out.println("Student: " + nm);
        System.out.println("Marks: " + mks);
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grd);
        System.out.println("------------------------------------\n");
    }
}

public class GradeReportApp {
    public static void main(String[] args) {
        String fName = "students.txt";

        // Create a dummy file for testing
        try (PrintWriter writer = new PrintWriter(fName)) {
            writer.println("Rohan, 85, 90, 78");
            writer.println("Priya, 92, 88, 95");
            writer.println("Amit, 50, 65, 45");
        } catch (IOException e) {
            System.out.println("Error creating dummy file: " + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader(fName))) {
            String ln;
            while ((ln = br.readLine()) != null) {
                String[] dat = ln.split(",");
                String nm = dat[0].trim();
                List<Integer> mks = new ArrayList<>();
                for (int i = 1; i < dat.length; i++) {
                    mks.add(Integer.parseInt(dat[i].trim()));
                }
                Stud stud = new Stud(nm, mks);
                stud.printRpt();
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
