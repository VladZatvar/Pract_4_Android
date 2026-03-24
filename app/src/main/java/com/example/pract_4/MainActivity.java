package com.example.pract_4;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity implements WorkoutListFragment.Listener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            WorkoutDetailFragment detailFragment = new WorkoutDetailFragment();
            detailFragment.setWorkoutId(0);

            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.replace(R.id.detail_frag_container, detailFragment);
            transaction.commit();
        }
    }

    @Override
    public void itemClicked(long id) {
        WorkoutDetailFragment detailFragment = new WorkoutDetailFragment();
        detailFragment.setWorkoutId(id);

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.detail_frag_container, detailFragment);
        transaction.commit();
    }
}
