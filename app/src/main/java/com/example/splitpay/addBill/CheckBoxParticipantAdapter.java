package com.example.splitpay.addBill;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.splitpay.Participant;
import com.example.splitpay.R;

import java.util.ArrayList;
import java.util.List;

public class CheckBoxParticipantAdapter extends RecyclerView.Adapter<CheckBoxParticipantAdapter.ParticipantViewHolder> {

    private List<Participant> participants;
    private List<Boolean> checkedStates; // To keep track of checkbox states

    public CheckBoxParticipantAdapter(List<Participant> participants) {
        this.participants = participants;
        this.checkedStates = new ArrayList<>(participants.size());
        for (int i = 0; i < participants.size(); i++) {
            checkedStates.add(true); // Initialize all checkboxes to unchecked
        }
    }

    @NonNull
    @Override
    public ParticipantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.participant_checkbox, parent, false);
        return new ParticipantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ParticipantViewHolder holder, int position) {
        Participant participant = participants.get(position);
        holder.participantName.setText(participant.getName());
        holder.participantCheckbox.setChecked(checkedStates.get(position));

        holder.participantCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            checkedStates.set(position, isChecked); // Update the state
        });
    }

    @Override
    public int getItemCount() {
        return participants.size();
    }

    public List<Boolean> getCheckedStates() {
        return checkedStates; // Provide access to checkbox states
    }

    public List<Participant> getParticipants() {
        return participants; // Provide access to the participants list
    }

    static class ParticipantViewHolder extends RecyclerView.ViewHolder {
        TextView participantName;
        CheckBox participantCheckbox;

        public ParticipantViewHolder(@NonNull View itemView) {
            super(itemView);
            participantName = itemView.findViewById(R.id.participantName);
            participantCheckbox = itemView.findViewById(R.id.participantCheckbox);
        }
    }
}