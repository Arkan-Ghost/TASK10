import TamCoUserManager.User;
import TamCoUserManager.UserManager;
import TamCoItemManager.Item;
import TamCoItemManager.ItemManager;

public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();
        ItemManager itemManager = new ItemManager();

        manager.storeUser(new User("Kendra", "kendraK@gmail.com"));
        manager.storeUser(new User("Keturha", "keturhaK@gmail.com"));
        manager.storeUser(new User("Arkan", "arkan07@gmail.com"));

        System.out.println("=== STRING MODE VERSION ===\n");
        System.out.println("\n1. All users - Mode 'all':");
        manager.displayUsers("all");

        System.out.println("\n\n=== ITEM MANAGEMENT ===");
        Item item1 = new Item("ITM001", "Laptop", "Gaming Laptop", 999.99, 10, "Electronics");
        Item item2 = new Item("ITM002", "Mouse", "Wireless Mouse", 25.50, 50, "Electronics");

        itemManager.addItem(item1);
        itemManager.addItem(item2);

        System.out.println("\n2. All items - Mode 'basic':");
        itemManager.displayItems("basic");

        System.out.println("\n3. Item 0 - Mode 'details':");
        itemManager.displayItem(0, "details");

        System.out.println("\n4. Remaining items - Mode 'basic':");
        itemManager.displayItems("basic");

        System.out.println("\n5. All items - Mode 'price':");
        itemManager.displayItems("price");

        System.out.println("\n6. All items - Mode 'category':");
        itemManager.displayItems("category");
    }
}