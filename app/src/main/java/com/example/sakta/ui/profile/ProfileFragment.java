package com.example.sakta.ui.profile;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.sakta.LoginActivity;
import com.example.sakta.R;
import com.example.sakta.ui.favorites.FavoritesFragment;
import com.google.android.material.button.MaterialButton;

public class ProfileFragment extends Fragment {

    private TextView tvUserEmail;
    private TextView statMoney;
    private TextView statGrams;

    private TextView itemHistory;
    private TextView itemComplaints;
    private TextView itemSupport;

    private MaterialButton btnEditAccount;
    private MaterialButton btnEcoNavigator;
    private MaterialButton btnKyrgyzSpeak;
    private MaterialButton btnLogout;

    private static final String PREFS_NAME = "sakta_prefs";
    private static final String KEY_USER_EMAIL = "user_email";


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        bindViews(view);
        setupUserInfo();
        setupStats();
        setupClicks();

        return view;
    }


    private void bindViews(View view) {
        tvUserEmail = view.findViewById(R.id.tvUserEmail);
        statMoney = view.findViewById(R.id.statMoney);
        statGrams = view.findViewById(R.id.statGrams);

        itemHistory = view.findViewById(R.id.itemHistory);
        itemComplaints = view.findViewById(R.id.itemComplaints);
        itemSupport = view.findViewById(R.id.itemSupport);

        btnEditAccount = view.findViewById(R.id.btnEditAccount);
        btnEcoNavigator = view.findViewById(R.id.btnEcoNavigator);
        btnKyrgyzSpeak = view.findViewById(R.id.btnKyrgyzSpeak);
        btnLogout = view.findViewById(R.id.btnLogout);
    }

    private void setupUserInfo() {
        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, 0);
        String email = prefs.getString(KEY_USER_EMAIL, "user@sakta.kg");
        tvUserEmail.setText(email);
    }

    private void setupStats() {
        // пересчитываем общие сэкономленные деньги и граммы
        int savedMoney = FavoritesFragment.getTotalSavedMoney();
        int savedGrams = FavoritesFragment.getTotalSavedGrams();

        statMoney.setText(savedMoney + " с");

        if (savedGrams >= 1000) {
            statGrams.setText(String.format(java.util.Locale.getDefault(), "%.1f кг", savedGrams / 1000.0));
        } else {
            statGrams.setText(savedGrams + " г");
        }
    }



    private void setupClicks() {
        btnEditAccount.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Редактирование профиля", Toast.LENGTH_SHORT).show();
        });

        itemHistory.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Раздел истории заказов", Toast.LENGTH_SHORT).show();
        });

        itemComplaints.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Мои обращения", Toast.LENGTH_SHORT).show();
        });

        itemSupport.setOnClickListener(v -> {
            // открытие почтового клиента для службы поддержки
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:support@sakta.kg"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Поддержка Sakta");
            try {
                startActivity(Intent.createChooser(intent, "Выбрать почту"));
            } catch (Exception e) {
                Toast.makeText(requireContext(), "Почтовый клиент не найден", Toast.LENGTH_SHORT).show();
            }
        });

        btnEcoNavigator.setOnClickListener(v -> openUrl("https://example.com/eco-navigator"));
        btnKyrgyzSpeak.setOnClickListener(v -> openUrl("https://example.com/kyrgyzspeak"));

        btnLogout.setOnClickListener(v -> {
            // сбрасываем локальную сессию при выходе
            clearSession();
            Intent intent = new Intent(requireContext(), LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            requireActivity().finish();
        });
    }


    private void openUrl(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Не удалось открыть ссылку", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearSession() {
        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, 0);
        prefs.edit().clear().apply();
    }
}
