package com.example.sakta;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host);
        if (navHostFragment == null) {
            return;
        }

        NavController navController = navHostFragment.getNavController();

        // связываем меню и верхнюю панель с навигацией по разделам
        AppBarConfiguration appBarConfig = new AppBarConfiguration.Builder(
                R.id.catalogFragment, R.id.categoriesFragment, R.id.favoritesFragment,
                R.id.complaintFragment, R.id.profileFragment
        ).build();

        NavigationUI.setupWithNavController(toolbar, navController, appBarConfig);

        BottomNavigationView bottom = findViewById(R.id.bottom_bar);
        NavigationUI.setupWithNavController(bottom, navController);
    }
}
