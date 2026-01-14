package com.example.pcgd.adapters;


import android.content.Context;
import android.view.*;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.pcgd.R;
import com.example.pcgd.models.PhanCong;
import com.example.pcgd.ui.phancong.PhanCongEditDialog;

import java.util.List;

public class PhanCongAdapter
        extends RecyclerView.Adapter<PhanCongAdapter.VH> {

    Context c;
    List<PhanCong> list;
    String maLop;
    Runnable reload;

    public PhanCongAdapter(Context c, List<PhanCong> list,
                           String maLop, Runnable reload) {
        this.c = c;
        this.list = list;
        this.maLop = maLop;
        this.reload = reload;
    }

    @Override
    public VH onCreateViewHolder(ViewGroup p, int v) {
        return new VH(LayoutInflater.from(c)
                .inflate(R.layout.item_phancong, p, false));
    }

    @Override
    public void onBindViewHolder(VH h, int i) {
        PhanCong pc = list.get(i);
        h.tenMon.setText(pc.tenMon);
        h.tenGV.setText("GV: " + pc.tenGV);
        h.tc.setText(pc.soTinChi + " TC");

        h.itemView.setOnClickListener(v ->
                PhanCongEditDialog.show(c, maLop, pc, reload));
    }

    @Override public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tenMon, tenGV, tc;
        VH(View v) {
            super(v);
            tenMon = v.findViewById(R.id.tvTenMon);
            tenGV = v.findViewById(R.id.tvTenGV);
            tc = v.findViewById(R.id.tvTC);
        }
    }
}
