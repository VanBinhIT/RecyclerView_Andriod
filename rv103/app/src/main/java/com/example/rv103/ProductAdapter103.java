package com.example.rv103;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter103 extends RecyclerView.Adapter<ProductAdapter103.VH> {

    Context context;
    List<Product103> list;

    public ProductAdapter103(Context context, List<Product103> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_product_103, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Product103 p = list.get(position);
        h.tvName.setText(p.name);
        h.tvPrice.setText(p.price);
        h.tvCategory.setText(p.category);

        h.itemView.setOnClickListener(v ->
                Toast.makeText(context, p.name, Toast.LENGTH_SHORT).show()
        );

        h.btnBuy.setOnClickListener(v ->
                Toast.makeText(context, "Đã thêm: " + p.name, Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgThumb;
        TextView tvName, tvPrice, tvCategory, btnBuy;

        public VH(@NonNull View itemView) {
            super(itemView);
            imgThumb = itemView.findViewById(R.id.imgThumb);
            tvName = itemView.findViewById(R.id.tvName);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            btnBuy = itemView.findViewById(R.id.btnBuy);
        }
    }
}
