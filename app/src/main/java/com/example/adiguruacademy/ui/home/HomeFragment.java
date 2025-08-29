package com.example.adiguruacademy.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.adiguruacademy.AttendenceActivity;
import com.example.adiguruacademy.MaterialActivity;
import com.example.adiguruacademy.NoticeActivity;
import com.example.adiguruacademy.ResultActivity;
import com.example.adiguruacademy.TimetableActivity;
import com.example.adiguruacademy.TopperActivity;
import com.example.adiguruacademy.databinding.FragmentHomeBinding;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Set up click listeners for the cards
        binding.cardnotice.setOnClickListener(view -> {
            startActivity(new Intent(getActivity(), NoticeActivity.class));
        });

        binding.cardmaterial.setOnClickListener(view -> {
            startActivity(new Intent(getActivity(), MaterialActivity.class));
        });

        binding.cardattendence.setOnClickListener(view -> {
            startActivity(new Intent(getActivity(), AttendenceActivity.class));
        });

        binding.cardtimetable.setOnClickListener(view -> {
            startActivity(new Intent(getActivity(), TimetableActivity.class));
        });

        binding.cardresult.setOnClickListener(view -> {
            startActivity(new Intent(getActivity(), ResultActivity.class));
        });

        binding.cardtoppers.setOnClickListener(view -> {
            startActivity(new Intent(getActivity(), TopperActivity.class));
        });
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}