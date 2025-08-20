package com.example.splitpay.history;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.splitpay.Item;
import com.example.splitpay.Participant;
import com.example.splitpay.R;

import java.util.List;

public class ParticipantListViewAdapter extends ArrayAdapter<Participant> {
    private Context context;
    private List<Participant> participants;

    public ParticipantListViewAdapter(Context context, List<Participant> participants) {
        super(context, R.layout.participants_list_view, participants);
        this.context = context;
        this.participants = participants;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Participant participant = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.participants_list_view, parent, false);
        }

        // Get the current item
        Participant currentParticipant = participants.get(position);

        TextView nameTextView = convertView.findViewById(R.id.participantName);
        TextView amountOwedTextView = convertView.findViewById(R.id.amountOwed);

        // Populate the data into the template view
        nameTextView.setText(currentParticipant.getName());
        amountOwedTextView.setText("$" + String.valueOf(currentParticipant.getAmountOwed()));
        Log.d("Participant Amount", "Amount Owed: " + currentParticipant.getAmountOwed());



        // Return the completed view to render on screen
        return convertView;
    }
}
