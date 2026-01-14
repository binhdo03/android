package com.example.pcgvcn.dialogs;



import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.example.pcgvcn.R;
import com.example.pcgvcn.models.GiaoVien;
import com.example.pcgvcn.models.PhanCongChuNhiemItem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PhanCongChuNhiemDialog extends DialogFragment {

    public interface Callback {
        void onSave(String maLop, String maGV);
    }

    private PhanCongChuNhiemItem lopItem;
    private ArrayList<GiaoVien> allTeachers;
    private ArrayList<String> busyTeacherIds; // maGV đang chủ nhiệm lớp nào đó
    private Callback callback;

    public static PhanCongChuNhiemDialog newInstance(
            PhanCongChuNhiemItem lopItem,
            ArrayList<GiaoVien> allTeachers,
            ArrayList<String> busyTeacherIds
    ) {
        PhanCongChuNhiemDialog f = new PhanCongChuNhiemDialog();
        f.lopItem = lopItem;
        f.allTeachers = allTeachers;
        f.busyTeacherIds = busyTeacherIds;
        return f;
    }

    public void setCallback(Callback callback) {
        this.callback = callback;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View v = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_phan_cong_chu_nhiem, null, false);

        TextView tvLop = v.findViewById(R.id.tvTenLop);
        Spinner sp = v.findViewById(R.id.spGiaoVien);
        Button btnHuy = v.findViewById(R.id.btnHuy);
        Button btnLuu = v.findViewById(R.id.btnLuu);

        tvLop.setText("Lớp: " + safe(lopItem.getTenLop()));

        // ========= LOGIC LỌC SPINNER =========
        // Spinner = (AllTeachers - BusyTeachers) + CurrentTeacher (nếu có)
        Set<String> busySet = new HashSet<>();
        if (busyTeacherIds != null) busySet.addAll(busyTeacherIds);

        String currentMaGV = lopItem.getMaGV(); // có thể null
        ArrayList<GiaoVien> spinnerList = new ArrayList<>();

        for (GiaoVien gv : allTeachers) {
            String id = gv.getMaGV();
            boolean isBusy = busySet.contains(id);
            boolean isCurrent = currentMaGV != null && currentMaGV.equals(id);

            if (!isBusy || isCurrent) {
                spinnerList.add(gv);
            }
        }

        ArrayAdapter<GiaoVien> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                spinnerList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp.setAdapter(adapter);

        // setSelection đúng GV hiện tại nếu có
        if (currentMaGV != null) {
            for (int i = 0; i < spinnerList.size(); i++) {
                if (currentMaGV.equals(spinnerList.get(i).getMaGV())) {
                    sp.setSelection(i);
                    break;
                }
            }
        }

        btnHuy.setOnClickListener(view -> dismiss());

        btnLuu.setOnClickListener(view -> {
            Object selected = sp.getSelectedItem();
            if (!(selected instanceof GiaoVien)) {
                Toast.makeText(requireContext(), "Vui lòng chọn giáo viên", Toast.LENGTH_SHORT).show();
                return;
            }
            GiaoVien gv = (GiaoVien) selected;
            String maGV = gv.getMaGV();

            if (maGV == null || maGV.trim().isEmpty()) {
                Toast.makeText(requireContext(), "Mã GV không hợp lệ", Toast.LENGTH_SHORT).show();
                return;
            }

            if (callback != null) {
                callback.onSave(lopItem.getMaLop(), maGV);
            }
            dismiss();
        });

        return new AlertDialog.Builder(requireContext())
                .setView(v)
                .create();
    }

    private String safe(String s) {
        return s == null ? "" : s;
    }
}
