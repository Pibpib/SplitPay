package com.example.splitpay.addBill;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.splitpay.AppRepository;
import com.example.splitpay.Bill;
import com.example.splitpay.Participant;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AddBillViewModel extends AndroidViewModel {
    private final AppRepository appRepository;
    private final MutableLiveData<List<String>> participants = new MutableLiveData<>(new ArrayList<>());
    private List<String> currentParticipants;

    public int billId;

    public AddBillViewModel(@NonNull Application application) {
        super(application);
        this.appRepository = new AppRepository(application);
    }

    public LiveData<List<String>> getParticipants() {
        return participants;
    }

    public void addParticipant(String participantName) {
        currentParticipants = participants.getValue();
        //check for repeated email
        if (currentParticipants.contains(participantName)) {
            throw new RepeatedEmailAdded("Participant email is already added");}
        currentParticipants.add(participantName);
        participants.setValue(new ArrayList<>(currentParticipants));
    }

    public void clearParticipants() {
        participants.setValue(new ArrayList<>());
    }

    public void addBill(String eventName, Date date, int createdBy) {
        Bill newBill = new Bill(eventName, date, 0, createdBy);
        billId = appRepository.insertBill(newBill);

        //add participant to database
        List<String> currentParticipants = participants.getValue();
        if (currentParticipants != null) {
            for (String participantName : currentParticipants) {
                Participant participant = new Participant(participantName, 0, billId);
                appRepository.addParticipant(participant);
            }
        }
    }

    public void removeParticipant(String participantName) {
        currentParticipants = participants.getValue();
        if (currentParticipants != null && currentParticipants.contains(participantName)) {
            currentParticipants.remove(participantName);
            participants.setValue(new ArrayList<>(currentParticipants)); // Notify observers.
        }
    }

}
