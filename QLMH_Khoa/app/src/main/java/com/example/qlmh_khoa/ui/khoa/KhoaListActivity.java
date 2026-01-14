package com.example.qlmh_khoa.ui.khoa;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlmh_khoa.R;
import com.example.qlmh_khoa.adapters.KhoaAdapter;
import com.example.qlmh_khoa.models.Khoa;
import com.example.qlmh_khoa.network.ApiClient;
import com.example.qlmh_khoa.network.ApiService;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class KhoaListActivity extends AppCompatActivity {

    RecyclerView rv;
    FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_khoa_list);

        // QUAY LẠI (theo mẫu)
        findViewById(R.id.tvBack).setOnClickListener(v -> finish());

        rv = findViewById(R.id.rvKhoa);
        fab = findViewById(R.id.fabAddKhoa);

        rv.setLayoutManager(new LinearLayoutManager(this));

        fab.setOnClickListener(v ->
                startActivity(new Intent(this, KhoaAddActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    void loadData() {
        ApiService api = ApiClient.getInstance().create(ApiService.class);
        api.getKhoa().enqueue(new Callback<List<Khoa>>() {
            @Override
            public void onResponse(Call<List<Khoa>> call,
                                   Response<List<Khoa>> res) {
                if (res.isSuccessful() && res.body() != null) {
                    rv.setAdapter(new KhoaAdapter(
                            KhoaListActivity.this, res.body()));
                }
            }

            @Override
            public void onFailure(Call<List<Khoa>> call, Throwable t) {
            }
        });
    }
}
