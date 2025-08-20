package com.example.splitpay;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ParticipantDAO {

    @Insert
    long insertParticipant(Participant participant);

    @Update
    void updateParticipant(Participant participant);

    @Query("SELECT * FROM participants WHERE bill_id = :billId")
    List<Participant> getParticipantsByBillId(int billId);

    @Query("SELECT * FROM participants WHERE name = :participantName AND bill_id = :billId")
    Participant getParticipantByNameAndBillId(String participantName, int billId);

    @Query("DELETE FROM participants WHERE participant_id = :participantId")
    void deleteParticipantById(int participantId);

    @Query("UPDATE participants SET amount_owed = :amountOwed WHERE participant_id = :participantId")
    void updateAmountOwed(int participantId, double amountOwed);
}
