package com.example.qlmh_khoa.adapters;


import android.content.Context;
import android.content.Intent;
import android.view.*;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlmh_khoa.R;
import com.example.qlmh_khoa.models.Khoa;
import com.example.qlmh_khoa.ui.khoa.KhoaEditActivity;

import java.util.List;

public class KhoaAdapter extends RecyclerView.Adapter<KhoaAdapter.ViewHolder> {

    private Context context;
    private List<Khoa> list;

    public KhoaAdapter(Context context, List<Khoa> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_khoa, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int i) {
        Khoa k = list.get(i);
        h.tvTenKhoa.setText(k.getTenKhoa());
        h.tvMaKhoa.setText("Mã: " + k.getMaKhoa());

        h.itemView.setOnClickListener(v -> {
            Intent it = new Intent(context, KhoaEditActivity.class);
            it.putExtra("ma", k.getMaKhoa());
            it.putExtra("ten", k.getTenKhoa());
            context.startActivity(it);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenKhoa, tvMaKhoa;

        ViewHolder(View v) {
            super(v);
            tvTenKhoa = v.findViewById(R.id.tvTenKhoa);
            tvMaKhoa = v.findViewById(R.id.tvMaKhoa);
        }
    }
}
