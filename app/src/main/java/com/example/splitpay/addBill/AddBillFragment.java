package com.example.splitpay.addBill;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.splitpay.R;
import com.example.splitpay.User;
import com.example.splitpay.databinding.AddBillFragmentBinding;
import com.example.splitpay.account.LoginViewModel;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AddBillFragment extends Fragment {

    private AddBillViewModel mViewModel;
    private AddBillFragmentBinding binding;
    private Date date;
    private int userId;
    private int billId;
    private ParticipantAdapter participantAdapter;

    public static AddBillFragment newInstance() {
        return new AddBillFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = AddBillFragmentBinding.inflate(inflater, container, false);
        binding.DateText.setText("Choose A Date");
        binding.eventNameInput.setText("");
        binding.calendarView.setVisibility(View.GONE);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);

        mViewModel = new ViewModelProvider(requireActivity()).get(AddBillViewModel.class);
        LoginViewModel loginViewModel = new ViewModelProvider(requireActivity()).get(LoginViewModel.class);

        // Get the logged-in user
        User loggedInUser = loginViewModel.getLoggedInUser();
        if (loggedInUser != null) {
            userId = loggedInUser.getUserId();
        } else {
            Log.e("AddBillFragment", "No user is logged in");
        }

        //Navigation Bar click listener
        binding.bottomNavHistory.setOnClickListener(v->{
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_to_historyFragment);
        });
        binding.bottomNavAccount.setOnClickListener(v->{
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_to_userFragment);
        });

        //date picker button click listener
        binding.datePicker.setOnClickListener(v -> pickDate(view));

        //set event time change listener
        binding.calendarView.setOnDateChangeListener(((calendarView, year, month, dayOfMonth) -> {
            date = new Date(year - 1900, month, dayOfMonth);

            //format date into string
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String formattedDate = sdf.format(date);
            binding.DateText.setText(formattedDate);

            //Hide after selecting
            binding.calendarView.setVisibility(View.GONE);
            binding.addPeople.setVisibility(View.VISIBLE);
            binding.participantsLabel.setVisibility(View.VISIBLE);
            binding.participantInput.setVisibility(View.VISIBLE);
            binding.scrollView.setVisibility(View.VISIBLE);
            binding.nextBtn.setVisibility(View.VISIBLE);
        }));

        //go to next fragment button listener
        binding.nextBtn.setOnClickListener(v -> next(view));

        //participant recycler list view
        participantAdapter = new ParticipantAdapter();
        binding.participantsList.setAdapter(participantAdapter);
        binding.participantsList.setLayoutManager(new LinearLayoutManager(requireContext()));

        mViewModel.getParticipants().observe(getViewLifecycleOwner(), participants -> {
            participantAdapter.setParticipants(participants);
        });

        //delete participant from recycler view button click listener
        participantAdapter.setOnDeleteClickListener(participant -> {
            mViewModel.removeParticipant(participant);
            Toast.makeText(requireContext(), participant + "removed", Toast.LENGTH_SHORT).show();
        });

        //add participant to recycler view button click listener
        binding.addPeople.setOnClickListener(v -> addingPeople(view));
    }

    private void addingPeople(View view) {
        String participantName = binding.participantInput.getText().toString().trim();

        //email pattern format
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";

        if (participantName.isEmpty()) {
            Toast.makeText(getActivity(), "Please enter a participant email", Toast.LENGTH_SHORT).show();
        } else if (!participantName.matches(emailPattern)) {
            Toast.makeText(getActivity(), "Invalid email format", Toast.LENGTH_SHORT).show();
        } else {
            try {
                //add participants email
                mViewModel.addParticipant(participantName);
                binding.participantInput.setText("");
                Toast.makeText(getActivity(), participantName + " added", Toast.LENGTH_SHORT).show();
            } catch (RepeatedEmailAdded e) {
                Toast.makeText(getActivity(), e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }


    private void next(View view) {
        String eventName = binding.eventNameInput.getText().toString().trim();

        if (eventName.isEmpty()) {
            Toast.makeText(getActivity(), "Event name cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        if (date == null) {
            Toast.makeText(getActivity(), "Please select a date", Toast.LENGTH_SHORT).show();
            return;
        }

        List<String> currentParticipants = mViewModel.getParticipants().getValue();
        if (currentParticipants == null || currentParticipants.isEmpty()) {
            Toast.makeText(getActivity(), "Please add at least one participant", Toast.LENGTH_SHORT).show();
            return;
        }

        //add bill
        mViewModel.addBill(eventName, date, userId);
        billId = mViewModel.billId;

        Log.e("AddBillFragment", "Bill added successfully with Bill ID: " + billId);

        //clear participants list
        mViewModel.clearParticipants();

        NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
        navController.navigate(R.id.action_addBillFragment_to_billItemFragment);
    }


    private void pickDate(View view) {
        if (binding.calendarView.getVisibility() == View.GONE) {
            binding.calendarView.setVisibility(View.VISIBLE);
            binding.addPeople.setVisibility(View.GONE);
            binding.participantsLabel.setVisibility(View.GONE);
            binding.participantInput.setVisibility(View.GONE);
            binding.scrollView.setVisibility(View.GONE);
            binding.nextBtn.setVisibility(View.GONE);
        } else {
            binding.calendarView.setVisibility(View.GONE);
            binding.addPeople.setVisibility(View.VISIBLE);
            binding.participantsLabel.setVisibility(View.VISIBLE);
            binding.participantInput.setVisibility(View.VISIBLE);
            binding.scrollView.setVisibility(View.VISIBLE);
            binding.nextBtn.setVisibility(View.VISIBLE);
        }
    }

}