package com.example.splitpay;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "USERS",
        indices = {@Index(value = {"EMAIL"}, unique = true, name = "index_users_email")}
)
public class User {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name="user_id")
    private int userId;
    @ColumnInfo(name="EMAIL", index = true)
    private String email;
    @ColumnInfo(name="PASSWORD")
    private String password;

    public User() {}
    @Ignore
    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public int getUserId() {return userId;}

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getEmail() {return email;}

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}