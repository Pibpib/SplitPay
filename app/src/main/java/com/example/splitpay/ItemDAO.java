package com.example.splitpay;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ItemDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertItem(Item item);

    @Insert
    void insertItems(List<Item> items);

    @Update
    void updateItem(Item item);

    @Delete
    void deleteItem(Item item);

    @Query("SELECT * FROM items WHERE bill_id = :billId")
    List<Item> getItemsForBill(int billId);

    @Query("SELECT * FROM items WHERE item_id = :itemId")
    Item getItemById(int itemId);

    @Query("DELETE FROM items WHERE bill_id = :billId")
    void deleteItemsByBill(int billId);
}
