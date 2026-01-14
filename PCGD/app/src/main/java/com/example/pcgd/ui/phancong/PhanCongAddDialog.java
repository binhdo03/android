package com.example.pcgd.ui.phancong;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.pcgd.R;
import com.example.pcgd.models.GiaoVien;
import com.example.pcgd.models.MonHoc;
import com.example.pcgd.models.PhanCong;
import com.example.pcgd.models.PhanCongBody;
import com.example.pcgd.network.ApiClient;
import com.example.pcgd.network.ApiService;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PhanCongAddDialog {

    public static void show(Context c, String maLop, Runnable reload) {

        View v = LayoutInflater.from(c)
                .inflate(R.layout.dialog_phancong_add, null);

        Spinner spMon = v.findViewById(R.id.spMonHoc);
        Spinner spGV  = v.findViewById(R.id.spGiaoVien);

        ApiService api = ApiClient.getInstance().create(ApiService.class);

        // ===== LOAD MÔN =====
        api.getMonHoc().enqueue(new Callback<List<MonHoc>>() {
            @Override
            public void onResponse(Call<List<MonHoc>> call,
                                   Response<List<MonHoc>> res) {
                if (res.isSuccessful() && res.body() != null) {
                    spMon.setAdapter(new ArrayAdapter<>(
                            c,
                            android.R.layout.simple_spinner_dropdown_item,
                            res.body()
                    ));
                } else {
                    Toast.makeText(c,
                            "Không tải được danh sách môn học",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<MonHoc>> call, Throwable t) {
                Toast.makeText(c,
                        "Lỗi tải môn học",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // ===== LOAD GIÁO VIÊN =====
        api.getGiaoVien().enqueue(new Callback<List<GiaoVien>>() {
            @Override
            public void onResponse(Call<List<GiaoVien>> call,
                                   Response<List<GiaoVien>> res) {
                if (res.isSuccessful() && res.body() != null) {
                    spGV.setAdapter(new ArrayAdapter<>(
                            c,
                            android.R.layout.simple_spinner_dropdown_item,
                            res.body()
                    ));
                }
            }

            @Override
            public void onFailure(Call<List<GiaoVien>> call, Throwable t) {}
        });

        AlertDialog dlg = new AlertDialog.Builder(c)
                .setView(v)
                .setCancelable(false)
                .create();

        v.findViewById(R.id.btnHuy).setOnClickListener(x -> dlg.dismiss());

        v.findViewById(R.id.btnLuu).setOnClickListener(x -> {

            if (spMon.getSelectedItem() == null || spGV.getSelectedItem() == null) {
                Toast.makeText(c,
                        "Chọn đủ Môn và Giáo viên",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            MonHoc mh = (MonHoc) spMon.getSelectedItem();
            GiaoVien gv = (GiaoVien) spGV.getSelectedItem();



            api.savePhanCong(
                    maLop,
                    mh.maMH,
                    gv.maGV
            ).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call,
                                       Response<ResponseBody> res) {

                    if (res.isSuccessful()) {
                        Toast.makeText(c,
                                "Thêm phân công thành công",
                                Toast.LENGTH_SHORT).show();
                        dlg.dismiss();
                        reload.run();
                    } else {
                        Toast.makeText(c,
                                "Môn học này đã được phân công",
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
