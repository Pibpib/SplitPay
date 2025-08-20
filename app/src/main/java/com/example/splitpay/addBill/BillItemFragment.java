package com.example.splitpay.addBill;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.splitpay.Bill;
import com.example.splitpay.Item;
import com.example.splitpay.Participant;
import com.example.splitpay.R;
import com.example.splitpay.databinding.BillItemFragmentBinding;
import com.google.android.material.tabs.TabLayout;

import java.util.List;
import java.util.Objects;

public class BillItemFragment extends Fragment {

    private BillItemViewModel mViewModel;
    private BillItemFragmentBinding binding;
    private int billId;
    private String itemName;
    private double itemPrice;
    private int itemQuantity;
    private CheckBoxParticipantAdapter checkBoxParticipantAdapter;

    public static BillItemFragment newInstance() {
        return new BillItemFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = BillItemFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(BillItemViewModel.class);
        AddBillViewModel addBillViewModel = new ViewModelProvider(requireActivity()).get(AddBillViewModel.class);

        // Retrieve BillId from arguments
        if (getArguments() != null) {
            billId = getArguments().getInt("billId", -1);
            if (billId != -1) {
                Log.d("BillItemFragment", "Received BillId: " + billId);
            } else {
                Log.e("BillItemFragment", "Invalid BillId received.");
            }
        }

        //Get current bill
        billId = addBillViewModel.billId;

        //Add item button click listener
        binding.addItemBtn.setOnClickListener(v-> addItem(view));

        //Go to next page button listener
        binding.nextButton.setOnClickListener(v -> next(view));

        //equally button click listener
        binding.tabLayout2.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) { // Equally
                    setupRecyclerView(view);
                } else if (tab.getPosition() == 1) { // Amount
                    setupRecyclerViewForAmount(view);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        //checkbox participants recycler view
        setupRecyclerView(view);
    }

    private void setupRecyclerView(View view) {
        List<Participant> participants = mViewModel.getParticipantsbyBillId(billId);

        checkBoxParticipantAdapter = new CheckBoxParticipantAdapter(participants);
        binding.recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerView2.setAdapter(checkBoxParticipantAdapter);
    }

    private void setupRecyclerViewForAmount(View view) {
        List<Participant> participants = mViewModel.getParticipantsbyBillId(billId);

        AmountSplitAdapter amountSplitAdapter = new AmountSplitAdapter(participants);
        binding.recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerView2.setAdapter(amountSplitAdapter);
    }


    private void addItem(View view) {
        //get and make sure inputs in not null or empty
        itemName = Objects.requireNonNull(binding.itemNameInput).getText().toString().trim();
        String priceIp = binding.priceInput.getText().toString().trim();
        String qtyIp = binding.qtyInput.getText().toString().trim();

        if (itemName.isEmpty() || priceIp.isEmpty() || qtyIp.isEmpty()) {
            Toast.makeText(getContext(), "Make sure all fields are not empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        //make sure it is a number
        try {
            itemPrice = Double.parseDouble(priceIp);
            itemQuantity = Integer.parseInt(qtyIp);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Invalid number input!", Toast.LENGTH_SHORT).show();
            return;
        }

        double totalCost = itemPrice * itemQuantity;

        if (binding.tabLayout2.getSelectedTabPosition() == 0){
            //get the checkbox selected participants
            List<Boolean> checkedStates = checkBoxParticipantAdapter.getCheckedStates();
            List<Participant> participants = checkBoxParticipantAdapter.getParticipants();

            int checkedParticipantsSize = 0;
            for (Boolean isChecked : checkedStates) {
                if (isChecked) {
                    checkedParticipantsSize++;
                }
            }

            if (checkedParticipantsSize == 0) {
                Toast.makeText(getContext(), "No participants selected!", Toast.LENGTH_SHORT).show();
                return;
            }

            double participantAmountOwed = totalCost / checkedParticipantsSize;

            //set amount owed to checked participant
            for (int i = 0; i < checkedStates.size(); i++) {
                if (checkedStates.get(i)) {
                    Participant participant = participants.get(i);
                    participant.addAmount(participantAmountOwed);
                    mViewModel.updateParticipantAmountOwed(participant.getParticipantId(), participant.getAmountOwed());
                }
            }
        } else if (binding.tabLayout2.getSelectedTabPosition() == 1) {
            // Get participants and their amounts
            List<Participant> participants = ((AmountSplitAdapter) binding.recyclerView2.getAdapter()).participants;

            double assignedTotal = 0;
            for (Participant participant : participants) {
                assignedTotal += participant.getAmountOwed(); // Sum up the amounts
            }

            // Validate the total amount
            if (assignedTotal != totalCost) {
                Toast.makeText(getContext(), "Assigned amounts don't match the total cost!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Update participants' amounts owed
            for (Participant participant : participants) {
                if (participant.getAmountOwed() > 0) {
                    mViewModel.updateParticipantAmountOwed(participant.getParticipantId(), participant.getAmountOwed());
                }
            }
        }



        mViewModel.addItem(itemName, itemPrice, itemQuantity, billId);

        // clear input fields
        binding.itemNameInput.setText("");
        binding.priceInput.setText("");
        binding.qtyInput.setText("");
    }


    private void next(View view) {
        try {
            // check if there's item(s)
            List<Item> items = mViewModel.getItemsByBillId(billId);

            if (items == null || items.isEmpty()) {
                throw new NoItemException("At least 1 item needs to be added");
            }

            Bundle bundle = new Bundle();
            bundle.putInt("billId", billId);
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_billItemFragment_to_confirmBillFragment, bundle);

        } catch (NoItemException e) {
            Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("BillItemFragment", "No items added: " + e.getMessage());
        } catch (Exception e) {
            Toast.makeText(getContext(), "An error occurred: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("BillItemFragment", "Error while navigating to next page", e);
        }
    }

}