package engine.inventory;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private final int capacity;
    private final List<Item> items;

    public Inventory(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    public boolean addItem(Item item) {
        if (items.size() >= capacity) {
            System.out.println("Inventory is full!");
            return false;
        }
        items.add(item);
        return true;
    }

    public boolean removeItem(Item item) {
        return items.remove(item);
    }

    public List<Item> getItems() {
        return items;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Inventory{" + items.size() + "/" + capacity + " items}";
    }
}
