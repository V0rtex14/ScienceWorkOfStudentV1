package com.example.sakta.ui.favorites;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sakta.R;

import java.util.ArrayList;
import java.util.List;

public class FavoritesFragment extends Fragment {

    private static final List<Order> activeOrders = new ArrayList<>();

    static {
        if (activeOrders.isEmpty()) {
            activeOrders.add(new Order(10421, "Набор выпечки «Утро»",
                    "Пекарня Доброе утро", "21:30", Order.STATUS_ACTIVE, 160, 500));

            activeOrders.add(new Order(10410, "Салат Цезарь",
                    "CAFE BONO", "19:40", Order.STATUS_COMPLETED, 90, 300));
        }
    }


    public static void addOrder(Order order) {
        activeOrders.add(0, order);
    }

    // подсчет суммарной экономии для отображения в профиле
    public static int getTotalSavedMoney() {
        int sum = 0;
        for (int i = 0; i < activeOrders.size(); i++) {
            Order order = activeOrders.get(i);
            if (order.getStatus() == Order.STATUS_ACTIVE || order.getStatus() == Order.STATUS_COMPLETED) {
                sum += order.getSavedMoney();
            }
        }
        return sum;
    }

    public static int getTotalSavedGrams() {
        int sum = 0;
        for (int i = 0; i < activeOrders.size(); i++) {
            Order order = activeOrders.get(i);
            if (order.getStatus() == Order.STATUS_ACTIVE || order.getStatus() == Order.STATUS_COMPLETED) {
                sum += order.getWeightGrams();
            }
        }
        return sum;
    }


    private RecyclerView rvOrders;
    private OrderAdapter adapter;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_favorites, container, false);

        rvOrders = view.findViewById(R.id.rvOrders);
        rvOrders.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new OrderAdapter(new OrderAdapter.OnOrderActionListener() {
            @Override
            public void onDetailsClick(Order order) {
                Bundle args = new Bundle();
                args.putInt("orderId", order.getOrderId());
                args.putString("productName", order.getProductName());
                args.putString("pickupUntil", order.getPickupUntil());
                try {
                    NavHostFragment.findNavController(FavoritesFragment.this)
                            .navigate(R.id.action_favorites_to_qr, args);
                } catch (Exception e) {
                    Toast.makeText(requireContext(), "Заказ #" + order.getOrderId(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelClick(Order order) {
                order.setStatus(Order.STATUS_CANCELLED);
                adapter.notifyDataSetChanged();
                Toast.makeText(requireContext(), "Отменён заказ #" + order.getOrderId(), Toast.LENGTH_SHORT).show();
            }
        });

        rvOrders.setAdapter(adapter);
        adapter.setItems(activeOrders);

        return view;
    }
}
