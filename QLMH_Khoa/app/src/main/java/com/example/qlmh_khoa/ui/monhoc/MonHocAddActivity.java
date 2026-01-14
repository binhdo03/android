package com.example.qlmh_khoa.ui.monhoc;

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

public class MonHocAddActivity extends AppCompatActivity {

    EditText ma, ten, tc;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_monhoc_add);

        ma = findViewById(R.id.edtMa);
        ten = findViewById(R.id.edtTen);
        tc = findViewById(R.id.edtTC);

        // LƯU
        findViewById(R.id.btnLuu).setOnClickListener(v -> save());

        // HỦY (THEO MẪU)
        findViewById(R.id.btnHuy).setOnClickListener(v -> finish());
    }

    void save() {
        String sMa = ma.getText().toString().trim();
        String sTen = ten.getText().toString().trim();
        String sTC = tc.getText().toString().trim();

        // VALIDATE
        if (sMa.isEmpty() || sTen.isEmpty() || sTC.isEmpty()) {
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

        MonHoc m = new MonHoc(sMa, sTen, soTC);

        ApiService api = ApiClient.getInstance().create(ApiService.class);
        api.addMonHoc(m).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> c, Response<Void> r) {
                finish(); // quay về danh sách
            }

            @Override
            public void onFailure(Call<Void> c, Throwable t) {
                Toast.makeText(MonHocAddActivity.this,
                        "Lỗi kết nối server",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
