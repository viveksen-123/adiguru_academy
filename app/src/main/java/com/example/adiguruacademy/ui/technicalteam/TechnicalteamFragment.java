package com.example.adiguruacademy.ui.technicalteam;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.adiguruacademy.R;
import com.example.adiguruacademy.databinding.FragmentHomeBinding;
import com.example.adiguruacademy.databinding.FragmentTechnicalteamBinding;
import com.example.adiguruacademy.ui.home.HomeViewModel;

public class TechnicalteamFragment extends Fragment {

    private FragmentTechnicalteamBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
      TechnicalteamViewModel technicalteamViewModel =
                new ViewModelProvider(this).get(TechnicalteamViewModel.class);

        binding = FragmentTechnicalteamBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        //final TextView textView = binding.getRoot().findViewById(R.id.text_technicalteam);

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}