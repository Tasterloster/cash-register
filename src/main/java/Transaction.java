package main.java;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Locale;

public class Transaction {
    private LocalDate date;
    private double total;
    private ArrayList<Item> items = new ArrayList<Item>();

    static Locale currentLocale = Locale.getDefault();
    static DateTimeFormatter defaultDateformatter =
            DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
    static NumberFormat currencyFormatter =
            NumberFormat.getCurrencyInstance(currentLocale);

    public Transaction(LocalDate date, ArrayList<Item> items) {
        this.date = date;
        for (Item item : items) {
            this.items.add(item);
            this.total += item.getSellingPrice()*item.getQuantity();
        }
    }
    public String toString(){
        String formattedDate = date.format(defaultDateformatter);
        String formattedTotal = currencyFormatter.format(total);
        String formattedItems ="";
        for (Item item : items){
            formattedItems += item.getItem();
        }

        return formattedDate + formattedTotal + formattedItems;
    }

    public String getDate(){
        return date.format(defaultDateformatter);
    }
    public String getTotalFormatted(){
        return currencyFormatter.format(total);
    }
    public double getTotal(){
        return total;
    }

    public double getPurchaseCosts(){
        double purchaseCost = 0;
        for (Item item : items){
            purchaseCost += item.getPurchasePrice()*(double) item.getQuantity();
        }
        return purchaseCost;
    }
    public void outputFormattedData(){
        final Object[][] table = new String[items.size()+2][];
        String formattedDate = date.format(defaultDateformatter);
        String formattedTotal = currencyFormatter.format(total);

        table[0] = new String[]{"Date: ", formattedDate, "Total: ", formattedTotal, ""};
        table[1] = new String[]{"Product Name" , "Product ID", "quantity", "Price per Unit", "total"};
        int i = 0;
        for( Item item : items ){
            table[i+2] = new String[]{item.getName(), String.valueOf(item.getProductId()), String.valueOf(item.getQuantity()), currencyFormatter.format(item.getSellingPrice()), currencyFormatter.format(item.getSellingPrice()*item.getQuantity())};
            i++;
        }
        for (final Object[] row : table) {
            System.out.format("%-16s%-16s%-16s%-18s%-16s\n", row);
        }
    }
}
