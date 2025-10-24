package main.java;

import java.util.ArrayList;

public class Storage {
    static ArrayList<Item> items = new ArrayList<>();

    public Storage(ArrayList<Item> items){
        for(Item item:items){
            this.items.add(item);
        }
    }
    public int getStorageAmount(String productName){
        Item result = items.stream()
                .filter(item -> productName.equals(item.getName()))
                .findFirst()
                .orElse(null);

        if(result == null){
            return 0;
        } else{
            return  result.getQuantity();
        }
    }
    public ArrayList<Item> getStorage(){
        return items;
    }
}
