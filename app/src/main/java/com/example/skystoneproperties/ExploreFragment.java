package com.example.skystoneproperties;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.skystoneproperties.databinding.FragmentExploreBinding;

public class ExploreFragment extends Fragment {

    private FragmentExploreBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentExploreBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Explore Locations CTA button -> Navigate to Locations tab
        binding.btnExploreLocations.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(MainActivity.TAB_LOCATIONS);
            }
        });

        // Get Free Consultation button
        binding.btnFreeConsultation.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Free VIP Consultation Requested!", Toast.LENGTH_SHORT).show()
        );

        // Book VIP Viewing Lounge button
        binding.btnBookLounge.setOnClickListener(v -> 
            Toast.makeText(getContext(), "VIP Chauffeured Viewing Booked!", Toast.LENGTH_SHORT).show()
        );

        // Carousel Chevron Next/Prev Controls
        binding.btnCarouselNext.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Viewing Next Luxury Property", Toast.LENGTH_SHORT).show()
        );

        binding.btnCarouselPrev.setOnClickListener(v -> 
            Toast.makeText(getContext(), "Viewing Previous Property", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
