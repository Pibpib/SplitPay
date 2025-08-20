package com.example.splitpay.account;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.splitpay.R;
import com.example.splitpay.databinding.LoginFragmentBinding;
import com.google.android.material.snackbar.Snackbar;

import java.util.Objects;

public class LoginFragment extends Fragment {

    private LoginViewModel mViewModel;
    private LoginFragmentBinding binding;

    public static LoginFragment newInstance() {
        return new LoginFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = LoginFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mViewModel = new ViewModelProvider(requireActivity()).get(LoginViewModel.class);

        //Sign in button click listener
        binding.signInBtn.setOnClickListener(v -> signIn(view));

        //Sign up button (navigate to RegisterFragment) click listener
        binding.goSignUpBtn.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_loginFragment_to_registerFragment);
        });
    }

    private void signIn(View view){
        //get inputs
        String email = Objects.requireNonNull(binding.emailInput.getText()).toString();
        String password = Objects.requireNonNull(binding.passwordInput.getText()).toString();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(getActivity(), "Please enter both email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            //login
            mViewModel.validateCredentials(email, password);

            //go to addEventFragment
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_loginFragment_to_addBillFragment);
        } catch (UserNotFoundException e) {
            Snackbar.make(view, "User does not exist", Snackbar.LENGTH_LONG).show();
        } catch (WrongPasswordException e) {
            Snackbar.make(view, "Wrong Password", Snackbar.LENGTH_LONG).show();
        }
    }
}