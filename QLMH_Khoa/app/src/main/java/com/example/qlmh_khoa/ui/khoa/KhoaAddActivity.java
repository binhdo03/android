package com.example.qlmh_khoa.ui.khoa;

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

public class KhoaAddActivity extends AppCompatActivity {

    EditText ma, ten;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_khoa_add);

        ma = findViewById(R.id.edtMaKhoa);
        ten = findViewById(R.id.edtTenKhoa);

        findViewById(R.id.btnLuuKhoa).setOnClickListener(v -> save());
        findViewById(R.id.btnHuyKhoa).setOnClickListener(v -> finish());
    }

    void save() {
        String sMa = ma.getText().toString().trim();
        String sTen = ten.getText().toString().trim();

        if (sMa.isEmpty() || sTen.isEmpty()) {
            Toast.makeText(this,
                    "Vui lòng nhập đầy đủ thông tin",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Khoa k = new Khoa(sMa, sTen);

        ApiService api = ApiClient.getInstance().create(ApiService.class);
        api.addKhoa(k).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> c, Response<Void> r) {
                finish();
            }

            @Override
            public void onFailure(Call<Void> c, Throwable t) {
                Toast.makeText(KhoaAddActivity.this,
                        "Lỗi kết nối server",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
