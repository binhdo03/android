package com.example.qlndt.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlndt.R;
import com.example.qlndt.models.Nganh;

import java.util.List;

public class NganhAdapter extends RecyclerView.Adapter<NganhAdapter.VH> {

    public interface OnItemClickListener {
        void onClick(Nganh nganh);
    }

    private final List<Nganh> list;
    private final OnItemClickListener listener;

    public NganhAdapter(List<Nganh> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_nganh, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Nganh n = list.get(position);

        h.tvTenNganh.setText(n.getTenNganh());

        String khoa = n.getTenKhoa();
        if (khoa == null || khoa.trim().isEmpty()) {
            khoa = n.getMaKhoa();
        }

        h.tvMaKhoa.setText("Mã: " + n.getMaNganh() + " | Khoa: " + khoa);

        h.itemView.setOnClickListener(v -> listener.onClick(n));
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    public static class VH extends RecyclerView.ViewHolder {
        TextView tvTenNganh, tvMaKhoa;

        public VH(@NonNull View itemView) {
            super(itemView);
            tvTenNganh = itemView.findViewById(R.id.tvTenNganh);
            tvMaKhoa = itemView.findViewById(R.id.tvMaKhoa);
        }
    }
}
