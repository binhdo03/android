package com.example.qlmh_khoa.ui.khoa;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qlmh_khoa.R;
import com.example.qlmh_khoa.models.Khoa;
import com.example.qlmh_khoa.network.ApiClient;
import com.example.qlmh_khoa.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class KhoaEditActivity extends AppCompatActivity {

    EditText ma, ten;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_khoa_edit);

        ma = findViewById(R.id.edtMaKhoa);
        ten = findViewById(R.id.edtTenKhoa);

        ma.setEnabled(false);

        ma.setText(getIntent().getStringExtra("ma"));
        ten.setText(getIntent().getStringExtra("ten"));

        findViewById(R.id.btnLuu).setOnClickListener(v -> update());
        findViewById(R.id.btnHuy).setOnClickListener(v -> finish());
        findViewById(R.id.btnXoa).setOnClickListener(v -> confirmDelete());
    }

    void update() {
        String sTen = ten.getText().toString().trim();

        if (sTen.isEmpty()) {
            Toast.makeText(this,
                    "Tên khoa không được để trống",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Khoa k = new Khoa(ma.getText().toString(), sTen);

        ApiService api = ApiClient.getInstance().create(ApiService.class);
        api.updateKhoa(ma.getText().toString(), k)
                .enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> c,
                                           Response<Void> r) {
                        finish();
                    }

                    @Override
                    public void onFailure(Call<Void> c,
                                          Throwable t) {
                        Toast.makeText(KhoaEditActivity.this,
                                "Lỗi cập nhật",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Xóa khoa")
                .setMessage("Bạn có chắc chắn muốn xóa khoa này?")
                .setPositiveButton("Xóa", (d, i) -> {
                    ApiService api = ApiClient.getInstance().create(ApiService.class);
                    api.deleteKhoa(ma.getText().toString())
                            .enqueue(new Callback<Void>() {
                                @Override
                                public void onResponse(Call<Void> c,
                                                       Response<Void> r) {
                                    finish();
                                }

                                @Override
                                public void onFailure(Call<Void> c,
                                                      Throwable t) {
                                    Toast.makeText(
                                            KhoaEditActivity.this,
                                            "Lỗi xóa",
                                            Toast.LENGTH_SHORT).show();
                                }
                            });
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
