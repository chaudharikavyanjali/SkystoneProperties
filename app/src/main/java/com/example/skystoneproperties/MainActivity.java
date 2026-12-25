package com.example.skystoneproperties;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.skystoneproperties.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    public static final int TAB_EXPLORE = 0;
    public static final int TAB_LOCATIONS = 1;
    public static final int TAB_AGENT_PORTAL = 2;
    public static final int TAB_CONTACT = 3;

    private ActivityMainBinding binding;
    private int currentTab = TAB_EXPLORE;
    private boolean isLoggedInToDashboard = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Header profile button click
        binding.btnHeaderProfile.setOnClickListener(v -> {
            if (isLoggedInToDashboard) {
                navigateToDashboard();
            } else {
                navigateToTab(TAB_AGENT_PORTAL);
            }
        });

        // Bottom Navigation Listeners
        binding.navItemExplore.setOnClickListener(v -> navigateToTab(TAB_EXPLORE));
        binding.navItemLocations.setOnClickListener(v -> navigateToTab(TAB_LOCATIONS));
        binding.navItemAgentPortal.setOnClickListener(v -> {
            if (isLoggedInToDashboard) {
                navigateToDashboard();
            } else {
                navigateToTab(TAB_AGENT_PORTAL);
            }
        });
        binding.navItemContact.setOnClickListener(v -> navigateToTab(TAB_CONTACT));

        // Initial tab -> Explore Home
        navigateToTab(TAB_EXPLORE);
    }

    public void navigateToTab(int tabIndex) {
        currentTab = tabIndex;
        Fragment fragment;

        switch (tabIndex) {
            case TAB_LOCATIONS:
                fragment = new LocationsFragment();
                break;
            case TAB_AGENT_PORTAL:
                fragment = isLoggedInToDashboard ? new DashboardFragment() : new LoginFragment();
                break;
            case TAB_CONTACT:
                fragment = new ContactFragment();
                break;
            case TAB_EXPLORE:
            default:
                fragment = new ExploreFragment();
                break;
        }

        replaceFragment(fragment);
        updateNavigationUI(tabIndex);
    }

    public void navigateToDashboard() {
        isLoggedInToDashboard = true;
        currentTab = TAB_AGENT_PORTAL;
        replaceFragment(new DashboardFragment());
        updateNavigationUI(TAB_AGENT_PORTAL);
    }

    public void navigateToLogin() {
        isLoggedInToDashboard = false;
        currentTab = TAB_AGENT_PORTAL;
        replaceFragment(new LoginFragment());
        updateNavigationUI(TAB_AGENT_PORTAL);
    }

    private void replaceFragment(Fragment fragment) {
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.fragment_container, fragment);
        ft.commit();
    }

    private void updateNavigationUI(int activeTab) {
        // Reset all tabs
        resetTabUI(binding.indicatorExplore, binding.iconExplore, binding.textExplore);
        resetTabUI(binding.indicatorLocations, binding.iconLocations, binding.textLocations);
        resetTabUI(binding.indicatorAgentPortal, binding.iconAgentPortal, binding.textAgentPortal);
        resetTabUI(binding.indicatorContact, binding.iconContact, binding.textContact);

        // Highlight active tab
        switch (activeTab) {
            case TAB_EXPLORE:
                activateTabUI(binding.indicatorExplore, binding.iconExplore, binding.textExplore);
                break;
            case TAB_LOCATIONS:
                activateTabUI(binding.indicatorLocations, binding.iconLocations, binding.textLocations);
                break;
            case TAB_AGENT_PORTAL:
                activateTabUI(binding.indicatorAgentPortal, binding.iconAgentPortal, binding.textAgentPortal);
                break;
            case TAB_CONTACT:
                activateTabUI(binding.indicatorContact, binding.iconContact, binding.textContact);
                break;
        }
    }

    private void resetTabUI(View indicator, android.widget.ImageView icon, android.widget.TextView text) {
        indicator.setVisibility(View.INVISIBLE);
        icon.setColorFilter(ContextCompat.getColor(this, R.color.on_surface_variant));
        text.setTextColor(ContextCompat.getColor(this, R.color.on_surface_variant));
    }

    private void activateTabUI(View indicator, android.widget.ImageView icon, android.widget.TextView text) {
        indicator.setVisibility(View.VISIBLE);
        icon.setColorFilter(ContextCompat.getColor(this, R.color.primary_light));
        text.setTextColor(ContextCompat.getColor(this, R.color.primary_light));
    }
}