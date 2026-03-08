package com.example.crusademanager.ui.orderOfBattle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class OrderOfBattleViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public OrderOfBattleViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is order of battle fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}