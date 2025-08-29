package com.example.adiguruacademy.ui.update;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import com.example.adiguruacademy.R;
import com.example.adiguruacademy.databinding.FragmentUpdateBinding;

public class UpdateFragment extends Fragment {

    private FragmentUpdateBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        UpdateViewModel updateViewModel =
                new ViewModelProvider(this).get(UpdateViewModel.class);

        binding = FragmentUpdateBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textUpdates;
        updateViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        // WhatsApp Button Click
        ImageButton imgButtonWhatsApp = binding.imgButton;
        imgButtonWhatsApp.setOnClickListener(v -> openLink("https://whatsapp.com/channel/0029VaiOZOyAzNbyyk7O0t1o"));

        // Instagram Button Click
        ImageButton imgButtonInstagram = binding.imgButton2;
        imgButtonInstagram.setOnClickListener(v -> openLink("https://www.instagram.com/aditya_gupta_adiguru"));

        return root;
    }

    // Opens URL in browser
    private void openLink(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
