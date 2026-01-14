package com.btlcnpm.ql_sinhvien; // Đổi theo package của bạn nếu khác

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ nút bấm
        Button btnMenuSV = findViewById(R.id.btnMenuSinhVien);
        Button btnMenuDiem = findViewById(R.id.btnMenuDiemThi);

        // Sự kiện chuyển sang màn hình Quản lý Sinh Viên
        btnMenuSV.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SinhVienActivity.class);
            startActivity(intent);
        });

        // Sự kiện chuyển sang màn hình Quản lý Điểm Thi
        btnMenuDiem.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DiemThiActivity.class);
            startActivity(intent);
        });
    }
}