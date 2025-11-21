package TamCoItemManager;

public class Item {
    String itemId;
    String itemName;
    String itemDescription;
    double itemPrice;
    int itemQuantity;
    String itemCategory;

    public Item(String itemId, String itemName, String itemDescription, double itemPrice, int itemQuantity, String itemCategory) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemDescription = itemDescription;
        this.itemPrice = itemPrice;
        this.itemQuantity = itemQuantity;
        this.itemCategory = itemCategory;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }
    public String getItemDescription() {
        return itemDescription;
    }
    public double getItemPrice() {
        return itemPrice;
    }
    public int getItemQuantity() {
        return itemQuantity;
    }
    public String getItemCategory() {
        return itemCategory;
    }
}