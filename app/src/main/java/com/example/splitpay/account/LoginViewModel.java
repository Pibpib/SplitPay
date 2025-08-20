package com.example.splitpay.account;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.example.splitpay.AppRepository;
import com.example.splitpay.User;

public class LoginViewModel extends AndroidViewModel {
    // Business model
    private User loggedInUser;

    private final AppRepository appRepository;
    public LoginViewModel(@NonNull Application application) {
        super(application);

        //Get Repository
        appRepository = new AppRepository(application);
    }

    public User getLoggedInUser(){
        return loggedInUser;
    }

    public void validateCredentials(String email, String password){
        User userByEmail = findUserByEmail(email);
        if(userByEmail != null) {
            //user exists
            if(userByEmail.getPassword().equals(password)){
                loggedInUser = userByEmail;
            }else {
                throw new WrongPasswordException("Wrong Password");
            }
        }else {
            throw new UserNotFoundException("User does not exist");
        }
    }
    public User findUserByEmail (String email){
        return appRepository.findUserByEmail(email);
    }
}
