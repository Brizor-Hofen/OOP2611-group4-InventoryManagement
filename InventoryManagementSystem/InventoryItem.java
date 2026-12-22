public class InventoryItem {
    private int itemId;
    private String itemName;
    private int stockQuantity;
    private int maxStockCapacity;
    private static int idGenerator = 1;

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getMaxStockCapacity() {
        return maxStockCapacity;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void setMaxStockCapacity(int maxStockCapacity) {
        this.maxStockCapacity = maxStockCapacity;
    }
    public InvetoryItem() {
        itemId = idGenerator++;
        itemName = "Unknown";
        stockQuantity = 0;
        maxStockCapacity = 100;
    }

    public InventoryItem(String itemName, int stockQuantity, int maxStockCapacity) {
        this();
        setItemName();
        setMaxStockCapacity(maxStockCapacity);
        this.stockQuantity = 0;
        if(stockQuantity >= 0 && stockQuantity <= this.maxStockCapacity) {
            this.stockQuantity = stockQuantity;
        }
    }

}