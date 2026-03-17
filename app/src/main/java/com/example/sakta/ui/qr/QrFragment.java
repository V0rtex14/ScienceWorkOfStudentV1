package com.example.sakta.ui.qr;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.sakta.R;

public class QrFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_qr, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView tvInfo = view.findViewById(R.id.tvOrderInfo);
        if (tvInfo != null && getArguments() != null) {
            int orderId = getArguments().getInt("orderId", 10421);
            String name = getArguments().getString("productName", "");
            if (!name.isEmpty()) {
                tvInfo.setText(String.format("Заказ № %d (%s)", orderId, name));
            } else {
                tvInfo.setText(String.format("Заказ № %d", orderId));
            }
        }
    }
}