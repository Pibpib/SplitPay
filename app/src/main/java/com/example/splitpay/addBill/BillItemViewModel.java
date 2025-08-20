package com.example.splitpay.addBill;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.SavedStateHandle;

import com.example.splitpay.AppRepository;
import com.example.splitpay.Bill;
import com.example.splitpay.Item;
import com.example.splitpay.Participant;

import java.util.List;

public class BillItemViewModel extends AndroidViewModel {
    private final AppRepository appRepository;
    private final SavedStateHandle savedStateHandle;

    private int itemId;
    private double totalItemPrice;
    public int billId;
    public Bill billNow;

    public BillItemViewModel(@NonNull Application application) {
        super(application);
        appRepository = new AppRepository(application);
        this.savedStateHandle = new SavedStateHandle();
    }

    public int getBillId() {
        Log.e("BillItemViewModel", "getBillId" + this.billId);
        return this.billId;
    }

    public void addItem(String itemName, double itemPrice, int itemQuantity, int billId){
        Item item = new Item(itemName, itemPrice, itemQuantity, billId);
        itemId = appRepository.insertItem(item);
        totalItemPrice = item.getTotalPrice();

        if (billNow == null) {
            billNow = appRepository.findBillByBillId(billId);
        }
        if (billNow != null) {
            billNow.setTotalAmount(billNow.getTotalAmount() + totalItemPrice);

            // Persist the updated Bill to the database
            appRepository.updateBill(billNow);
        } else {
            Log.e("BillItemViewModel", "Bill with ID " + billId + " not found.");
        }
    }

    public void updateParticipantAmountOwed(int participantId, double amountOwed) {
        appRepository.updateParticipantAmountOwed(participantId, amountOwed);
    }

    public List<Participant> getParticipantsbyBillId(int billId)
    {
        return appRepository.getParticipantsByBillId(billId);
    }

    public Bill getBill(){
        if (billNow == null) {
            // Retrieve from repository or initialize
            billNow = appRepository.findBillByBillId(billId);
            if (billNow == null) {
                Log.e("BillItemViewModel", "Bill with ID " + billId + " not found.");
            }
        }
        return billNow;
    }

    public List<Item>getItemsByBillId(int billId){
        return appRepository.getItemsByBillId(billId);
    }
}