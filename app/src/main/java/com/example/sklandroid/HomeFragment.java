package com.example.sklandroid;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    RecyclerView rvProducts;
    ProductAdapter adapter;
    List<Product> allProducts = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        rvProducts = view.findViewById(R.id.rvProducts);
        rvProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));

        // Data dummy produk
        allProducts.add(new Product("Kopi Susu Aren", "IDR 25.000", "Coffee", R.drawable.aren));
        allProducts.add(new Product("Black Java Roast", "IDR 22.000", "Coffee", R.drawable.toast));
        allProducts.add(new Product("Coffee Dalgona", "IDR 30.000", "Coffee", R.drawable.dalgona));
        allProducts.add(new Product("Matcha Latte", "IDR 28.000", "Non-Coffee", R.drawable.match));
        allProducts.add(new Product("Teh Tarik", "IDR 18.000", "Non-Coffee", R.drawable.teh_tarik));
        allProducts.add(new Product("Croissant", "IDR 20.000", "Snack", R.drawable.croissan));
        allProducts.add(new Product("Cheese Cake", "IDR 30.000", "Dessert", R.drawable.cake));

        adapter = new ProductAdapter(getContext(), allProducts);
        rvProducts.setAdapter(adapter);

        // Filter tombol kategori
        Button btnAll = view.findViewById(R.id.btnAll);
        Button btnCoffee = view.findViewById(R.id.btnCoffee);
        Button btnNonCoffee = view.findViewById(R.id.btnNonCoffee);
        Button btnSnack = view.findViewById(R.id.btnSnack);
        Button btnDessert = view.findViewById(R.id.btnDessert);

        btnAll.setOnClickListener(v -> adapter.updateList(allProducts));
        btnCoffee.setOnClickListener(v -> filterCategory("Coffee"));
        btnNonCoffee.setOnClickListener(v -> filterCategory("Non-Coffee"));
        btnSnack.setOnClickListener(v -> filterCategory("Snack"));
        btnDessert.setOnClickListener(v -> filterCategory("Dessert"));

        return view;
    }

    private void filterCategory(String category) {
        List<Product> filtered = new ArrayList<>();
        for (Product p : allProducts) {
            if (p.category.equals(category)) {
                filtered.add(p);
            }
        }
        adapter.updateList(filtered);
    }
}