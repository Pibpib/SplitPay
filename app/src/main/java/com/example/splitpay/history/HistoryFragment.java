package com.example.splitpay.history;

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

import com.example.splitpay.Bill;
import com.example.splitpay.R;
import com.example.splitpay.User;
import com.example.splitpay.account.LoginViewModel;
import com.example.splitpay.databinding.HistoryFragmentBinding;

import java.util.List;

public class HistoryFragment extends Fragment {

    HistoryViewModel mViewModel;
    HistoryFragmentBinding binding;

    public static HistoryFragment newInstance() {
        return new HistoryFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = HistoryFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mViewModel = new ViewModelProvider(this).get(HistoryViewModel.class);
        LoginViewModel loginViewModel = new ViewModelProvider(requireActivity()).get(LoginViewModel.class);

        //get loggedInUser
        User loggedInUser = loginViewModel.getLoggedInUser();
        if (loggedInUser != null) {
            int userId = loggedInUser.getUserId();

            //get all bills made from the user
            List<Bill> bills = mViewModel.getBillsByUserId(userId);

            if (bills != null && !bills.isEmpty()) {
                RecyclerView recyclerView = binding.recyclerView;
                recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

                // Create and set the adapter
                HistoryAdapter adapter = new HistoryAdapter(bills, bill -> {
                    // Pass billId in the bundle to navigate
                    Bundle bundle = new Bundle();
                    bundle.putInt("billId", bill.getBillId());
                    Navigation.findNavController(view).navigate(R.id.action_historyFragment_to_confirmBillFragment, bundle);
                });
                recyclerView.setAdapter(adapter);
            } else {
                Log.e("HistoryFragment", "No bills found for user with ID: " + userId);
            }
        } else {
            Log.e("HistoryFragment", "User is not found");
        }

        //navigation bar click listener
        binding.bottomNavAddEvent.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_to_addBillFragment);
        });
        binding.bottomNavAccount.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_to_userFragment);
        });
    }

}