package main.java;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;

public class register {
    ArrayList<Transaction> transactions = new ArrayList<Transaction>();
    Storage storage;

    static Locale currentLocale = Locale.getDefault();
    static NumberFormat currencyFormatter =
            NumberFormat.getCurrencyInstance(currentLocale);

    public register(ArrayList<Item> items) {
        storage = new Storage(items);
    }
    public void checkout(LocalDate localDate, ArrayList<Item> items ){
        Transaction transaction = new Transaction(localDate,items);
        transactions.add(transaction);
        for(Item item:items){
            if(storage.getStorageAmount(item.getName())!= 0){
                System.out.println("Need to order more: " + item.getName());
            }
//            System.out.println("comparing: " + item.getName() + " to: " + storage.getStorageAmount(item.getName()));
        }
        transaction.outputFormattedData();
    }
    public void cashUp(){
        System.out.println("Cash up");
        double salesVolume = 0;
        double purchaseCost = 0;
        double profit = 0;
        for( Transaction transaction : transactions){
            transaction.outputFormattedData();
            salesVolume += transaction.getTotal();
            purchaseCost += transaction.getPurchaseCosts();
        }
        profit = salesVolume - purchaseCost;
        System.out.println("Sales Volume: " + currencyFormatter.format(salesVolume));
        System.out.println("Purchase Costs: " + currencyFormatter.format(purchaseCost));
        System.out.println("Profit: " + currencyFormatter.format(profit));
    }
    public void getStorage(){
        ArrayList<Item> storages = storage.getStorage();
        for(Item storage1: storages){
            System.out.println(storage1.getName() + ", " + storage1.getProductId() + ", " + storage1.getQuantity());
        }
    }
}
