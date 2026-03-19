package com.dev.convertor;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class Adaptarintablayout extends FragmentStateAdapter {

    public Adaptarintablayout(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new AFragment();
            case 1:
                return new BFragment();
            case 2:
                return new b_octalFragment();
            case 3:
                return new octal_bFragment();
            default:
                return new AFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
