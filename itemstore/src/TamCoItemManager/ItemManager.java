package TamCoItemManager;
import java.util.ArrayList;
import java.util.List;

public class ItemManager {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
            System.out.println("Item added successfully: " + item.getItemName());
        } else {
            System.out.println("Cannot add null item");
        }
    }

    public boolean removeItem(String itemId) {
        Item itemToRemove = findItemById(itemId);
        if (itemToRemove != null) {
            items.remove(itemToRemove);
            System.out.println("Item removed successfully: " + itemId);
            return true;
        } else {
            System.out.println("Item not found with ID: " + itemId);
            return false;
        }
    }


    public Item getItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);}
        return null;}

    public void displayItem(int index, String mode) {
        Item item = getItem(index);
        if (item == null) {
            System.out.println("Item not found at index " + index);
            return;}
        displaySingleItem(item, mode);}

    public void displayItems(String mode) {
        if (items.isEmpty()) {
            System.out.println("No items to display.");
            return;}
        for (Item item : items) {
            displaySingleItem(item, mode);}
    }

    private void displaySingleItem(Item item, String mode) {
        switch (mode.toLowerCase()) {
            case "basic":
                System.out.println("ID: " + item.getItemId() + ", Name: " + item.getItemName());
                break;
            case "details":
                System.out.println("ID: " + item.getItemId() +
                        ", Name: " + item.getItemName() +
                        ", Description: " + item.getItemDescription() +
                        ", Price: $" + item.getItemPrice() +
                        ", Quantity: " + item.getItemQuantity() +
                        ", Category: " + item.getItemCategory());
                break;
            case "price":
                System.out.println("Name: " + item.getItemName() + ", Price: $" + item.getItemPrice());
                break;
            case "stock":
                System.out.println("Name: " + item.getItemName() + ", Quantity: " + item.getItemQuantity());
                break;
            case "category":
                System.out.println("Name: " + item.getItemName() + ", Category: " + item.getItemCategory());
                break;
            default:
                System.out.println("Unrecognized display mode: " + mode);
                break;
        }
    }

    public Item findItemById(String itemId) {
        for (Item item : items) {
            if (item.getItemId().equals(itemId)) {
                return item;
            }
        }
        return null;
    }
}