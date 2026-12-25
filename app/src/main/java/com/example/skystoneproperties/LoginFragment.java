package com.example.skystoneproperties;

import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.skystoneproperties.databinding.FragmentLoginBinding;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private boolean isPasswordVisible = false;
    private boolean isAgentRole = true;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Role Tab Switches
        binding.tabAgentLogin.setOnClickListener(v -> setRole(true));
        binding.tabBrokerLogin.setOnClickListener(v -> setRole(false));

        // Password Visibility Toggle
        binding.btnTogglePassword.setOnClickListener(v -> {
            isPasswordVisible = !isPasswordVisible;
            if (isPasswordVisible) {
                binding.inputPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                binding.btnTogglePassword.setImageResource(R.drawable.ic_visibility_off);
            } else {
                binding.inputPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                binding.btnTogglePassword.setImageResource(R.drawable.ic_visibility);
            }
            binding.inputPassword.setSelection(binding.inputPassword.getText().length());
        });

        // Demo Autofill Pill
        binding.pillDemoAutofill.setOnClickListener(v -> {
            if (isAgentRole) {
                binding.inputUsername.setText("agent");
                binding.inputPassword.setText("agent123");
            } else {
                binding.inputUsername.setText("broker_pune");
                binding.inputPassword.setText("brokerPass2025");
            }
            Toast.makeText(getContext(), "Demo credentials applied!", Toast.LENGTH_SHORT).show();
        });

        // Forgot Pin action
        binding.btnForgotPin.setOnClickListener(v -> 
            Toast.makeText(getContext(), "PIN reset link sent to registered email.", Toast.LENGTH_SHORT).show()
        );

        // Login Button Click -> Navigates to Dashboard screen!
        binding.btnLoginSubmit.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToDashboard();
            }
        });

        // Back to website link -> Navigates back to Explore Home
        binding.btnBackToWebsite.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(MainActivity.TAB_EXPLORE);
            }
        });
    }

    private void setRole(boolean isAgent) {
        isAgentRole = isAgent;
        if (isAgent) {
            binding.tabAgentLogin.setBackgroundResource(R.drawable.bg_btn_primary);
            binding.textAgentTab.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_primary_container));
            binding.iconAgentTab.setColorFilter(ContextCompat.getColor(requireContext(), R.color.on_primary_container));

            binding.tabBrokerLogin.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.transparent));
            binding.textBrokerTab.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_surface_variant));
            binding.iconBrokerTab.setColorFilter(ContextCompat.getColor(requireContext(), R.color.on_surface_variant));

            binding.labelUsername.setText("AGENT ID / USERNAME");
            binding.inputUsername.setHint("e.g. agent@skystone");
            binding.inputUsername.setText("agent");
            binding.inputPassword.setText("agent123");
            binding.textDemoCredentials.setText("Demo: agent / agent123");
        } else {
            binding.tabBrokerLogin.setBackgroundResource(R.drawable.bg_btn_primary);
            binding.textBrokerTab.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_primary_container));
            binding.iconBrokerTab.setColorFilter(ContextCompat.getColor(requireContext(), R.color.on_primary_container));

            binding.tabAgentLogin.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.transparent));
            binding.textAgentTab.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_surface_variant));
            binding.iconAgentTab.setColorFilter(ContextCompat.getColor(requireContext(), R.color.on_surface_variant));

            binding.labelUsername.setText("MAHARERA BROKER REGISTRATION NO.");
            binding.inputUsername.setHint("e.g. A52100029341");
            binding.inputUsername.setText("broker_pune");
            binding.inputPassword.setText("brokerPass2025");
            binding.textDemoCredentials.setText("Demo: broker_pune / brokerPass2025");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
