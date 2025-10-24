package main.java;

import java.time.LocalDate;
import java.util.ArrayList;

public class testRegister {
    public static void main(String[] args) {
        int storageSize = 10;
        LocalDate date = LocalDate.now();
        ArrayList<Item> items = new ArrayList<>();
        ArrayList<Item> storage = new ArrayList<>();
        String name ="";
        for(int i=0;i<storageSize;i++){
            name += String.valueOf(i);
            Item temp = new Item(name, i, i, i ,(double) i /3);
            storage.add(temp);
        }
        storage.add(new Item("Wasserflasche", 1010101, 2, 5, 2));
        items.add(new Item("0123456789", 9, 9, 9, 3));
        items.add(new Item("Wasserflasche", 1010101, 2, 5, 2));
        items.add(new Item("Tee", 123123123, 15, 1, .5));
        items.add(new Item("Handcreme", 3333333, 6, 15, 3.3));

        register test = new register(storage);
        test.checkout(date, items);
        test.checkout(date, items);
        test.checkout(date, items);

        test.cashUp();
    }
}
