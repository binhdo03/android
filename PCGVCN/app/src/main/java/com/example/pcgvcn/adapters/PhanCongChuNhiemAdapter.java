package com.example.pcgvcn.adapters;



import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pcgvcn.R;
import com.example.pcgvcn.models.PhanCongChuNhiemItem;

import java.util.ArrayList;
import java.util.List;

public class PhanCongChuNhiemAdapter extends RecyclerView.Adapter<PhanCongChuNhiemAdapter.VH> {

    public interface OnUpdateClickListener {
        void onUpdateClick(PhanCongChuNhiemItem item);
    }

    private final List<PhanCongChuNhiemItem> data = new ArrayList<>();
    private final OnUpdateClickListener listener;

    public PhanCongChuNhiemAdapter(OnUpdateClickListener listener) {
        this.listener = listener;
    }

    public void setData(List<PhanCongChuNhiemItem> list) {
        data.clear();
        if (list != null) data.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_phan_cong_chu_nhiem, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        PhanCongChuNhiemItem item = data.get(position);

        h.tvTenLop.setText("Lớp: " + safe(item.getTenLop()));
        boolean hasGv = item.getMaGV() != null && !item.getMaGV().trim().isEmpty();

        if (hasGv) {
            h.tvGvLine.setText("GVCN: " + safe(item.getTenGV()));
            h.tvGvLine.setTextColor(0xFF000000);
            h.tvNgayBatDau.setVisibility(View.VISIBLE);
            h.tvNgayBatDau.setText("Từ ngày: " + safe(item.getNgayBatDau()));
        } else {
            h.tvGvLine.setText("Chưa có GVCN");
            h.tvGvLine.setTextColor(0xFFD32F2F);
            h.tvNgayBatDau.setVisibility(View.GONE);
        }

        h.btnCapNhat.setOnClickListener(v -> {
            if (listener != null) listener.onUpdateClick(item);
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTenLop, tvGvLine, tvNgayBatDau;
        Button btnCapNhat;

        VH(@NonNull View itemView) {
            super(itemView);
            tvTenLop = itemView.findViewById(R.id.tvTenLop);
            tvGvLine = itemView.findViewById(R.id.tvGVCN);
            tvNgayBatDau = itemView.findViewById(R.id.tvNgay);
            btnCapNhat = itemView.findViewById(R.id.btnCapNhat);

        }
    }

    private String safe(String s) {
        return s == null ? "" : s;
    }
}
