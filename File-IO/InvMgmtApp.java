import java.util.*;

interface ISell {
    double getP();
    String getN();
}

class InvItem<T extends ISell> {
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public void upd(int idx, T item) {
        if (idx >= 0 && idx < items.size()) {
            items.set(idx, item);
        }
    }

    public void del(int idx) {
        if (idx >= 0 && idx < items.size()) {
            items.remove(idx);
        }
    }

    public List<T> get() {
        return items;
    }
}

class Elec implements ISell {
    private String n;
    private double p;

    public Elec(String name, double price) {
        this.n = name;
        this.p = price;
    }

    public double getP() { return p; }
    public String getN() { return n; }

    public String toString() {
        return n + " ($" + p + ")";
    }
}

class Cloth implements ISell {
    private String n;
    private double p;

    public Cloth(String name, double price) {
        this.n = name;
        this.p = price;
    }

    public double getP() { return p; }
    public String getN() { return n; }

    public String toString() {
        return n + " ($" + p + ")";
    }
}

class Groc implements ISell {
    private String n;
    private double p;

    public Groc(String name, double price) {
        this.n = name;
        this.p = price;
    }

    public double getP() { return p; }
    public String getN() { return n; }

    public String toString() {
        return n + " ($" + p + ")";
    }
}

class InvUtil {
    public static double calcTotal(List<? extends ISell> items) {
        double total = 0;
        for (ISell item : items) {
            total += item.getP();
        }
        return total;
    }
}

public class InvMgmtApp {
    public static void main(String[] args) {
        InvItem<Elec> elecInv = new InvItem<>();
        InvItem<Cloth> clothInv = new InvItem<>();
        InvItem<Groc> grocInv = new InvItem<>();

        elecInv.add(new Elec("Laptop", 1200));
        elecInv.add(new Elec("Smartphone", 800));

        clothInv.add(new Cloth("T-Shirt", 25));
        clothInv.add(new Cloth("Jeans", 50));

        grocInv.add(new Groc("Milk", 3));
        grocInv.add(new Groc("Bread", 2));

        elecInv.upd(1, new Elec("Smartphone Pro", 950));
        clothInv.del(0);

        System.out.println("Electronics: " + elecInv.get());
        System.out.println("Clothing: " + clothInv.get());
        System.out.println("Groceries: " + grocInv.get());

        double totalVal = InvUtil.calcTotal(elecInv.get())
                + InvUtil.calcTotal(clothInv.get())
                + InvUtil.calcTotal(grocInv.get());

        System.out.println("Total Inventory Value: $" + totalVal);
        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
