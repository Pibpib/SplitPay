package com.example.splitpay;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import java.util.List;

@Dao
public interface UserDAO {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    void insertUser(User user);

    @Update
    void updateUser(User user);

    @Query("SELECT * FROM USERS WHERE UPPER(EMAIL) = UPPER(:email) AND PASSWORD = :password")
    User login(String email, String password);

    @Query("SELECT * FROM USERS WHERE  UPPER(EMAIL) = UPPER(:email)")
    User getUserByEmail(String email);

    @Query("SELECT * FROM USERS WHERE user_id = :userId")
    User getUserByUserId(int userId);

    @Query("SELECT * FROM USERS")
    LiveData<List<User>> getAllUsers();

    @Query("DELETE FROM USERS WHERE user_id = :userId")
    void deleteUserById(int userId);

    @Query("UPDATE USERS SET PASSWORD = :newPassword WHERE EMAIL = :email")
    void updatePassword(String email, String newPassword);
}
