package com.example.qlmh_khoa.ui.monhoc;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlmh_khoa.R;
import com.example.qlmh_khoa.adapters.MonHocAdapter;
import com.example.qlmh_khoa.models.MonHoc;
import com.example.qlmh_khoa.network.ApiClient;
import com.example.qlmh_khoa.network.ApiService;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MonHocListActivity extends AppCompatActivity {

    RecyclerView rv;
    FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_monhoc_list);

        // QUAY LẠI (THEO MẪU)
        findViewById(R.id.tvBack).setOnClickListener(v -> finish());

        rv = findViewById(R.id.rvMonHoc);
        fab = findViewById(R.id.fabAdd);

        rv.setLayoutManager(new LinearLayoutManager(this));

        fab.setOnClickListener(v ->
                startActivity(new Intent(this, MonHocAddActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    void loadData() {
        ApiService api = ApiClient.getInstance().create(ApiService.class);
        api.getMonHoc().enqueue(new Callback<List<MonHoc>>() {
            @Override
            public void onResponse(Call<List<MonHoc>> call,
                                   Response<List<MonHoc>> res) {
                if (res.isSuccessful() && res.body() != null) {
                    rv.setAdapter(new MonHocAdapter(
                            MonHocListActivity.this, res.body()));
                }
            }

            @Override
            public void onFailure(Call<List<MonHoc>> call, Throwable t) {
                // Có thể Toast nếu muốn
            }
        });
    }
}
