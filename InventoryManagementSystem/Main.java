public class Main {
    public static void main(String[] args){
        InventoryItem items[] = new InventoryItem[3];
        items[0].setItemName("Sample A");
        items[1] = new InventoryItem("Sample B", 40, 100);
        items[2] = new InventoryItem("Sample C", 40, 100);

        for(int j=0; j<items.length(); j++){
            System.out.println(items[j])
        }
    }
}