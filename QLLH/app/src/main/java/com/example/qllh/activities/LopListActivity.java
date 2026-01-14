package com.example.qllh.activities;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qllh.R;
import com.example.qllh.adapters.LopAdapter;
import com.example.qllh.models.Lop;
import com.example.qllh.network.ApiClient;
import com.example.qllh.network.ApiService;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LopListActivity extends AppCompatActivity {

    private RecyclerView rvLop;
    private FloatingActionButton btnBack, btnAdd;

    private ApiService api;
    private final List<Lop> lopList = new ArrayList<>();
    private LopAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lop_list);

        rvLop = findViewById(R.id.rvLop);
        btnBack = findViewById(R.id.btnBack);
        btnAdd = findViewById(R.id.btnAdd);

        api = ApiClient.getClient().create(ApiService.class);

        adapter = new LopAdapter(lopList,
                lop -> {
                    Intent i = new Intent(LopListActivity.this, LopAddEditActivity.class);
                    i.putExtra("lop", lop);
                    startActivity(i);
                },
                this::confirmDelete
        );

        rvLop.setLayoutManager(new LinearLayoutManager(this));
        rvLop.setAdapter(adapter);

        // Swipe để xóa (đúng yêu cầu "vuốt/nhấn giữ")
        ItemTouchHelper.SimpleCallback cb = new ItemTouchHelper.SimpleCallback(0,
                ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                return false;
            }
            @Override public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                int pos = viewHolder.getAdapterPosition();
                Lop lop = lopList.get(pos);
                confirmDelete(lop);
                // Nếu user bấm "Không", ta sẽ reload lại list để item hiện lại
                // (cách đơn giản nhất).
            }
        };
        new ItemTouchHelper(cb).attachToRecyclerView(rvLop);

        btnBack.setOnClickListener(v -> finish());

        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(LopListActivity.this, LopAddEditActivity.class);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadLop();
    }

    private void loadLop() {
        api.getAllLop().enqueue(new Callback<List<Lop>>() {
            @Override
            public void onResponse(Call<List<Lop>> call, Response<List<Lop>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    lopList.clear();
                    lopList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(LopListActivity.this, "Không tải được danh sách lớp", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Lop>> call, Throwable t) {
                Toast.makeText(LopListActivity.this, "Lỗi mạng: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void confirmDelete(Lop lop) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa lớp")
                .setMessage("Bạn có chắc muốn xóa lớp " + lop.getMaLop() + " không?")
                .setPositiveButton("Đồng ý", (d, w) -> doDelete(lop.getMaLop()))
                .setNegativeButton("Không", (d, w) -> loadLop())
                .setCancelable(false)
                .show();
    }

    private void doDelete(String maLop) {
        api.deleteLop(maLop).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(LopListActivity.this, "Xóa thành công", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(LopListActivity.this, "Xóa thất bại (check Swagger endpoint)", Toast.LENGTH_SHORT).show();
                }
                loadLop();
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(LopListActivity.this, "Lỗi mạng: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                loadLop();
            }
        });
    }
}
