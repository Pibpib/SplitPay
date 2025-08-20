package com.example.splitpay.addBill;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.splitpay.R;

import java.util.List;

public class ParticipantAdapter  extends RecyclerView.Adapter<ParticipantAdapter.ParticipantViewHolder> {
    private List<String> participants;
    private OnDeleteClickListener deleteClickListener;

    public interface OnDeleteClickListener {
        void onDeleteClicked(String participant);
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
        notifyDataSetChanged();
    }

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.deleteClickListener = listener;
    }

    @NonNull
    @Override
    public ParticipantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.add_participant_recyclerview, parent, false);
        return new ParticipantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ParticipantViewHolder holder, int position) {
        String participant = participants.get(position);
        holder.participantEmail.setText(participant);

        // Delete button click listener
        holder.deleteButton.setOnClickListener(v -> {
            if (deleteClickListener != null) {
                deleteClickListener.onDeleteClicked(participant);
            }
        });
    }

    @Override
    public int getItemCount() {
        return participants != null ? participants.size() : 0;
    }

    static class ParticipantViewHolder extends RecyclerView.ViewHolder {
        TextView participantEmail;
        Button deleteButton;

        public ParticipantViewHolder(@NonNull View itemView) {
            super(itemView);
            participantEmail = itemView.findViewById(R.id.participantEmail);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
