package com.example.pcgd.ui.phancong;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pcgd.R;
import com.example.pcgd.adapters.PhanCongAdapter;
import com.example.pcgd.models.*;
import com.example.pcgd.network.*;

import java.util.List;

import retrofit2.*;

public class PhanCongListActivity extends AppCompatActivity {

    Spinner spLop;
    RecyclerView rv;
    String maLopHienTai = null;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_phancong_list);

        // nút quay lại
        findViewById(R.id.tvBack).setOnClickListener(v -> finish());

        spLop = findViewById(R.id.spLop);
        rv = findViewById(R.id.rvPhanCong);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // nút thêm phân công
        findViewById(R.id.fabAdd).setOnClickListener(v -> {
            if (maLopHienTai != null) {
                PhanCongAddDialog.show(
                        this,
                        maLopHienTai,
                        this::loadPhanCong
                );
            } else {
                Toast.makeText(this, "Vui lòng chọn lớp", Toast.LENGTH_SHORT).show();
            }
        });

        loadLop();
    }

    // ================= LOAD DANH SÁCH LỚP =================
    void loadLop() {
        ApiService api = ApiClient.getInstance().create(ApiService.class);

        api.getLop().enqueue(new Callback<List<Lop>>() {
            @Override
            public void onResponse(Call<List<Lop>> call, Response<List<Lop>> response) {

                if (!response.isSuccessful()
                        || response.body() == null
                        || response.body().isEmpty()) {

                    Toast.makeText(
                            PhanCongListActivity.this,
                            "Không có dữ liệu lớp",
                            Toast.LENGTH_LONG
                    ).show();
                    return;
                }

                List<Lop> dsLop = response.body();

                ArrayAdapter<Lop> adapter = new ArrayAdapter<>(
                        PhanCongListActivity.this,
                        android.R.layout.simple_spinner_dropdown_item,
                        dsLop
                );

                spLop.setAdapter(adapter);

                spLop.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                        Lop lop = dsLop.get(position);
                        if (lop == null) return;

                        maLopHienTai = lop.maLop;
                        loadPhanCong();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {}
                });
            }

            @Override
            public void onFailure(Call<List<Lop>> call, Throwable t) {
                Toast.makeText(
                        PhanCongListActivity.this,
                        "Lỗi kết nối server",
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }


    // ================= LOAD PHÂN CÔNG THEO LỚP =================
    void loadPhanCong() {

        if (maLopHienTai == null || maLopHienTai.isEmpty()) return;

        ApiService api = ApiClient.getInstance().create(ApiService.class);

        api.getPhanCong(maLopHienTai).enqueue(new Callback<List<PhanCong>>() {
            @Override
            public void onResponse(Call<List<PhanCong>> call,
                                   Response<List<PhanCong>> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(
                            PhanCongListActivity.this,
                            "Không có dữ liệu phân công",
                            Toast.LENGTH_SHORT
                    ).show();
                    rv.setAdapter(null);
                    return;
                }

                rv.setAdapter(new PhanCongAdapter(
                        PhanCongListActivity.this,
                        response.body(),
                        maLopHienTai,
                        PhanCongListActivity.this::loadPhanCong
                ));
            }

            @Override
            public void onFailure(Call<List<PhanCong>> call, Throwable t) {
                Toast.makeText(
                        PhanCongListActivity.this,
                        "Lỗi kết nối server",
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}
