package com.example.pcgd.ui.phancong;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.pcgd.R;
import com.example.pcgd.models.GiaoVien;
import com.example.pcgd.models.PhanCong;
import com.example.pcgd.network.ApiClient;
import com.example.pcgd.network.ApiService;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PhanCongEditDialog {

    public static void show(Context c, String maLop,
                            PhanCong pc, Runnable reload) {

        View v = LayoutInflater.from(c)
                .inflate(R.layout.dialog_phancong_edit, null);

        TextView tvMon = v.findViewById(R.id.tvMonHoc);
        Spinner spGV   = v.findViewById(R.id.spGiaoVien);

        tvMon.setText(pc.tenMon + " (" + pc.soTinChi + " TC)");

        ApiService api = ApiClient.getInstance().create(ApiService.class);

        // ===== LOAD GIÁO VIÊN =====
        api.getGiaoVien().enqueue(new Callback<List<GiaoVien>>() {
            @Override
            public void onResponse(Call<List<GiaoVien>> call,
                                   Response<List<GiaoVien>> res) {

                if (!res.isSuccessful() || res.body() == null) {
                    Toast.makeText(c,
                            "Không tải được danh sách giáo viên",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                List<GiaoVien> list = res.body();

                spGV.setAdapter(new ArrayAdapter<>(
                        c,
                        android.R.layout.simple_spinner_dropdown_item,
                        list
                ));

                // set GV hiện tại
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).maGV.equals(pc.maGV)) {
                        spGV.setSelection(i);
                        break;
                    }
                }
            }

            @Override
            public void onFailure(Call<List<GiaoVien>> call, Throwable t) {
                Toast.makeText(c,
                        "Lỗi kết nối server",
                        Toast.LENGTH_SHORT).show();
            }
        });

        AlertDialog dlg = new AlertDialog.Builder(c)
                .setView(v)
                .setCancelable(false)
                .create();

        // ===== HỦY =====
        v.findViewById(R.id.btnHuy)
                .setOnClickListener(x -> dlg.dismiss());

        // ===== LƯU (EDIT = POST) =====
        v.findViewById(R.id.btnLuu).setOnClickListener(x -> {

            GiaoVien gv = (GiaoVien) spGV.getSelectedItem();
            if (gv == null) {
                Toast.makeText(c,
                        "Chưa chọn giáo viên",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            api.savePhanCong(
                    maLop,        // lớp hiện tại
                    pc.maMH,      // môn cũ (KHÓA CHÍNH)
                    gv.maGV       // giáo viên mới
            ).enqueue(new Callback<ResponseBody>() {

                @Override
                public void onResponse(Call<ResponseBody> call,
                                       Response<ResponseBody> res) {

                    if (res.isSuccessful()) {
                        Toast.makeText(c,
                                "Cập nhật thành công",
                                Toast.LENGTH_SHORT).show();
                        dlg.dismiss();
                        reload.run();
                    } else {
                        Toast.makeText(c,
                                "Cập nhật thất bại (400)",
                                Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    Toast.makeText(c,
                            "Lỗi kết nối server",
                            Toast.LENGTH_SHORT).show();
                }
            });
        });

        // ===== XÓA =====
        v.findViewById(R.id.btnXoa).setOnClickListener(x -> {
            api.deletePhanCong(maLop, pc.maMH)
                    .enqueue(new Callback<ResponseBody>() {

                        @Override
                        public void onResponse(Call<ResponseBody> call,
                                               Response<ResponseBody> res) {

                            if (res.isSuccessful()) {
                                Toast.makeText(c,
                                        "Đã xóa phân công",
                                        Toast.LENGTH_SHORT).show();
                                dlg.dismiss();
                                reload.run();
                            } else {
                                Toast.makeText(c,
                                        "Xóa thất bại (mã " + res.code() + ")",
                                        Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            Toast.makeText(c,
                                    "Lỗi kết nối server",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });

        });

        dlg.show();
    }
}
