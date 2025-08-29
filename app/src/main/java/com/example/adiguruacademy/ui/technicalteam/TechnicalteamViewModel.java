package com.example.adiguruacademy.ui.technicalteam;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class TechnicalteamViewModel extends ViewModel {
    // TODO: Implement the ViewModel
    private final MutableLiveData<String> mText;

    public TechnicalteamViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is technicalteam fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}