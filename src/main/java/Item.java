package main.java;

public class Item {
    private String name;
    private int productId;
    private int quantity;
    private double sellingPrice;
    private double purchasePrice;

    public Item(String name, int productId, int quantity, double sellingPrice, double purchasePrice) {
        this.name = name;
        this.productId = productId;
        this.quantity = quantity;
        this.sellingPrice = sellingPrice;
        this.purchasePrice = purchasePrice;
    }
    public String getItem(){
        return name + productId + quantity;
    }
    public String getName(){
        return name;
    }
    public int getProductId(){
        return productId;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getSellingPrice(){
        return sellingPrice;
    }
    public double getPurchasePrice(){
        return purchasePrice;
    }
}
