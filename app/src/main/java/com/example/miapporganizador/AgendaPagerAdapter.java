package com.example.miapporganizador;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class AgendaPagerAdapter extends FragmentStateAdapter {

    public AgendaPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new PendientesFragment();
            case 1:
                return new EnProgresoFragment();
            case 2:
                return new CompletadasFragment();
            default:
                return new PendientesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}