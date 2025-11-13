package com.egyptdes.recyclerview;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.egyptdes.recyclerview.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rv = binding.recyclerView;
        List<Product> data = mockData();

        ProductAdapter adapter = new ProductAdapter(data, (item, position) ->
                Toast.makeText(this, "Clicked: " + item.getTitle(), Toast.LENGTH_SHORT).show()
        );
        rv.setAdapter(adapter);
    }

    private List<Product> mockData() {
        List<Product> list = new ArrayList<>();

        // Пара реальных картинок (unsplash pics) — можно заменить на свои URL
        list.add(new Product(
                "Термокружка 380 мл",
                "Держит тепло до 6 часов, сталь 304, удобная крышка.",
                "https://images.unsplash.com/photo-1517701604599-bb29b565090c?w=800",
                "650 сом"
        ));
        list.add(new Product(
                "Беспроводные наушники",
                "Bluetooth 5.3, активное шумоподавление, 24 часа работы.",
                "https://images.unsplash.com/photo-1518443952249-71a5a3b67a07?w=800",
                "1 990 сом"
        ));
        list.add(new Product(
                "Умные часы",
                "Пульс, SPO2, шагомер, уведомления, влагозащита IP67.",
                "https://images.unsplash.com/photo-1517411032315-54ef2cb783bb?w=800",
                "2 450 сом"
        ));
        list.add(new Product(
                "Рюкзак городской 20л",
                "Лёгкий, водоотталкивающая ткань, карман под ноутбук.",
                "https://images.unsplash.com/photo-1514477917009-389c76a86b68?w=800",
                "1 250 сом"
        ));
        return list;
    }
}
