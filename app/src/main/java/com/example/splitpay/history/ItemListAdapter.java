package com.example.splitpay.history;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.splitpay.Item;
import com.example.splitpay.R;

import java.util.List;

public class ItemListAdapter extends ArrayAdapter<Item> {
    private Context context;
    private List<Item> items;

    public ItemListAdapter(Context context, List<Item> items) {
        super(context, R.layout.item_list_view, items);
        this.context = context;
        this.items = items;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_list_view, parent, false);
        }

        // Get the current item
        Item currentItem = items.get(position);

        // Bind data to views
        TextView quantityText = convertView.findViewById(R.id.quantityText);
        TextView nameText = convertView.findViewById(R.id.nameText);
        TextView priceText = convertView.findViewById(R.id.priceText);

        quantityText.setText(String.valueOf(currentItem.getQuantity()));
        nameText.setText(currentItem.getName());
        priceText.setText(String.format("$%.2f", currentItem.getPrice()));

        return convertView;
    }
}
