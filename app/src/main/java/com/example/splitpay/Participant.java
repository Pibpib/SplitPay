package com.example.splitpay;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "participants",
        indices = {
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
public class Participant {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "participant_id")
    private int participantId;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "amount_owed")
    private double amountOwed;

    @ColumnInfo(name = "bill_id")
    private int billId; // Foreign key to Bill

    // Constructor
    public Participant(String name, double amountOwed, int billId) {
        this.name = name;
        this.amountOwed = amountOwed;
        this.billId = billId;
    }

    // Getters and Setters
    public int getParticipantId() {return participantId;}
    public void setParticipantId(int participantId) {
        this.participantId = participantId;
    }

    public String getName() {return name;}
    public void setName(String name) {
        this.name = name;
    }

    public double getAmountOwed() {return amountOwed;}
    public void setAmountOwed(double amountOwed) {
        this.amountOwed = amountOwed;
    }

    public int getBillId() {return billId;}
    public void setBillId(int billId) {
        this.billId = billId;
    }

    // Method to add to the amount owed (useful for custom splits)

    public void addAmount(double amount) {
        this.amountOwed += amount;
    }

    // Display participant's contribution
    public void displayContribution() {
        System.out.println(name + " owes: $" + amountOwed);
    }
}
