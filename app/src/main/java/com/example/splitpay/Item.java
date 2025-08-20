package com.example.splitpay;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "items",
        indices = {
                @Index(value = {"name"}, unique = false),
                @Index(value = {"bill_id"})
        },
        foreignKeys = {
                @ForeignKey(
                        entity = Bill.class,
                        parentColumns = "bill_id",
                        childColumns = "bill_id",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class Item {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "item_id")
    private int itemId;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "price")
    private double price;

    @ColumnInfo(name = "quantity")
    private int quantity;

    @ColumnInfo(name = "bill_id") // Foreign key reference to the Bill
    private int billId; // This is the foreign key that references the Bill

    // Constructor
    public Item(String name, double price, int quantity, int billId) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.billId = billId; // Initialize the billId
    }

    // Getters and setters
    public int getBillId() { return billId; }
    public void setBillId(int billId) { this.billId = billId; }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Method to calculate the total price of the item
    public double getTotalPrice() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return "Item: " + name + ", Price: " + price + ", Quantity: " + quantity + ", Total: " + getTotalPrice();
    }
}