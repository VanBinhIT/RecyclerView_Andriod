package com.example.rv103;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvProducts = findViewById(R.id.rvProducts);

        List<Product103> sample = Arrays.asList(
                new Product103("Bếp từ","200.000 đ","đồ gia dụng"),
                new Product103("Sổ tay","30.000 đ","văn phòng"),
                new Product103("Loa","300.000 đ","điện tử"),
                new Product103("Quần tây","120.000 đ","thời trang"),
                new Product103("Nồi cơm","500.000 đ","đồ gia dụng"),
                new Product103("Bếp từ","200.000 đ","đồ gia dụng"),
                new Product103("Sổ tay","30.000 đ","văn phòng"),
                new Product103("Loa","300.000 đ","điện tử"),
                new Product103("Quần tây","120.000 đ","thời trang"),
                new Product103("Nồi cơm","500.000 đ","đồ gia dụng")
                );

        rvProducts.setLayoutManager(new LinearLayoutManager(this));
        rvProducts.addItemDecoration(new DividerItemDecoration(this, RecyclerView.VERTICAL));
        rvProducts.setAdapter(new ProductAdapter103(this, sample));
    }
}
