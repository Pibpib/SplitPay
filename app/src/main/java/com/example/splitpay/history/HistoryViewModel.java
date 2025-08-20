package com.example.splitpay.history;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;

import com.example.splitpay.AppRepository;
import com.example.splitpay.Bill;

import java.util.List;

public class HistoryViewModel extends AndroidViewModel {
    private AppRepository appRepository;
    public HistoryViewModel(@NonNull Application application) {
        super(application);
        this.appRepository = new AppRepository(application);
    }

    public List<Bill> getBillsByUserId(int userId){
        return appRepository.getBillsByUserId(userId);
    }

    public Bill getBillNow(int billId){
        return appRepository.findBillByBillId(billId);
    }
}