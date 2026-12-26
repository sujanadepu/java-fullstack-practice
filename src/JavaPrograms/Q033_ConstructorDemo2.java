package JavaPrograms;
class Item
{
    int itemNum;
    String itemName;
    Item(int itemNum, String itemName)//parameterized constructor
    {
        this.itemNum = itemNum;
        this.itemName = itemName;
    }
    Item(){}//default constructor
    void display()
    {
        System.out.println("Item Number = "+itemNum);
        System.out.println("Item Name = "+itemName);
    }
}
public class Q033_ConstructorDemo2 {
    public static void main(String[] args) {
        Item item1 = new Item(111,"Monitor");
        item1.display();
        Item item2 = new Item(124, "RAM");
        item2.display();
    }
}
