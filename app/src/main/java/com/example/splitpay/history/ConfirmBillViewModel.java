package com.example.splitpay.history;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.example.splitpay.AppRepository;
import com.example.splitpay.Bill;
import com.example.splitpay.Item;
import com.example.splitpay.Participant;

import java.util.List;

public class ConfirmBillViewModel extends AndroidViewModel {
    private AppRepository appRepository;

    public ConfirmBillViewModel(@NonNull Application application) {
        super(application);
        appRepository = new AppRepository(application);
    }

    public List<Participant> getParticipantsbyBillId(int billId) {
        return appRepository.getParticipantsByBillId(billId);
    }

    public List<Item> getItemsByBillId(int billId) {
        return appRepository.getItemsByBillId(billId);
    }

    public Bill getBillByBillId(int billId){
        return appRepository.findBillByBillId(billId);
    }
}