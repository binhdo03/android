package com.example.qlmh_khoa.ui.monhoc;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.qlmh_khoa.R;
import com.example.qlmh_khoa.models.MonHoc;
import com.example.qlmh_khoa.network.ApiClient;
import com.example.qlmh_khoa.network.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MonHocEditActivity extends AppCompatActivity {

    EditText ma, ten, tc;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_monhoc_edit); // ✅ ĐÚNG

        ma = findViewById(R.id.edtMa);
        ten = findViewById(R.id.edtTen);
        tc = findViewById(R.id.edtTC);

        ma.setEnabled(false);

        // LOAD DATA
        ma.setText(getIntent().getStringExtra("ma"));
        ten.setText(getIntent().getStringExtra("ten"));
        tc.setText(String.valueOf(
                getIntent().getIntExtra("tc", 0)));

        findViewById(R.id.btnLuu).setOnClickListener(v -> update());
        findViewById(R.id.btnHuy).setOnClickListener(v -> finish());
        findViewById(R.id.btnXoa).setOnClickListener(v -> confirmDelete());
    }

    void update() {
        String sTen = ten.getText().toString().trim();
        String sTC = tc.getText().toString().trim();

        if (sTen.isEmpty() || sTC.isEmpty()) {
            Toast.makeText(this,
                    "Vui lòng nhập đầy đủ thông tin",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int soTC;
        try {
            soTC = Integer.parseInt(sTC);
        } catch (Exception e) {
            Toast.makeText(this,
                    "Số tín chỉ không hợp lệ",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        MonHoc m = new MonHoc(ma.getText().toString(), sTen, soTC);

        ApiService api = ApiClient.getInstance().create(ApiService.class);
        api.updateMonHoc(ma.getText().toString(), m)
                .enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call,
                                           Response<Void> response) {
                        finish();
                    }

                    @Override
                    public void onFailure(Call<Void> call,
                                          Throwable t) {
                        Toast.makeText(MonHocEditActivity.this,
                                "Lỗi cập nhật",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Xóa môn học")
                .setMessage("Bạn có chắc chắn muốn xóa môn này?")
                .setPositiveButton("Xóa", (d, i) -> {
                    ApiService api = ApiClient.getInstance().create(ApiService.class);
                    api.deleteMonHoc(ma.getText().toString())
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
                                            MonHocEditActivity.this,
                                            "Lỗi xóa",
                                            Toast.LENGTH_SHORT).show();
                                }
                            });
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
