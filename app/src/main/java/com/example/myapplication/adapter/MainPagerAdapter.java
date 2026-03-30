package com.example.myapplication.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.myapplication.ui.MatchesFragment;
import com.example.myapplication.ui.PlayersFragment;
import com.example.myapplication.ui.TeamsFragment;

public class MainPagerAdapter extends FragmentStateAdapter {

    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) return TeamsFragment.newInstance();
        if (position == 1) return PlayersFragment.newInstance();
        return MatchesFragment.newInstance();
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}