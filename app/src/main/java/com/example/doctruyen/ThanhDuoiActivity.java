package com.example.doctruyen;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.doctruyen.fragments.AccountFragment;
import com.example.doctruyen.fragments.HomeFragment;
import com.example.doctruyen.fragments.SettingFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;

public class ThanhDuoiActivity extends AppCompatActivity {
    BottomNavigationView bottomNavigationViewMain;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_thanh_duoi);
        bottomNavigationViewMain = findViewById(R.id.bottom_navigation);
        bottomNavigationViewMain.setOnItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.menu_Home){
                    setFragmernt(new HomeFragment());
                    return true;
                }
                if (item.getItemId() == R.id.menu_account){
                    setFragmernt(new AccountFragment());
                    return true;
                }
                if (item.getItemId() == R.id.menu_setting){
                    setFragmernt(new SettingFragment());
                    return true;
                }
                return false;
            }
        });
        Fragment fragmentHome = new HomeFragment();
        setFragmernt(fragmentHome);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    void setFragmernt(Fragment newFragment){
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.contentLayoutMain,newFragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}