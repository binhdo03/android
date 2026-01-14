package com.example.qlmh_khoa.adapters;


import android.content.Context;
import android.content.Intent;
import android.view.*;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlmh_khoa.R;
import com.example.qlmh_khoa.models.MonHoc;
import com.example.qlmh_khoa.ui.monhoc.MonHocEditActivity;

import java.util.List;

public class MonHocAdapter extends RecyclerView.Adapter<MonHocAdapter.ViewHolder> {

    private Context context;
    private List<MonHoc> list;

    public MonHocAdapter(Context context, List<MonHoc> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_monhoc, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int i) {
        MonHoc m = list.get(i);
        h.tvTenMon.setText(m.getTenMon());
        h.tvMaMon.setText("Mã: " + m.getMaMH());
        h.tvSoTinChi.setText(m.getSoTinChi() + " Tín chỉ");

        h.itemView.setOnClickListener(v -> {
            Intent it = new Intent(context, MonHocEditActivity.class);
            it.putExtra("monhoc", m.getMaMH());
            it.putExtra("ten", m.getTenMon());
            it.putExtra("tc", m.getSoTinChi());
            context.startActivity(it);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenMon, tvMaMon, tvSoTinChi;
        ViewHolder(View v) {
            super(v);
            tvTenMon = v.findViewById(R.id.tvTenMon);
            tvMaMon = v.findViewById(R.id.tvMaMon);
            tvSoTinChi = v.findViewById(R.id.tvSoTinChi);
        }
    }
}

