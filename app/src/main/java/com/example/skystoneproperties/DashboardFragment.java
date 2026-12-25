package com.example.skystoneproperties;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.skystoneproperties.databinding.FragmentDashboardBinding;

public class DashboardFragment extends Fragment {

    private FragmentDashboardBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Sign Out Button -> Navigates back to Agent Portal Login!
        binding.btnSignOut.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Signed out of Agent Portal", Toast.LENGTH_SHORT).show();
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToLogin();
            }
        });

        // Quick Actions & Broker Management listeners
        binding.btnAddBroker.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Add Associate Realtor dialog", Toast.LENGTH_SHORT).show()
        );

        binding.btnViewDirectory.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Opening Broker Directory", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
