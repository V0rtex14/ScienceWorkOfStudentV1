package com.example.sakta.ui.categories;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sakta.R;

import java.util.ArrayList;
import java.util.List;

public class CategoriesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_categories, container, false);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView rvCats = view.findViewById(R.id.rvCats);
        rvCats.setLayoutManager(new GridLayoutManager(requireContext(), 2));

        int spacePx = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics());
        rvCats.addItemDecoration(new GridSpacingDecoration(spacePx));
        rvCats.setClipToPadding(false);

        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Сладкое", R.drawable.ic_category_food, android.R.drawable.ic_menu_report_image, 12));
        categories.add(new Category("Выпечка", R.drawable.ic_category_food, android.R.drawable.ic_menu_report_image, 9));
        categories.add(new Category("Овощи",  R.drawable.ic_category_food, android.R.drawable.ic_menu_report_image, 7));
        categories.add(new Category("Фрукты", R.drawable.ic_category_food, android.R.drawable.ic_menu_report_image, 8));
        categories.add(new Category("Фастфуд",R.drawable.ic_category_food, android.R.drawable.ic_menu_report_image, 5));
        categories.add(new Category("Готовые наборы", R.drawable.ic_category_food, android.R.drawable.ic_menu_report_image, 4));

        CategoryAdapterBig adapter = new CategoryAdapterBig(categories, category -> {
            // открытие каталога с фильтром по нажатой категории
            Bundle bundle = new Bundle();
            bundle.putString("category", category.title);
            try {
                NavHostFragment.findNavController(CategoriesFragment.this)
                        .navigate(R.id.catalogFragment, bundle);
            } catch (Exception e) {
                Toast.makeText(requireContext(), "Категория: " + category.title, Toast.LENGTH_SHORT).show();
            }
        });

        rvCats.setAdapter(adapter);
    }
}
