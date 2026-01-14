package com.example.qlgv.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.qlgv.R;
import com.example.qlgv.models.GiaoVien;
import com.example.qlgv.utils.Const;

import java.util.List;

public class GiaoVienAdapter extends RecyclerView.Adapter<GiaoVienAdapter.VH> {

    public interface OnItemClick {
        void onClick(GiaoVien gv);
    }

    private final Context context;
    private final List<GiaoVien> data;
    private final OnItemClick listener;

    public GiaoVienAdapter(Context context, List<GiaoVien> data, OnItemClick listener) {
        this.context = context;
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_giaovien, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        GiaoVien gv = data.get(position);

        String hv = gv.getHocVi() == null ? "" : gv.getHocVi();
        String ht = gv.getHoTen() == null ? "" : gv.getHoTen();
        h.txtTen.setText((hv.isEmpty() ? "" : hv + ". ") + ht);

        String tenKhoa = gv.getTenKhoa() == null ? "" : gv.getTenKhoa();
        h.txtKhoa.setText("Khoa: " + tenKhoa);

        String path = gv.getAnh();
        String fullUrl = (path == null || path.trim().isEmpty()) ? null : (Const.BASE_HOST + path);

        Glide.with(context)
                .load(fullUrl)
                .placeholder(R.drawable.ic_user)
                .error(R.drawable.ic_user)
                .circleCrop()
                .into(h.imgAvatar);

        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(gv);
        });
    }

    @Override
    public int getItemCount() { return data == null ? 0 : data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgAvatar;
        TextView txtTen, txtKhoa;

        VH(@NonNull View itemView) {
            super(itemView);
            imgAvatar = itemView.findViewById(R.id.imgAvatar);
            txtTen = itemView.findViewById(R.id.txtTen);
            txtKhoa = itemView.findViewById(R.id.txtKhoa);
        }
    }
}
