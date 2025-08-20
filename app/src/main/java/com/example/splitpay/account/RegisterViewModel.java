package com.example.splitpay.account;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.splitpay.AppRepository;
import com.example.splitpay.User;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class RegisterViewModel extends AndroidViewModel {
    private final AppRepository appRepository;
    private final Executor executorService = Executors.newSingleThreadExecutor();

    // LiveData to observe errors from UI
    private final MutableLiveData<String> _errorMessage = new MutableLiveData<>();
    public LiveData<String> errorMessage = _errorMessage;

    public RegisterViewModel(Application application) {
        super(application);
        appRepository = new AppRepository(application);
    }

    public void registerUser(String email, String password) {
        executorService.execute(() -> {
            try {
                User existingUser = appRepository.findUserByEmail(email);
                if (existingUser != null) {
                    _errorMessage.postValue("Email is already registered");
                } else {
                    User newUser = new User(email, password);
                    appRepository.insert(newUser);
                    // You may want to post a success message or navigate to login
                }
            } catch (Exception e) {
                e.printStackTrace(); // Always log the real issue
                _errorMessage.postValue("Register Failed. Try Again");
            }
        });
    }
}
