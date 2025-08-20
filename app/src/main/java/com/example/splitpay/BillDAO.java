package com.example.splitpay;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface BillDAO {

    // Insert a new Bill into the database
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertBill(Bill bill);

    // Update an existing Bill
    @Update
    void updateBill(Bill bill);

    // Delete a specific Bill
    @Delete
    void deleteBill(Bill bill);

    // Retrieve all bills
    @Query("SELECT * FROM bills")
    List<Bill> getAllBills();

    @Query("SELECT * FROM bills WHERE created_by = :userId")
    List<Bill> getBillsByUserId(int userId);

    // Retrieve a Bill by ID
    @Query("SELECT * FROM bills WHERE bill_id = :billId LIMIT 1")
    Bill getBillById(int billId);

    @Query("DELETE FROM bills WHERE bill_id = :billId")
    void deleteBillById(int billId);

    // Retrieve bills by event name
    @Query("SELECT * FROM bills WHERE event_name LIKE :eventName")
    List<Bill> getBillsByEventName(String eventName);

    // Delete all bills
    @Query("DELETE FROM bills")
    void deleteAllBills();
}
