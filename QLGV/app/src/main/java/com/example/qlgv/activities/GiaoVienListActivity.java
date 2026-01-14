package com.example.qlgv.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlgv.R;
import com.example.qlgv.adapters.GiaoVienAdapter;
import com.example.qlgv.models.GiaoVien;
import com.example.qlgv.models.Khoa;
import com.example.qlgv.network.ApiClient;
import com.example.qlgv.network.ApiService;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GiaoVienListActivity extends AppCompatActivity {

    private Spinner spKhoa;
    private RecyclerView rv;
    private FloatingActionButton fab;

    private ApiService api;

    // 🔥 DANH SÁCH GIÁO VIÊN GỐC
    private List<GiaoVien> allGiaoVien = new ArrayList<>();

    // DANH SÁCH KHOA
    private List<Khoa> khoaList = new ArrayList<>();

    // DANH SÁCH HIỂN THỊ CHO SPINNER
    private List<String> spinnerItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_giao_vien_list);

        spKhoa = findViewById(R.id.spKhoa);
        rv = findViewById(R.id.rvGiaoVien);
        fab = findViewById(R.id.fabAdd);

        rv.setLayoutManager(new LinearLayoutManager(this));

        api = ApiClient.api();

        fab.setOnClickListener(v ->
                startActivity(new Intent(this, GiaoVienAddActivity.class))
        );

        loadGiaoVien();
        loadKhoa();
    }

    // ================= LOAD KHOA =================
    private void loadKhoa() {
        api.getAllKhoa().enqueue(new Callback<List<Khoa>>() {
            @Override
            public void onResponse(Call<List<Khoa>> call, Response<List<Khoa>> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(GiaoVienListActivity.this,
                            "Không tải được Khoa", Toast.LENGTH_SHORT).show();
                    return;
                }

                khoaList = response.body();

                spinnerItems.clear();
                spinnerItems.add("Tất cả giảng viên");
                for (Khoa k : khoaList) {
                    spinnerItems.add(k.getTenKhoa());
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        GiaoVienListActivity.this,
                        android.R.layout.simple_spinner_item,
                        spinnerItems
                );
                adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item);
                spKhoa.setAdapter(adapter);

                spKhoa.setSelection(0);

                spKhoa.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view, int position, long id) {

                        if (position == 0) {
                            showGiaoVien(allGiaoVien);
                            return;
                        }

                        String tenKhoa = khoaList.get(position - 1).getTenKhoa();
                        List<GiaoVien> filtered = new ArrayList<>();

                        for (GiaoVien gv : allGiaoVien) {
                            if (tenKhoa.equals(gv.getTenKhoa())) {
                                filtered.add(gv);
                            }
                        }

                        showGiaoVien(filtered);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {}
                });
            }

            @Override
            public void onFailure(Call<List<Khoa>> call, Throwable t) {
                Toast.makeText(GiaoVienListActivity.this,
                        "Lỗi mạng khi tải Khoa", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ================= LOAD GIÁO VIÊN =================
    private void loadGiaoVien() {
        api.getAllGiaoVien().enqueue(new Callback<List<GiaoVien>>() {
            @Override
            public void onResponse(Call<List<GiaoVien>> call,
                                   Response<List<GiaoVien>> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(GiaoVienListActivity.this,
                            "Không tải được Giáo viên", Toast.LENGTH_SHORT).show();
                    return;
                }

                allGiaoVien = response.body();
                showGiaoVien(allGiaoVien);
            }

            @Override
            public void onFailure(Call<List<GiaoVien>> call, Throwable t) {
                Toast.makeText(GiaoVienListActivity.this,
                        "Lỗi mạng khi tải Giáo viên", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ================= HIỂN THỊ DANH SÁCH =================
    private void showGiaoVien(List<GiaoVien> list) {
        GiaoVienAdapter adapter = new GiaoVienAdapter(
                this,
                list,
                gv -> {
                    Toast.makeText(
                            this,
                            "Chọn: " + gv.getMaGV(),
                            Toast.LENGTH_SHORT
                    ).show();
;
                }
        );
        rv.setAdapter(adapter);
    }

}
