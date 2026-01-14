package com.example.qlndt.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlndt.R;
import com.example.qlndt.adapters.NganhAdapter;
import com.example.qlndt.models.Nganh;
import com.example.qlndt.network.ApiClient;
import com.example.qlndt.network.ApiService;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NganhListActivity extends AppCompatActivity {

    private RecyclerView rv;
    private FloatingActionButton fab;
    private TextView tvBack;

    private final List<Nganh> list = new ArrayList<>();
    private NganhAdapter adapter;

    private ApiService api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nganh_list);

        rv = findViewById(R.id.rvNganh);
        fab = findViewById(R.id.fabAdd);
        tvBack = findViewById(R.id.tvBack);

        api = ApiClient.getClient().create(ApiService.class);

        adapter = new NganhAdapter(list, nganh -> {
            Intent i = new Intent(this, NganhAddEditActivity.class);
            i.putExtra("nganh", nganh);
            startActivity(i);
        });

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        fab.setOnClickListener(v ->
                startActivity(new Intent(this, NganhAddEditActivity.class)));

        tvBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        api.getAllNganh().enqueue(new Callback<List<Nganh>>() {
            @Override
            public void onResponse(Call<List<Nganh>> call, Response<List<Nganh>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    list.clear();
                    list.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(NganhListActivity.this,
                            "Không tải được danh sách ngành",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Nganh>> call, Throwable t) {
                Toast.makeText(NganhListActivity.this,
                        "Lỗi mạng: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
