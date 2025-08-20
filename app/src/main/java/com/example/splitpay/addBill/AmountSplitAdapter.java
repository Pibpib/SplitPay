package com.example.splitpay.addBill;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.splitpay.Participant;
import com.example.splitpay.R;

import java.util.List;

public class AmountSplitAdapter extends RecyclerView.Adapter<AmountSplitAdapter.ViewHolder> {
    public final List<Participant> participants;

    public AmountSplitAdapter(List<Participant> participants) {
        this.participants = participants;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.amount_split_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Participant participant = participants.get(position);
        holder.nameTextView.setText(participant.getName());

        // Update the amount owed when user enters a value
        holder.amountInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                try {
                    double amount = Double.parseDouble(s.toString());
                    participant.setAmountOwed(amount);
                } catch (NumberFormatException e) {
                    participant.setAmountOwed(0.0);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });
    }

    @Override
    public int getItemCount() {
        return participants.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView;
        EditText amountInput;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.participantName);
            amountInput = itemView.findViewById(R.id.amountInput);
        }
    }
}

