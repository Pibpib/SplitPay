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
import com.example.splitpay.databinding.RegisterFragmentBinding;

import java.util.Objects;

public class RegisterFragment extends Fragment {

    private RegisterViewModel mViewModel;
    private RegisterFragmentBinding binding;

    public static RegisterFragment newInstance() {
        return new RegisterFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = RegisterFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mViewModel = new ViewModelProvider(requireActivity()).get(RegisterViewModel.class);

        //Sign up button click listener
        binding.signUpBtn.setOnClickListener(v -> registerUser());

        //Sign in button (navigate to LoginFragment) click listener
        binding.goSignInBtn.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
            navController.navigate(R.id.action_registerFragment_to_loginFragment);
        });
    }

    private void registerUser() {
        //get inputs
        String email = Objects.requireNonNull(binding.emailInput.getText().toString().trim());
        String password = Objects.requireNonNull(binding.passwordInput.getText()).toString().trim();
        String confirmPassword = Objects.requireNonNull(binding.passwordInput.getText()).toString().trim();

        // email format pattern
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";


        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        } else if (!email.matches(emailPattern)) {
            Toast.makeText(getActivity(), "Invalid email format", Toast.LENGTH_SHORT).show();
        } else {
            if (password.equals(confirmPassword)){
                mViewModel.registerUser(email, password);
                NavController navController = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView);
                navController.navigate(R.id.action_registerFragment_to_loginFragment);
            }else {
                Toast.makeText(getActivity(), "Password does not match", Toast.LENGTH_SHORT).show();
            }
        }
    }
}