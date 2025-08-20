package com.example.splitpay;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.util.Date;

@Entity(
        tableName = "bills",
        indices = {
                @Index(value = {"event_name"}, unique = false),
                @Index(value = {"created_by"})
        },
        foreignKeys = {
                @ForeignKey(
                        entity = User.class,
                        parentColumns = "user_id",
                        childColumns = "created_by",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class Bill {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "bill_id")
    private int billId;

    @ColumnInfo(name = "event_name")
    private String eventName;

    @ColumnInfo(name = "event_date")
    private Date eventDate;

    @ColumnInfo(name = "total_amount")
    private double totalAmount;

    @ColumnInfo(name = "created_by")
    private int createdBy; // foreign key : user_id from User class

    // Constructor
    public Bill(String eventName, Date eventDate, double totalAmount, int createdBy) {
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.totalAmount = totalAmount;
        this.createdBy = createdBy;
    }

    // Getters and setters
    public int getBillId() {return billId;}
    public void setBillId(int billId) {this.billId = billId;}

    public String getEventName() {return eventName;}
    public void setEventName(String eventName) {this.eventName = eventName;}
    public double getTotalAmount(){return  totalAmount;}
    public void setTotalAmount(double totalAmount) {this.totalAmount = totalAmount;}
    public Date getEventDate() {return eventDate;}
    public void setEventDate(Date eventDate) {this.eventDate = eventDate;}
    public int getCreatedBy() {return createdBy;}
    public void setCreatedBy(int createdBy) {this.createdBy = createdBy;}
}
