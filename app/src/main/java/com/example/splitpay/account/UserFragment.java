package com.example.splitpay.account;

import androidx.lifecycle.ViewModelProvider;

import android.app.AlertDialog;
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
import android.widget.Button;
import android.widget.Toast;

import com.example.splitpay.R;
import com.example.splitpay.User;
import com.example.splitpay.addBill.AddBillViewModel;
import com.example.splitpay.databinding.AddBillFragmentBinding;
import com.example.splitpay.databinding.UserFragmentBinding;

public class UserFragment extends Fragment {

    private UserViewModel mViewModel;
    private UserFragmentBinding binding;
    private int userId;

    public static UserFragment newInstance() {
        return new UserFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = UserFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        mViewModel = new ViewModelProvider(requireActivity()).get(UserViewModel.class);
        LoginViewModel loginViewModel = new ViewModelProvider(requireActivity()).get(LoginViewModel.class);

        //get the logged-in user
        User loggedInUser = loginViewModel.getLoggedInUser();
        if (loggedInUser != null) {
            userId = loggedInUser.getUserId();
        } else {
            Log.e("UserFragment", "No user is logged in");
        }

        //display user details
        binding.emailText.setText(loggedInUser.getEmail());
        binding.passwordText.setText(loggedInUser.getPassword());

        //change password
        binding.changePasswordBtn.setOnClickListener(v->{
            String newPassword = binding.passwordText.getText().toString().trim();

            if (newPassword.isEmpty()){
                Toast.makeText(getActivity(), "Password can not be empty", Toast.LENGTH_SHORT).show();
            } else {
                loggedInUser.setPassword(newPassword);
                mViewModel.updateUser(loggedInUser);
                Toast.makeText(getActivity(), "Password updated successfully", Toast.LENGTH_SHORT).show();
            }
        });

        //logout button click listener
        binding.logOutBtn.setOnClickListener(v -> {
            // Create a confirmation dialog
            new AlertDialog.Builder(requireContext())
                    .setTitle("Logout Confirmation")
                    .setMessage("Are you sure you want to log out?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        // Perform logout action
                        NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
                        navController.navigate(R.id.action_userFragment_to_loginFragment);
                        Toast.makeText(getActivity(), "Logged out successfully", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", (dialog, which) -> {
                        // Dismiss dialog
                        dialog.dismiss();
                    })
                    .show();
        });


        //Navigation Bar click listener
        binding.bottomNavAddEvent.setOnClickListener(v->{
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_to_addBillFragment);
        });
        binding.bottomNavHistory.setOnClickListener(v->{
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_to_historyFragment);
        });
    }

}