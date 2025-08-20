package com.example.splitpay.history;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;

import com.example.splitpay.Bill;
import com.example.splitpay.Item;
import com.example.splitpay.Participant;
import com.example.splitpay.R;
import com.example.splitpay.addBill.AddBillViewModel;
import com.example.splitpay.databinding.ConfirmBillFragmentBinding;

import java.text.SimpleDateFormat;
import java.util.List;

public class ConfirmBillFragment extends Fragment {

    private ConfirmBillViewModel mViewModel;
    private ConfirmBillFragmentBinding binding;


    public static ConfirmBillFragment newInstance() {
        return new ConfirmBillFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = ConfirmBillFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(ConfirmBillViewModel.class);

        //get billId passed via arguments
        int billId = requireArguments().getInt("billId", -1);
        if (billId == -1) {
            Log.e("ConfirmBillFragment", "Invalid billId passed to fragment");
            return;
        }

        Bill billNow = mViewModel.getBillByBillId(billId);
        if (billNow == null) {
            Log.e("ConfirmBillFragment", "No bill found for ID: " + billId);
            return;
        }

        setupUI(billNow);

        //prev button listener
        binding.prevBtn2.setOnClickListener(v-> {
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            // Create a Bundle to pass the BillId
            Bundle bundle = new Bundle();
            bundle.putInt("billId", billId);

            // Navigate back to BillItemFragment with the bundle
            navController.navigate(R.id.action_confirmBillFragment_to_billItemFragment, bundle);
                }
        );

        //next button listener
        binding.nextBtn2.setOnClickListener(v-> {
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_confirmBillFragment_to_addBillFragment);
            }
        );
    }

    private void setupUI(Bill billNow) {
        //display the details
        binding.eventNameText.setText(billNow.getEventName());
        binding.billIdText.setText("Bill ID: " + billNow.getBillId());

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String dateString = sdf.format(billNow.getEventDate());
        binding.dateText.setText("Date: " + dateString);

        List<Item> items = mViewModel.getItemsByBillId(billNow.getBillId());
        ItemListAdapter itemAdapter = new ItemListAdapter(requireContext(), items);
        binding.listView.setAdapter(itemAdapter);
        setListViewHeightBasedOnItems(binding.listView);

        List<Participant> participants = mViewModel.getParticipantsbyBillId(billNow.getBillId());
        ParticipantListViewAdapter participantAdapter = new ParticipantListViewAdapter(requireContext(), participants);
        binding.listView2.setAdapter(participantAdapter);
        setListViewHeightBasedOnItems(binding.listView2);

        binding.totalAmountText.setText("Total Bill: $" + billNow.getTotalAmount());
    }

    private void setListViewHeightBasedOnItems(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter == null) return;

        int totalHeight = 0;
        int itemHeight = 38; // Height of each item in dp

        // Convert dp to pixels
        float density = listView.getContext().getResources().getDisplayMetrics().density;
        int itemHeightPx = (int) (itemHeight * density);

        totalHeight = itemHeightPx * listAdapter.getCount();

        // Add divider height between items
        int dividerHeight = listView.getDividerHeight();
        totalHeight += (dividerHeight * (listAdapter.getCount() - 1));

        // Consider ListView's padding in the height calculation
        totalHeight += listView.getPaddingTop() + listView.getPaddingBottom();

        // Update the height of the ListView
        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight;
        listView.setLayoutParams(params);
        listView.requestLayout();
    }

}