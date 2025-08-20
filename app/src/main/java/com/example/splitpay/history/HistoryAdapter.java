package com.example.splitpay.history;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.splitpay.Bill;
import com.example.splitpay.R;

import java.text.SimpleDateFormat;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private List<Bill> bills;
    private final OnBillClickListener listener;

    public interface OnBillClickListener {
        void onBillClick(Bill bill);
    }

    public HistoryAdapter(List<Bill> bills, OnBillClickListener listener) {
        this.bills = bills;
        this.listener = listener;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.overview_button, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        Bill bill = bills.get(position);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String dateString = sdf.format(bill.getEventDate());
        holder.button.setText(bill.getEventName() + " / " + dateString);

        holder.button.setOnClickListener(v -> {
            if (listener != null) {
                Log.d("HistoryAdapter", "Clicked Bill: " + bill.getEventName() + bill.getBillId());
                listener.onBillClick(bill);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bills == null ? 0 : bills.size();
    }

    public void setBills(List<Bill> bills) {
        this.bills = bills;
        notifyDataSetChanged();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        Button button;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            button = itemView.findViewById(R.id.button);
        }
    }
}
