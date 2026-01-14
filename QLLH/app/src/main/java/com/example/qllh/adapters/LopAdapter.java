package com.example.qllh.adapters;



import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qllh.R;
import com.example.qllh.models.Lop;

import java.util.List;

public class LopAdapter extends RecyclerView.Adapter<LopAdapter.VH> {

    public interface OnItemClickListener {
        void onClick(Lop lop);
    }

    public interface OnItemLongClickListener {
        void onLongClick(Lop lop);
    }

    private final List<Lop> list;
    private final OnItemClickListener clickListener;
    private final OnItemLongClickListener longClickListener;

    public LopAdapter(List<Lop> list, OnItemClickListener clickListener, OnItemLongClickListener longClickListener) {
        this.list = list;
        this.clickListener = clickListener;
        this.longClickListener = longClickListener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lop, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Lop lop = list.get(position);

        h.tvMaLop.setText(lop.getMaLop());
        h.tvNienKhoa.setText(lop.getNienKhoa());
        h.tvTenLop.setText(lop.getTenLop());
        h.tvNganh.setText("Ngành: " + (lop.getTenNganh() == null ? "" : lop.getTenNganh()));

        h.itemView.setOnClickListener(v -> clickListener.onClick(lop));
        h.itemView.setOnLongClickListener(v -> {
            longClickListener.onLongClick(lop);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    public static class VH extends RecyclerView.ViewHolder {
        TextView tvMaLop, tvNienKhoa, tvTenLop, tvNganh;

        public VH(@NonNull View itemView) {
            super(itemView);
            tvMaLop = itemView.findViewById(R.id.tvMaLop);
            tvNienKhoa = itemView.findViewById(R.id.tvNienKhoa);
            tvTenLop = itemView.findViewById(R.id.tvTenLop);
            tvNganh = itemView.findViewById(R.id.tvNganh);
        }
    }
}
