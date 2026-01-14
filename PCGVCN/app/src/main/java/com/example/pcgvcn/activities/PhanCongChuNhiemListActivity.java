package com.example.pcgvcn.activities;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pcgvcn.R;
import com.example.pcgvcn.adapters.PhanCongChuNhiemAdapter;
import com.example.pcgvcn.dialogs.PhanCongChuNhiemDialog;
import com.example.pcgvcn.models.GiaoVien;
import com.example.pcgvcn.models.PhanCongChuNhiemItem;
import com.example.pcgvcn.models.PhanCongRequest;
import com.example.pcgvcn.network.ApiClient;
import com.example.pcgvcn.network.ApiService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PhanCongChuNhiemListActivity extends AppCompatActivity {

    private RecyclerView rv;
    private ProgressBar progress;
    private Button btnHome, btnDone;

    private ApiService api;

    private PhanCongChuNhiemAdapter adapter;

    // cache data
    private List<PhanCongChuNhiemItem> phanCongList = new ArrayList<>();
    private List<GiaoVien> allTeachers = new ArrayList<>();

    private boolean loadedPhanCong = false;
    private boolean loadedTeachers = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phan_cong_chu_nhiem_list);

        api = ApiClient.getClient().create(ApiService.class);

        rv = findViewById(R.id.rvPhanCong);
        progress = findViewById(R.id.progress);
        btnHome = findViewById(R.id.btnHome);
        btnDone = findViewById(R.id.btnDone);

        adapter = new PhanCongChuNhiemAdapter(item -> openDialog(item));
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        btnHome.setOnClickListener(v -> {
            // tuỳ bạn: về MainActivity
            startActivity(new Intent(this, MainActivity.class));
        });

        btnDone.setOnClickListener(v -> finish());

        loadAllData();
    }

    private void loadAllData() {
        showLoading(true);
        loadedPhanCong = false;
        loadedTeachers = false;

        // 1) load assignments
        api.getPhanCongChuNhiem().enqueue(new Callback<List<PhanCongChuNhiemItem>>() {
            @Override
            public void onResponse(Call<List<PhanCongChuNhiemItem>> call, Response<List<PhanCongChuNhiemItem>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    phanCongList = response.body();
                    adapter.setData(phanCongList);
                    loadedPhanCong = true;
                    checkDoneLoading();
                } else {
                    showLoading(false);
                    Toast.makeText(PhanCongChuNhiemListActivity.this, "Lỗi tải phân công", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<PhanCongChuNhiemItem>> call, Throwable t) {
                showLoading(false);
                Toast.makeText(PhanCongChuNhiemListActivity.this, "Mất kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        // 2) load teachers
        api.getAllGiaoVien().enqueue(new Callback<List<GiaoVien>>() {
            @Override
            public void onResponse(Call<List<GiaoVien>> call, Response<List<GiaoVien>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    allTeachers = response.body();
                    loadedTeachers = true;
                    checkDoneLoading();
                } else {
                    showLoading(false);
                    Toast.makeText(PhanCongChuNhiemListActivity.this, "Lỗi tải giáo viên", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<GiaoVien>> call, Throwable t) {
                showLoading(false);
                Toast.makeText(PhanCongChuNhiemListActivity.this, "Mất kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void checkDoneLoading() {
        if (loadedPhanCong && loadedTeachers) {
            showLoading(false);
        }
    }

    private void openDialog(PhanCongChuNhiemItem lopItem) {
        if (allTeachers == null || allTeachers.isEmpty()) {
            Toast.makeText(this, "Chưa tải xong danh sách giáo viên", Toast.LENGTH_SHORT).show();
            return;
        }

        // List B: các GV đang chủ nhiệm (maGV != null)
        Set<String> busy = new HashSet<>();
        for (PhanCongChuNhiemItem it : phanCongList) {
            if (it.getMaGV() != null && !it.getMaGV().trim().isEmpty()) {
                busy.add(it.getMaGV());
            }
        }

        PhanCongChuNhiemDialog dialog = PhanCongChuNhiemDialog.newInstance(
                lopItem,
                new ArrayList<>(allTeachers),
                new ArrayList<>(busy)
        );

        dialog.setCallback((maLop, maGV) -> doSave(maLop, maGV));
        dialog.show(getSupportFragmentManager(), "PhanCongDialog");
    }

    private void doSave(String maLop, String maGV) {
        showLoading(true);

        api.postPhanCongChuNhiem(maLop, maGV)
                .enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(
                                    PhanCongChuNhiemListActivity.this,
                                    "Lưu thành công",
                                    Toast.LENGTH_SHORT
                            ).show();
                            loadAllData();
                        } else {
                            Toast.makeText(
                                    PhanCongChuNhiemListActivity.this,
                                    "Lưu thất bại",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        Toast.makeText(
                                PhanCongChuNhiemListActivity.this,
                                "Lỗi mạng",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });


    }

    private void showLoading(boolean isLoading) {
        progress.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        btnHome.setEnabled(!isLoading);
        btnDone.setEnabled(!isLoading);
    }
}
