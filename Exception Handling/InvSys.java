import java.util.*;
class ProdNotFoundEx extends Exception 
{
    public ProdNotFoundEx(String msg) 
    {
        super(msg);
    }
}
class LowStockEx extends RuntimeException 
{
    public LowStockEx(String msg) 
    {
        super(msg);
    }
}
class Item 
{
    private int id;
    private String nm;
    private int qty;
    public Item(int id, String nm, int qty) 
    {
        this.id = id;
        this.nm = nm;
        this.qty = qty;
    }
    public int getId() { return id; }
    public String getNm() { return nm; }
    public int getQty() { return qty; }
    public void setQty(int qty) 
    {
        this.qty = qty;
    }
    @Override
    public String toString() 
    {
        return "Item{" + "id=" + id + ", name='" + nm + '\'' + ", quantity=" + qty + '}';
    }
}
class Store 
{
    private Map<Integer, Item> items = new HashMap<>();
    public void addItem(Item item) 
    {
        items.put(item.getId(), item);
    }
    public void buyItem(int itemId, int numToBuy) throws ProdNotFoundEx 
    {
        Item item = items.get(itemId);
        if (item == null) 
        {
            throw new ProdNotFoundEx("Item with ID " + itemId + " not found!");
        }
        if (numToBuy > item.getQty()) 
        {
            throw new LowStockEx("Not enough stock for item: " + item.getNm());
        } 
        item.setQty(item.getQty() - numToBuy);
        System.out.println("Purchased " + numToBuy + " of " + item.getNm());
    }
    public void restockItem(int itemId, int numToAdd) 
    {
        if (numToAdd <= 0) 
        {
            throw new IllegalArgumentException("Quantity to restock must be positive!");
        }
        Item item = items.get(itemId);
        if (item != null) 
        {
            item.setQty(item.getQty() + numToAdd);
            System.out.println("Restocked " + numToAdd + " of " + item.getNm());
        }
    }
    public void displayStock() 
    {
        System.out.println("---- Inventory ----");
        for (Item i : items.values()) {
            System.out.println(i);
        }
    }
}
public class InvSys 
{
    public static void main(String[] args) {
        // Store store = new Store();

        // store.addItem(new Item(101, "Laptop", 5));
        // store.addItem(new Item(102, "Phone", 10));
        // store.addItem(new Item(103, "Headphones", 2));

        // store.displayStock();

        // try 
        // {
        //     store.buyItem(101, 2);
        // } 
        // catch (ProdNotFoundEx e) 
        // {
        //     System.out.println("Handled Exception: " + e.getMessage());
        // }
        // try 
        // {
        //     store.buyItem(999, 1);
        // } 
        // catch (ProdNotFoundEx e) 
        // {
        //     System.out.println("Handled Exception: " + e.getMessage());
        // }
        // try 
        // {
        //     store.buyItem(103, 5);
        // } 
        // catch (ProdNotFoundEx e) 
        // {
        //     System.out.println("Handled Exception: " + e.getMessage());
        // } 
        // catch (LowStockEx e) 
        // {
        //     System.out.println("Runtime Exception: " + e.getMessage());
        // }
        // store.restockItem(103, 10);
        // store.displayStock();
        // try 
        // {
        //     store.restockItem(102, -3);
        // } 
        // catch (IllegalArgumentException e) 
        // {
        //     System.out.println("Validation Error: " + e.getMessage());
        // }
        Scanner sc = new Scanner(System.in);
        Store store = new Store();
        int opt;

        do 
        {
            System.out.println("\n========= INVENTORY MENU =========");
            System.out.println("1. Add Item");
            System.out.println("2. Buy Item");
            System.out.println("3. Restock Item");
            System.out.println("4. Display Stock");
            System.out.println("0. Exit");
            System.out.println("==================================");
            System.out.print("Choose an option: ");
            opt = sc.nextInt();

            switch (opt) 
            {
                case 1:
                    System.out.print("Enter number of products to add: ");
                    int n1 = sc.nextInt();
                    for (int i = 0; i < n1; i++) 
                    {
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Product Name: ");
                        String name = sc.next();
                        System.out.print("Enter Product Quantity: ");
                        int qty = sc.nextInt();
                        store.addItem(new Item(id, name, qty));
                    }
                    break;
                case 2:
                    System.out.print("Enter number of products to buy: ");
                    int n2 = sc.nextInt();
                    for (int i = 0; i < n2; i++) 
                    {
                        System.out.print("Enter Product ID: ");
                        int buyId = sc.nextInt();
                        System.out.print("Enter Quantity to buy: ");
                        int buyQty = sc.nextInt();
                        try 
                        {
                            store.buyItem(buyId, buyQty);
                        }
                        catch (ProdNotFoundEx e)
                        {
                            System.out.println("Handled Exception: " + e.getMessage());
                        } 
                        catch (LowStockEx e) 
                        {
                            System.out.println("Runtime Exception: " + e.getMessage());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter number of products to restock: ");
                    int n3 = sc.nextInt();
                    for (int i = 0; i < n3; i++) {
                        System.out.print("Enter Product ID: ");
                        int resId = sc.nextInt();
                        System.out.print("Enter Quantity to add: ");
                        int resQty = sc.nextInt();
                        try {
                            store.restockItem(resId, resQty);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Validation Error: " + e.getMessage());
                        }
                    }
                    break;

                case 4:
                    store.displayStock();
                    break;

                case 0:
                    System.out.println("Exiting Inventory System...");
                    break;

                default:
                    System.out.println("Invalid Option! Please try again.");
            }
        } while (opt != 0);

        System.out.println("\n24CE095_Deep Pathak");
        sc.close();
    }
}
