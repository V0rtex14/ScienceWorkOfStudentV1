package com.example.sakta.ui.catalog;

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
import com.example.sakta.ui.favorites.FavoritesFragment;
import com.example.sakta.ui.favorites.Order;

import java.util.ArrayList;
import java.util.List;

public class CatalogFragment extends Fragment {

    private RecyclerView rvCatalog;
    private ProductAdapter adapter;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_catalog, container, false);

        rvCatalog = view.findViewById(R.id.rvCatalog);
        rvCatalog.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new ProductAdapter(new ProductAdapter.OnProductActionListener() {
            @Override
            public void onProductClick(Product product) {
                Bundle args = new Bundle();
                args.putString("title", product.getTitle());
                args.putString("description", product.getDescription());
                args.putInt("oldPrice", product.getOldPrice());
                args.putInt("newPrice", product.getNewPrice());
                args.putInt("discount", product.getDiscountPercent());
                args.putInt("imageRes", product.getImageResId());
                args.putString("pickup", product.getPickupUntil());
                args.putDouble("distance", product.getDistanceKm());
                args.putFloat("rating", product.getRating());

                try {
                    NavHostFragment.findNavController(CatalogFragment.this)
                            .navigate(R.id.action_catalog_to_detail, args);
                } catch (Exception e) {
                    Toast.makeText(requireContext(), product.getTitle(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onBookClick(Product product) {
                // часть с добавлением нового заказа в список броней
                int randomOrderId = (int) (System.currentTimeMillis() % 90000) + 10000;
                Order order = new Order(
                        randomOrderId,
                        product.getTitle(),
                        "Пекарня Sakta",
                        product.getPickupUntil(),
                        Order.STATUS_ACTIVE,
                        product.getSavedMoney(),
                        product.getWeightGrams()
                );
                FavoritesFragment.addOrder(order);
                Toast.makeText(requireContext(), "Забронировано! Заказ #" + order.getOrderId() + " в Избранном", Toast.LENGTH_LONG).show();
            }
        });

        rvCatalog.setAdapter(adapter);

        String categoryFilter = getArguments() != null ? getArguments().getString("category") : null;
        adapter.setItems(getProducts(categoryFilter));

        return view;
    }



    private List<Product> getProducts(String categoryFilter) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Шаурма куриная", "Фастфуд",
                "Осталась с обеда, забрать до 21:00",
                220, 110, 50, R.drawable.ic_category_food,
                1.2, "21:00", 4.6f, true, 350));

        products.add(new Product(2, "Салат Цезарь", "Овощи",
                "Порция 350 г, свежий утренний салат",
                180, 90, 50, R.drawable.ic_category_food,
                2.5, "20:30", 4.4f, true, 300));

        products.add(new Product(3, "Набор выпечки", "Выпечка",
                "6 шт. круассанов и улиток с корицей",
                320, 160, 50, R.drawable.ic_category_food,
                3.1, "19:00", 4.8f, true, 500));

        products.add(new Product(4, "Фруктовый сет", "Фрукты",
                "Микс яблок, бананов и апельсинов",
                250, 125, 50, R.drawable.ic_category_food,
                1.8, "21:30", 4.7f, true, 600));

        if (categoryFilter == null || categoryFilter.isEmpty()) {
            return products;
        }

        // фильтрация выбранной категории перед выводом на экран
        List<Product> filtered = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            Product currentProduct = products.get(i);
            if (currentProduct.getCategory().equalsIgnoreCase(categoryFilter)) {
                filtered.add(currentProduct);
            }
        }
        return filtered.isEmpty() ? products : filtered;
    }
}
