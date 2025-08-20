package com.example.splitpay.account;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;

import com.example.splitpay.AppRepository;
import com.example.splitpay.User;

public class UserViewModel extends AndroidViewModel {
    private AppRepository appRepository;

    public UserViewModel(@NonNull Application application) {
        super(application);
        this.appRepository = new AppRepository(application);
    }

    public void updateUser(User user){
        appRepository.update(user);
    }
}